package dev.wyck.v26_3.renderer.packet.handlers;

import dev.wyck.misc.ChunkLocation;
import dev.wyck.renderer.packet.data.SnapshotChunkData;
import dev.wyck.renderer.packet.handlers.AbstractNativeChunkPacketHandler;
import dev.wyck.v26_3.renderer.packet.handlers.data.SnapshotChunkDataImpl;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class NativeChunkPacketHandlerImpl extends AbstractNativeChunkPacketHandler {

    @Override
    protected SnapshotChunkData snapshot(ChunkLocation location, LevelChunkSection[] sections) {
        return new SnapshotChunkDataImpl(location, sections);
    }

    @Override
    public int biomeCellSize() {
        return 4;
    }

    @Override
    public void fillBiomes(LevelChunkSection section, SectionResolver resolver) {
        section.fillBiomesFromNoise((x, y, z) -> {
            var replacement = resolver.resolve(x << 2, y << 2, z << 2);
            return replacement != null ? replacement : section.getNoiseBiome(x, y, z);
        }, 0, 0, 0);
    }
}
