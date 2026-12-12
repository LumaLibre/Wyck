package dev.wyck.worldgen.feature.configurations;

import com.google.common.base.Preconditions;
import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import dev.wyck.keys.ResourceKey;
import dev.wyck.tags.TagSet;
import dev.wyck.worldgen.blockpredicates.BlockPredicate;
import dev.wyck.worldgen.stateproviders.BlockStateProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import org.bukkit.Material;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Set;

/**
 * A cluster of columns that step down in height the further they are from the center, such as
 * the basalt columns found in basalt deltas.
 *
 * @see <a href="https://minecraft.wiki/w/Basalt_Columns">Basalt Columns</a>
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface SteppedColumnClusterFeature extends FeatureConfiguration {

    /**
     * Supplies the blocks the columns are built from.
     * @return the column block state provider
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockStateProvider block();

    /**
     * A column that meets a block it cannot replace keeps rising through it while this matches,
     * and stops otherwise.
     * @return the predicate that identifies blocks a column can pass through
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockPredicate continueThrough();

    /**
     * Determines which blocks the columns can be placed into.
     * @return the predicate that identifies replaceable blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    BlockPredicate canReplace();

    /**
     * Columns never start on top of these blocks.
     * @return the blocks a column cannot stand on
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    TagSet<Material> cannotPlaceOn();

    /**
     * How far from the origin columns can be placed. Capped by the sampled height. Value between 0 and 13.
     * @return the provider for the horizontal reach of the cluster in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider clusterReach();

    /**
     * The number of columns attempted in the cluster. Value between 1 and 150.
     * @return the provider for the number of columns
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider columnCount();

    /**
     * How far each column spreads around its own center. Value between 0 and 3.
     * @return the provider for the horizontal reach of each column in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider columnReach();

    /**
     * The height of the column at the center of the cluster. Value between 1 and 10.
     * @return the provider for the tallest column height in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    IntProvider height();

    /**
     * Converts this object back to a builder.
     * @return a builder with the same values as this object
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    default Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * Creates a new stepped column cluster configuration.
     * @param block the column block state provider
     * @param continueThrough the predicate that identifies blocks a column can pass through
     * @param canReplace the predicate that identifies replaceable blocks
     * @param cannotPlaceOn the blocks a column cannot stand on
     * @param clusterReach the provider for the horizontal reach of the cluster in blocks
     * @param columnCount the provider for the number of columns
     * @param columnReach the provider for the horizontal reach of each column in blocks
     * @param height the provider for the tallest column height in blocks
     * @return a new stepped column cluster configuration
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static SteppedColumnClusterFeature of(
        BlockStateProvider block, BlockPredicate continueThrough, BlockPredicate canReplace,
        TagSet<Material> cannotPlaceOn, IntProvider clusterReach, IntProvider columnCount,
        IntProvider columnReach, IntProvider height
    ) {
        record Holder() {
            static final ConstructWireProvider<SteppedColumnClusterFeature> WIRE = ConstructWireProvider.create("dev.wyck.worldgen.feature.configurations.SteppedColumnClusterFeatureImpl");
        }
        return Holder.WIRE.construct(
            block, continueThrough, canReplace,
            cannotPlaceOn, clusterReach, columnCount,
            columnReach, height
        );
    }

    /**
     * Creates a new builder.
     * @return a new builder
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link SteppedColumnClusterFeature}.
     * @since 4.0.0
     * @author Jsinco
     */
    @AsOf("4.0.0")
    final class Builder {
        private @Nullable BlockStateProvider block;
        private @Nullable BlockPredicate continueThrough;
        private @Nullable BlockPredicate canReplace;
        private TagSet<Material> cannotPlaceOn = TagSet.ofBlocks(Set.of());
        private @Nullable IntProvider clusterReach;
        private @Nullable IntProvider columnCount;
        private @Nullable IntProvider columnReach;
        private @Nullable IntProvider height;

        public Builder() {}

        public Builder(SteppedColumnClusterFeature configuration) {
            this.block = configuration.block();
            this.continueThrough = configuration.continueThrough();
            this.canReplace = configuration.canReplace();
            this.cannotPlaceOn = configuration.cannotPlaceOn();
            this.clusterReach = configuration.clusterReach();
            this.columnCount = configuration.columnCount();
            this.columnReach = configuration.columnReach();
            this.height = configuration.height();
        }

        /**
         * Sets the blocks the columns are built from.
         * @param block the column block state provider
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder block(BlockStateProvider block) {
            this.block = block;
            return this;
        }

        /**
         * Sets which blocks a column can keep rising through when it cannot replace them.
         * @param continueThrough the predicate that identifies blocks a column can pass through
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder continueThrough(BlockPredicate continueThrough) {
            this.continueThrough = continueThrough;
            return this;
        }

        /**
         * Sets which blocks the columns can be placed into.
         * @param canReplace the predicate that identifies replaceable blocks
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder canReplace(BlockPredicate canReplace) {
            this.canReplace = canReplace;
            return this;
        }

        /**
         * Sets the blocks a column cannot stand on, replacing any set before.
         * @param cannotPlaceOn the blocks a column cannot stand on
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder cannotPlaceOn(TagSet<Material> cannotPlaceOn) {
            this.cannotPlaceOn = cannotPlaceOn;
            return this;
        }

        /**
         * Sets how far from the origin columns can be placed.
         * @param clusterReach the provider for the horizontal reach of the cluster in blocks
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder clusterReach(IntProvider clusterReach) {
            this.clusterReach = clusterReach;
            return this;
        }

        /**
         * Sets the number of columns attempted in the cluster.
         * @param columnCount the provider for the number of columns
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder columnCount(IntProvider columnCount) {
            this.columnCount = columnCount;
            return this;
        }

        /**
         * Sets how far each column spreads around its own center.
         * @param columnReach the provider for the horizontal reach of each column in blocks
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder columnReach(IntProvider columnReach) {
            this.columnReach = columnReach;
            return this;
        }

        /**
         * Sets the height of the column at the center of the cluster.
         * @param height the provider for the tallest column height in blocks
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder height(IntProvider height) {
            this.height = height;
            return this;
        }

        // Friendly builder methods

        /**
         * Sets the blocks a column cannot stand on, replacing any set before.
         * @param cannotPlaceOn the blocks a column cannot stand on
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder cannotPlaceOn(Material... cannotPlaceOn) {
            this.cannotPlaceOn = TagSet.ofBlocks(cannotPlaceOn);
            return this;
        }

        /**
         * Sets the block tag a column cannot stand on, replacing any set before.
         * @param cannotPlaceOn the key of the block tag a column cannot stand on
         * @return this builder
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public Builder cannotPlaceOn(ResourceKey cannotPlaceOn) {
            this.cannotPlaceOn = TagSet.ofBlockTag(cannotPlaceOn);
            return this;
        }

        /**
         * Builds the configuration.
         * @return the configuration
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public SteppedColumnClusterFeature build() {
            Preconditions.checkNotNull(block, "block must be set");
            Preconditions.checkNotNull(continueThrough, "continueThrough must be set");
            Preconditions.checkNotNull(canReplace, "canReplace must be set");
            Preconditions.checkNotNull(clusterReach, "clusterReach must be set");
            Preconditions.checkNotNull(columnCount, "columnCount must be set");
            Preconditions.checkNotNull(columnReach, "columnReach must be set");
            Preconditions.checkNotNull(height, "height must be set");
            Preconditions.checkArgument(clusterReach.minInclusive() >= 0 && clusterReach.maxInclusive() <= 13, "clusterReach must be between 0 and 13");
            Preconditions.checkArgument(columnCount.minInclusive() >= 1 && columnCount.maxInclusive() <= 150, "columnCount must be between 1 and 150");
            Preconditions.checkArgument(columnReach.minInclusive() >= 0 && columnReach.maxInclusive() <= 3, "columnReach must be between 0 and 3");
            Preconditions.checkArgument(height.minInclusive() >= 1 && height.maxInclusive() <= 10, "height must be between 1 and 10");
            return of(block, continueThrough, canReplace, cannotPlaceOn, clusterReach, columnCount, columnReach, height);
        }
    }
}
