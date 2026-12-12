package dev.wyck.v26_3.worldgen.structure.templatesystem;

import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.List;
import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record CornerConstraintImpl(List<DensityPredicate> densityPredicates) implements CornerConstraint {

    @Override
    public Object toMinecraft() {
        return Optional.empty();
    }
}
