package dev.wyck.renderer.packet.handlers;

import dev.wyck.misc.ChunkLocation;
import dev.wyck.renderer.packet.data.SnapshotChunkData;
import dev.wyck.renderer.packet.handlers.data.SnapshotChunkDataImpl;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class NativeChunkPacketHandlerImpl extends AbstractNativeChunkPacketHandler {

    @Override
    protected SnapshotChunkData snapshot(ChunkLocation location, LevelChunkSection[] sections) {
        return new SnapshotChunkDataImpl(location, sections);
    }

    @Override
    public int biomeCellSize() {
        return 1;
    }

    @Override
    public void fillUniformBiome(LevelChunkSection section, Holder<Biome> biome) {
        section.fillBiome(new UniformBiomeResolver(biome), 0, 0, 0);
    }

    @Override
    public void fillBiomes(LevelChunkSection section, SectionResolver resolver) {
        section.fillBiome((x, y, z) -> {
            var replacement = resolver.resolve(x, y, z);
            return replacement != null ? replacement : section.getBiome(x, y, z);
        }, 0, 0, 0);
    }

    private record UniformBiomeResolver(Holder<Biome> biome) implements BiomeResolver {
        @Override
        public Holder<Biome> getBiome(int x, int y, int z) {
            return biome;
        }

        @Override
        public PalettedContainer<Holder<Biome>> fillSection(PalettedContainerRO<Holder<Biome>> biomes, int minX, int minY, int minZ) {
            // Like CachedChunkBiomeResolver, a single biome needs no per-block palette indices.
            return biomes.recreate(biome, 0);
        }
    }
}
