package dev.wyck.worldgen.blockpredicates;

import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import dev.wyck.worldgen.HeightmapType;
import org.jspecify.annotations.NullMarked;

/**
 * Matches positions below the specified heightmap.
 *
 * @since 4.0.0
 */
@NullMarked
@AsOf("4.0.0")
public interface BelowHeightmapPredicate extends BlockPredicate {

    /**
     * Determines the height to compare against at each X and Z coordinate.
     * @return the heightmap used for the comparison
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    HeightmapType heightmap();

    /**
     * Creates a predicate that matches positions strictly below the heightmap.
     * @param heightmap the heightmap used for the comparison
     * @return a predicate that tests the Y coordinate against the selected heightmap
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static BelowHeightmapPredicate of(HeightmapType heightmap) {
        record Holder() {
            static final ConstructWireProvider<BelowHeightmapPredicate> WIRE = ConstructWireProvider.create("dev.wyck.*?.worldgen.blockpredicates.BelowHeightmapPredicateImpl");
        }
        return Holder.WIRE.construct(heightmap);
    }
}
