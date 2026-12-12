package dev.wyck.worldgen.feature.configurations;

import dev.wyck.worldgen.blockpredicates.BlockPredicate;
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
        return new net.minecraft.world.level.levelgen.feature.CrevasseFeature(
            this.maxWidth(), this.maxLength(), this.minFootprint(),
            this.cursorSurfaceSearchRange(), this.columnSurfaceSearchRange(),
            this.twistiness(), this.tapering(), this.turnFactor(), this.carveDepth().asHandle(),
            this.fillDepth().asHandle(), this.surfaceBlock().asHandle(), this.fillBlock().asHandle(),
            this.carvableBlocks().asHandle(), this.acceptableBarrier().asHandle()
        );
    }
}
