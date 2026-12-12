package dev.wyck.v26_3.renderer.packet.handlers.data;

import dev.wyck.misc.ChunkLocation;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class SnapshotChunkDataImpl extends dev.wyck.renderer.packet.handlers.data.SnapshotChunkDataImpl {

    public SnapshotChunkDataImpl(ChunkLocation location, LevelChunkSection[] sections) {
        super(location, sections);
    }

    @Override
    protected Holder<Biome> readBiome(LevelChunkSection section, int x, int y, int z) {
        return section.getNoiseBiome(x >> 2, y >> 2, z >> 2);
    }
}
