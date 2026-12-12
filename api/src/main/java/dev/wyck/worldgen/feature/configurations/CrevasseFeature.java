package dev.wyck.worldgen.feature.configurations;

import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import dev.wyck.worldgen.blockpredicates.BlockPredicate;
import dev.wyck.worldgen.stateproviders.BlockStateProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import org.jspecify.annotations.NullMarked;

/**
 * Carves a tapered crevasse along exposed terrain.
 *
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface CrevasseFeature extends FeatureConfiguration {

    /**
     * Returns the width of the crevasse before tapering.
     * @return the maximum width in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int maxWidth();

    /**
     * The crevasse extends in two directions from its origin.
     * @return the maximum length across both branches in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int maxLength();

    /**
     * Smaller crevasses are discarded before carving.
     * @return the minimum number of connected columns required for placement
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int minFootprint();

    /**
     * Controls how far the path can follow changes in terrain height.
     * @return the vertical search range in blocks at each step along the path
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int cursorSurfaceSearchRange();

    /**
     * Controls the surface search for each column across the path.
     * @return the vertical search range in blocks for each column
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int columnSurfaceSearchRange();

    /**
     * Controls how strongly random turns affect the path.
     * @return the multiplier for random changes in turning speed
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    float twistiness();

    /**
     * Controls how much the crevasse narrows toward its ends.
     * @return the fraction of the initial width lost at the end of each branch
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    float tapering();

    /**
     * Controls how quickly the path changes direction.
     * @return the multiplier applied to each turn
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    float turnFactor();

    /**
     * Determines how far down the crevasse is carved.
     * @return the provider for the carving depth in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider carveDepth();

    /**
     * Determines where the fill starts relative to the surface at the origin.
     * @return the provider for the depth of the fill level in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider fillDepth();

    /**
     * Supplies the blocks placed at the surface of the crevasse.
     * @return the surface block state provider
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockStateProvider surfaceBlock();

    /**
     * Supplies the blocks placed inside the crevasse at or below the fill level.
     * @return the fill block state provider
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockStateProvider fillBlock();

    /**
     * Determines which blocks the crevasse can cut through.
     * @return the predicate that identifies carvable blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockPredicate carvableBlocks();

    /**
     * Tests the sides and bottom of the crevasse before filling it.
     * @return the predicate that identifies blocks able to contain the fill
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockPredicate acceptableBarrier();

    /**
     * Creates a configuration for carving and filling a crevasse.
     * @param maxWidth the maximum width in blocks
     * @param maxLength the maximum length across both branches in blocks
     * @param minFootprint the minimum number of connected columns required for placement
     * @param cursorSurfaceSearchRange the vertical search range in blocks at each step along the path
     * @param columnSurfaceSearchRange the vertical search range in blocks for each column
     * @param twistiness the multiplier for random changes in turning speed
     * @param tapering the fraction of the initial width lost at the end of each branch
     * @param turnFactor the multiplier applied to each turn
     * @param carveDepth the provider for the carving depth in blocks
     * @param fillDepth the provider for the depth of the fill level in blocks
     * @param surfaceBlock the surface block state provider
     * @param fillBlock the fill block state provider
     * @param carvableBlocks the predicate that identifies carvable blocks
     * @param acceptableBarrier the predicate that identifies blocks able to contain the fill
     * @return a crevasse feature with the given shape, blocks and placement conditions
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static CrevasseFeature of(
        int maxWidth, int maxLength, int minFootprint,
        int cursorSurfaceSearchRange, int columnSurfaceSearchRange, float twistiness,
        float tapering, float turnFactor, IntProvider carveDepth,
        IntProvider fillDepth, BlockStateProvider surfaceBlock, BlockStateProvider fillBlock,
        BlockPredicate carvableBlocks, BlockPredicate acceptableBarrier
    ) {
        record Holder() {
            static final ConstructWireProvider<CrevasseFeature> WIRE = ConstructWireProvider.create("dev.wyck.*?.worldgen.feature.configurations.CrevasseFeatureImpl");
        }
        return Holder.WIRE.construct(
            maxWidth, maxLength, minFootprint,
            cursorSurfaceSearchRange, columnSurfaceSearchRange, twistiness,
            tapering, turnFactor, carveDepth,
            fillDepth, surfaceBlock, fillBlock,
            carvableBlocks, acceptableBarrier
        );
    }
}
