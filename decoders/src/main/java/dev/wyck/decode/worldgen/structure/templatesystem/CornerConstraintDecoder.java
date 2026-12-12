package dev.wyck.decode.worldgen.structure.templatesystem;

import dev.wyck.util.InclusiveRange;
import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import dev.wyck.worldgen.structure.templatesystem.CornersToCheck;
import dev.wyck.wrapper.decode.Decodable;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class CornerConstraintDecoder implements Decodable<CornerConstraint, net.minecraft.world.level.levelgen.structure.templatesystem.CornerConstraint> {

    @Override
    public CornerConstraint decode(net.minecraft.world.level.levelgen.structure.templatesystem.CornerConstraint constraint) {
        return CornerConstraint.of(constraint.densityPredicates().stream().map(predicate ->
            new CornerConstraint.DensityPredicate(
                DensityFunction.decode(predicate.densityFunction()),
                range(predicate.acceptableDensity()),
                predicate.padding(),
                CornersToCheck.TRANSLATOR.fromNms(predicate.corners()),
                range(predicate.requiredCorners())
            )
        ).toList());
    }

    private static <T extends Comparable<T>> InclusiveRange<T> range(net.minecraft.util.InclusiveRange<T> range) {
        return InclusiveRange.of(range.minInclusive(), range.maxInclusive());
    }
}
