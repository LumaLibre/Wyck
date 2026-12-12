package dev.wyck.worldgen.carver.custom;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public final class CustomCarverImpl<C> extends CustomCarverBridge<C> {
    public CustomCarverImpl(CustomCarver<C> delegate, C config) {
        super(delegate, config);
    }

    @Override
    public boolean carve(VerticalAnchor.Context context, RandomSource random, ChunkPos target, ChunkPos source, CarverOutput output) {
        return delegate.carve(new CarvingContextImpl<>(config, random, target, source, output));
    }
}
