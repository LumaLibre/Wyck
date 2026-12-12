package dev.wyck.v26_3.worldgen.structure.pools.elements;

import dev.wyck.worldgen.placement.PlacedFeature;
import dev.wyck.worldgen.structure.pools.Projection;
import dev.wyck.worldgen.structure.pools.elements.FeaturePoolElement;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record FeaturePoolElementImpl(
    @Override Projection projection,
    @Override PlacedFeature feature,
    @Override Optional<CornerConstraint> cornerConstraint
) implements FeaturePoolElement {

    @Override
    public Object toMinecraft() {
        return StructurePoolElement.feature(this.feature.<Holder<net.minecraft.world.level.levelgen.placement.PlacedFeature>>asHandle())
            .apply(this.projection.toNms(net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection.class));
    }
}
