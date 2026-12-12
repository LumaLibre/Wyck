package dev.wyck.worldgen.structure.templatesystem;

import com.google.common.base.Preconditions;
import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import dev.wyck.util.InclusiveRange;
import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.wrapper.Wrapper;
import dev.wyck.wrapper.decode.Decoder;
import org.jspecify.annotations.NullMarked;

import java.util.List;
import java.util.Objects;

/**
 * Restricts a jigsaw piece to placements where every density predicate passes.
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface CornerConstraint extends Wrapper {

    /**
     * Gets the predicates checked against the piece's bounding box.
     * @return the density predicates in evaluation order
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    List<DensityPredicate> densityPredicates();

    /**
     * Creates a corner constraint from one to ten predicates.
     * @param predicates the required density tests
     * @return the corner constraint
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static CornerConstraint of(List<DensityPredicate> predicates) {
        Preconditions.checkArgument(!predicates.isEmpty() && predicates.size() <= 10, "Expected 1 to 10 density predicates");
        record Holder() {
            static final ConstructWireProvider<CornerConstraint> WIRE =
                ConstructWireProvider.create("dev.wyck.*?.worldgen.structure.templatesystem.CornerConstraintImpl");
        }
        return Holder.WIRE.construct(List.copyOf(predicates));
    }

    /**
     * Creates a corner constraint from one to ten predicates.
     * @param predicates the required density tests
     * @return the corner constraint
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static CornerConstraint of(DensityPredicate... predicates) {
        return of(List.of(predicates));
    }

    /**
     * Reads a Minecraft corner constraint on 26.4 or later.
     * @param minecraftConstraint the native corner constraint
     * @return the decoded constraint
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static CornerConstraint decode(Object minecraftConstraint) {
        record Holder() {
            static final Decoder<CornerConstraint> DECODER =
                Decoder.create("dev.wyck.decode.worldgen.structure.templatesystem.CornerConstraintDecoder");
        }
        return Holder.DECODER.decode(minecraftConstraint);
    }

    /**
     * Counts corners where a density function returns a value in the acceptable range.
     * @param densityFunction the density function to sample. Use a registry reference for serialization.
     * @param acceptableDensity the inclusive range of accepted values
     * @param padding the number of blocks to expand the bounding box on each side, from 0 to 8
     * @param corners the corners to sample
     * @param requiredCorners the inclusive range of matching corner counts, from 1 to 8 for all corners
     *                        or 1 to 4 for one face
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    record DensityPredicate(
        DensityFunction densityFunction,
        InclusiveRange<Double> acceptableDensity,
        int padding,
        CornersToCheck corners,
        InclusiveRange<Integer> requiredCorners
    ) {
        public DensityPredicate {
            Objects.requireNonNull(densityFunction, "densityFunction");
            Objects.requireNonNull(corners, "corners");
            Preconditions.checkArgument(acceptableDensity.minInclusive() <= acceptableDensity.maxInclusive(),
                "Invalid acceptable density range");
            Preconditions.checkArgument(padding >= 0 && padding <= 8, "Padding must be between 0 and 8");
            int limit = corners == CornersToCheck.ALL ? 8 : 4;
            Preconditions.checkArgument(requiredCorners.minInclusive() >= 1
                && requiredCorners.minInclusive() <= requiredCorners.maxInclusive()
                && requiredCorners.maxInclusive() <= limit, "Required corners must be between 1 and %s", limit);
        }

        /**
         * Checks all eight corners without padding.
         * @param densityFunction the density function to sample. Use a registry reference for serialization.
         * @param acceptableDensity the inclusive range of accepted values
         * @param requiredCorners the inclusive range of matching corner counts
         * @since 4.0.0
         */
        @AsOf("4.0.0")
        public DensityPredicate(DensityFunction densityFunction, InclusiveRange<Double> acceptableDensity,
                                InclusiveRange<Integer> requiredCorners) {
            this(densityFunction, acceptableDensity, 0, CornersToCheck.ALL, requiredCorners);
        }
    }
}
