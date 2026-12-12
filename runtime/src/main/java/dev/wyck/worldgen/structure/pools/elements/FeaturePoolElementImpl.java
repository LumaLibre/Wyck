package dev.wyck.worldgen.structure.pools.elements;

import dev.wyck.worldgen.placement.PlacedFeature;
import dev.wyck.worldgen.structure.pools.Projection;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.lang.reflect.Constructor;
import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record FeaturePoolElementImpl(
    @Override Projection projection,
    @Override PlacedFeature feature,
    @Override Optional<CornerConstraint> cornerConstraint
) implements FeaturePoolElement {

    private static final Constructor<net.minecraft.world.level.levelgen.structure.pools.FeaturePoolElement> CONSTRUCTOR =
        PoolElements.constructor(net.minecraft.world.level.levelgen.structure.pools.FeaturePoolElement.class,
            Holder.class, StructureTemplatePool.Projection.class, Optional.class);

    @Override
    public Object toMinecraft() {
        return PoolElements.construct(CONSTRUCTOR, feature.toMinecraft(), projection.toNms(StructureTemplatePool.Projection.class),
            cornerConstraint.map(CornerConstraint::toMinecraft));
    }
}
