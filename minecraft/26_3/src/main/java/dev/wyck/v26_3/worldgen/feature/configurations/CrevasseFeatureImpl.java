package dev.wyck.v26_3.worldgen.feature.configurations;

import dev.wyck.worldgen.blockpredicates.BlockPredicate;
import dev.wyck.worldgen.feature.configurations.CrevasseFeature;
import dev.wyck.worldgen.stateproviders.BlockStateProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record CrevasseFeatureImpl(
    int maxWidth, int maxLength, int minFootprint,
    int cursorSurfaceSearchRange, int columnSurfaceSearchRange, float twistiness,
    float tapering, float turnFactor, IntProvider carveDepth,
    IntProvider fillDepth, BlockStateProvider surfaceBlock, BlockStateProvider fillBlock,
    BlockPredicate carvableBlocks, BlockPredicate acceptableBarrier
) implements CrevasseFeature {
    @Override
    public Object toMinecraft() {
        throw new UnsupportedOperationException("CrevasseFeature requires Minecraft 26.4 or later");
    }
}
