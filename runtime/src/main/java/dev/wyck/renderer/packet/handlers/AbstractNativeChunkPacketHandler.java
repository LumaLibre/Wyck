package dev.wyck.renderer.packet.handlers;

import dev.wyck.misc.ChunkLocation;
import dev.wyck.renderer.packet.VirtualBiomeResolver;
import dev.wyck.renderer.packet.data.BlockReplacement;
import dev.wyck.renderer.packet.data.SnapshotChunkData;
import dev.wyck.renderer.packet.data.VirtualBiome;
import dev.wyck.util.internal.InternalReflectUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.craftbukkit.block.CraftBiome;
import org.bukkit.craftbukkit.util.CraftMagicNumbers;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

@NullMarked
@ApiStatus.Internal
public abstract class AbstractNativeChunkPacketHandler implements NativeChunkPacketHandler {

    private static final Field CHUNK_BUFFER_FIELD = resolveChunkBufferField();

    private static volatile @Nullable PaletteCache paletteCache;

    @Override
    public void modifyChunkBiomes(Object chunkDataObj, ChunkLocation chunkLocation, VirtualBiomeResolver resolver, int sectionCount) {
        ClientboundLevelChunkPacketData chunkData = (ClientboundLevelChunkPacketData) chunkDataObj;

        byte[] rewritten = rewriteSections(chunkData, chunkLocation, resolver, sectionCount);
        if (rewritten != null) {
            writeChunkBuffer(chunkData, rewritten);
        }
    }

    @Override
    public @Nullable Object rewriteChunkPacket(Object packetObj, ChunkLocation chunkLocation, VirtualBiomeResolver resolver, int sectionCount) {
        ClientboundLevelChunkWithLightPacket packet = (ClientboundLevelChunkWithLightPacket) packetObj;

        byte[] rewritten = rewriteSections(packet.chunkData(), chunkLocation, resolver, sectionCount);
        if (rewritten == null) {
            return null;
        }

        // Only the section buffer varies per player. Heightmaps, block entities and light stay
        // shared with the original, which other recipients may still be encoding.
        ClientboundLevelChunkPacketData chunkData = InternalReflectUtil.shallowCopy(packet.chunkData());
        writeChunkBuffer(chunkData, rewritten);

        return new ClientboundLevelChunkWithLightPacket(packet.x(), packet.z(), chunkData, packet.lightData());
    }

    private byte @Nullable [] rewriteSections(ClientboundLevelChunkPacketData chunkData, ChunkLocation chunkLocation, VirtualBiomeResolver resolver, int sectionCount) {
        LevelChunkSection[] sections = extractChunkSections(chunkData, sectionCount);
        SnapshotChunkData snapshot = snapshot(chunkLocation, sections);

        boolean modified = resolver.positionDependent()
            ? applyPerCell(sections, snapshot, resolver)
            : applyChunkWide(sections, snapshot, resolver);

        return modified ? serializeChunkSections(sections) : null;
    }

    private boolean applyChunkWide(LevelChunkSection[] sections, SnapshotChunkData snapshot, VirtualBiomeResolver resolver) {
        VirtualBiome phony = resolver.resolve(snapshot, 0, 0, 0);
        if (phony == null) {
            return false;
        }

        Rendered rendered = render(phony);
        for (LevelChunkSection section : sections) {
            fillUniformBiome(section, rendered.biome());
            applyReplacements(section, rendered.replacements());
        }
        return true;
    }

    private boolean applyPerCell(LevelChunkSection[] sections, SnapshotChunkData snapshot, VirtualBiomeResolver resolver) {
        Map<VirtualBiome, Rendered> renderCache = new IdentityHashMap<>();
        int step = biomeCellSize();

        for (int index = 0; index < sections.length; index++) {
            LevelChunkSection section = sections[index];
            int baseY = index * CHUNK_SECTION_SIZE;
            fillBiomes(section, (x, y, z) -> {
                VirtualBiome match = resolver.resolve(snapshot, x, baseY + y, z);
                if (match == null) {
                    return null;
                }

                Rendered rendered = render(match, renderCache);
                if (rendered.replacements() != null) {
                    replaceBlocks(section, rendered.replacements(), x, y, z, step);
                }
                return rendered.biome();
            });
        }
        return !renderCache.isEmpty();
    }

    private static void applyReplacements(LevelChunkSection section, @Nullable Map<Block, BlockState> table) {
        if (table != null && section.maybeHas(state -> table.containsKey(state.getBlock()))) {
            replaceBlocks(section, table, 0, 0, 0, CHUNK_SECTION_SIZE);
        }
    }

