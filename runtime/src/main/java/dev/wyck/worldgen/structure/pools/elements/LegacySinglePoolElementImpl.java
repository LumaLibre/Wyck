package dev.wyck.worldgen.structure.pools.elements;

import dev.wyck.worldgen.structure.pools.Projection;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import dev.wyck.worldgen.structure.templatesystem.LiquidSettings;
import dev.wyck.worldgen.structure.templatesystem.ProcessorList;
import dev.wyck.worldgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.lang.reflect.Constructor;
import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record LegacySinglePoolElementImpl(
    @Override StructureTemplate template,
    @Override ProcessorList processors,
    @Override Projection projection,
    @Override Optional<LiquidSettings> overrideLiquidSettings,
    @Override Optional<CornerConstraint> cornerConstraint
) implements LegacySinglePoolElement {

    private static final Constructor<net.minecraft.world.level.levelgen.structure.pools.LegacySinglePoolElement> CONSTRUCTOR =
        PoolElements.templateConstructor(net.minecraft.world.level.levelgen.structure.pools.LegacySinglePoolElement.class);

    @Override
    public Object toMinecraft() {
        return PoolElements.template(CONSTRUCTOR, template, processors, projection, overrideLiquidSettings, cornerConstraint);
    }
}
