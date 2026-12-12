package dev.wyck.worldgen.structure.templatesystem;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunctions;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.List;

@NullMarked
@ApiStatus.Internal
public record CornerConstraintImpl(List<DensityPredicate> densityPredicates) implements CornerConstraint {

    @Override
    public Object toMinecraft() {
        return new net.minecraft.world.level.levelgen.structure.templatesystem.CornerConstraint(
            densityPredicates.stream().map(CornerConstraintImpl::toMinecraft).toList()
        );
    }

    private static net.minecraft.world.level.levelgen.structure.templatesystem.CornerConstraint.DensityPredicate toMinecraft(DensityPredicate predicate) {
        DensityFunction function = predicate.densityFunction().asHandle();
        Holder<DensityFunction> holder = function instanceof DensityFunctions.HolderHolder reference
            ? reference.function() : Holder.direct(function);
        return new net.minecraft.world.level.levelgen.structure.templatesystem.CornerConstraint.DensityPredicate(
            holder, predicate.acceptableDensity().asHandle(), predicate.padding(),
            predicate.corners().toNms(net.minecraft.world.level.levelgen.structure.templatesystem.CornersToCheck.class),
            predicate.requiredCorners().asHandle()
        );
    }
}
