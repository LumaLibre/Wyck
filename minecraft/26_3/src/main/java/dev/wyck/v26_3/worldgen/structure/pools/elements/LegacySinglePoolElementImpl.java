package dev.wyck.v26_3.worldgen.structure.pools.elements;

import com.mojang.datafixers.util.Either;
import dev.wyck.worldgen.structure.pools.Projection;
import dev.wyck.worldgen.structure.pools.elements.LegacySinglePoolElement;
import dev.wyck.worldgen.structure.pools.elements.PoolElements;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import dev.wyck.worldgen.structure.templatesystem.LiquidSettings;
import dev.wyck.worldgen.structure.templatesystem.ProcessorList;
import dev.wyck.worldgen.structure.templatesystem.StructureTemplate;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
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
        PoolElements.constructor(net.minecraft.world.level.levelgen.structure.pools.LegacySinglePoolElement.class,
            Either.class, Holder.class, StructureTemplatePool.Projection.class, Optional.class);

    @Override
    public Object toMinecraft() {
        return PoolElements.construct(CONSTRUCTOR, Either.left(template.key().identifier()), processors.toMinecraft(),
            projection.toNms(StructureTemplatePool.Projection.class),
            overrideLiquidSettings.map(it -> it.toNms(net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings.class)));
    }
}
