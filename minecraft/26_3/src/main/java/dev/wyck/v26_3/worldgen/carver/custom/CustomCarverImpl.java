package dev.wyck.v26_3.worldgen.carver.custom;

import dev.wyck.worldgen.carver.custom.CarvingContextImpl;
import dev.wyck.worldgen.carver.custom.CustomCarver;
import dev.wyck.worldgen.carver.custom.CustomCarverBridge;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.CarverOutput;
import net.minecraft.world.level.levelgen.WorldGenerationContext;

public final class CustomCarverImpl<C> extends CustomCarverBridge<C> {
    public CustomCarverImpl(CustomCarver<C> delegate, C config) {
        super(delegate, config);
    }

    @Override
    public boolean carve(WorldGenerationContext context, RandomSource random, ChunkPos target, ChunkPos source, CarverOutput output) {
        return delegate.carve(new CarvingContextImpl<>(config, random, target, source, output));
    }
}