    private static void replaceBlocks(LevelChunkSection section, Map<Block, BlockState> table,
                                      int minX, int minY, int minZ, int size) {
        for (int y = minY; y < minY + size; y++) {
            for (int z = minZ; z < minZ + size; z++) {
                for (int x = minX; x < minX + size; x++) {
                    BlockState replacement = table.get(section.getBlockState(x, y, z).getBlock());
                    if (replacement != null) {
                        // The decoded section belongs to this packet alone.
                        section.setBlockState(x, y, z, replacement, false);
                    }
                }
            }
        }
    }

    private static Rendered render(VirtualBiome phony, Map<VirtualBiome, Rendered> cache) {
        Rendered cached = cache.get(phony);
        if (cached == null) {
            cached = render(phony);
            cache.put(phony, cached);
        }
        return cached;
    }

    private static Rendered render(VirtualBiome phony) {
        org.bukkit.block.Biome bukkitBiome = phony.biome().bukkitBiome();
        Holder<net.minecraft.world.level.biome.Biome> minecraftBiome = CraftBiome.bukkitToMinecraftHolder(bukkitBiome);
        if (minecraftBiome == null) {
            throw new IllegalStateException("Failed to get Minecraft biome for " + bukkitBiome);
        }
        return new Rendered(minecraftBiome, replacementTable(phony));
    }

    private static @Nullable Map<Block, BlockState> replacementTable(VirtualBiome phony) {
        List<BlockReplacement> replacements = phony.blockReplacements();
        if (replacements.isEmpty()) {
            return null;
        }

        Map<Block, BlockState> table = new IdentityHashMap<>(replacements.size());
        for (BlockReplacement replacement : replacements) {
            Block original = CraftMagicNumbers.getBlock(replacement.originalBlock());
            Block target = CraftMagicNumbers.getBlock(replacement.replacementBlock());
            if (original == null || target == null) {
                continue;
            }
            // First rule for a given block wins, matching the original ordered-scan behaviour.
            table.putIfAbsent(original, target.defaultBlockState());
        }
        return table.isEmpty() ? null : table;
    }

    private static LevelChunkSection[] extractChunkSections(ClientboundLevelChunkPacketData chunkData, int sectionCount) {
        DedicatedServer server = ((CraftServer) Bukkit.getServer()).getServer();
        PalettedContainerFactory paletteFactory = paletteFactory(server.registryAccess());
        FriendlyByteBuf serializer = chunkData.getReadBuffer();

        LevelChunkSection[] sections = new LevelChunkSection[sectionCount];
        for (int i = 0; i < sections.length; i++) {
            LevelChunkSection section = new LevelChunkSection(paletteFactory);
            section.read(serializer);
            sections[i] = section;
        }
        return sections;
    }

    private static PalettedContainerFactory paletteFactory(RegistryAccess registries) {
        PaletteCache cached = paletteCache;
        if (cached != null && cached.registries() == registries) {
            return cached.factory();
        }
        PalettedContainerFactory factory = PalettedContainerFactory.create(registries);
        paletteCache = new PaletteCache(registries, factory);
        return factory;
    }

    @SuppressWarnings("deprecation")
    private static byte[] serializeChunkSections(LevelChunkSection[] sections) {
        int totalSize = 0;
        for (LevelChunkSection section : sections) {
            totalSize += section.getSerializedSize();
        }

        byte[] data = new byte[totalSize];
        ByteBuf buffer = Unpooled.wrappedBuffer(data);
        buffer.writerIndex(0);
        FriendlyByteBuf serializer = new FriendlyByteBuf(buffer);

        for (LevelChunkSection section : sections) {
            section.write(serializer);
        }

        return data;
    }

    private static void writeChunkBuffer(ClientboundLevelChunkPacketData chunkData, byte[] data) {
        try {
            CHUNK_BUFFER_FIELD.set(chunkData, data);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to update chunk data", e);
        }
    }

    private static Field resolveChunkBufferField() {
        try {
            Field field = ClientboundLevelChunkPacketData.class.getDeclaredField("buffer");
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    protected abstract SnapshotChunkData snapshot(ChunkLocation location, LevelChunkSection[] sections);

    public void fillUniformBiome(LevelChunkSection section, Holder<Biome> biome) {
        fillBiomes(section, (_, _, _) -> biome);
    }

    public abstract void fillBiomes(LevelChunkSection section, SectionResolver resolver);

    @FunctionalInterface
    public interface SectionResolver {
        @Nullable Holder<Biome> resolve(int x, int y, int z);
    }

    private record PaletteCache(RegistryAccess registries, PalettedContainerFactory factory) {}

    private record Rendered(Holder<net.minecraft.world.level.biome.Biome> biome, @Nullable Map<Block, BlockState> replacements) {}
}
