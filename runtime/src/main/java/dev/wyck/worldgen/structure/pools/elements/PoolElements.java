package dev.wyck.worldgen.structure.pools.elements;

import com.mojang.datafixers.util.Either;
import dev.wyck.worldgen.structure.pools.Projection;
import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import dev.wyck.worldgen.structure.templatesystem.LiquidSettings;
import dev.wyck.worldgen.structure.templatesystem.ProcessorList;
import dev.wyck.worldgen.structure.templatesystem.StructureTemplate;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.lang.reflect.Constructor;
import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public final class PoolElements {

    private PoolElements() {
    }

    // Minecraft's template and feature constructors are protected. Its public factories omit constraints.
    public static <T extends StructurePoolElement> Constructor<T> constructor(Class<T> type, Class<?>... parameters) {
        try {
            Constructor<T> constructor = type.getDeclaredConstructor(parameters);
            constructor.setAccessible(true);
            return constructor;
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Missing constructor for " + type.getSimpleName(), e);
        }
    }

    public static <T extends StructurePoolElement> T construct(Constructor<T> constructor, Object... arguments) {
        try {
            return constructor.newInstance(arguments);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not construct " + constructor.getDeclaringClass().getSimpleName(), e);
        }
    }

    static <T extends StructurePoolElement> Constructor<T> templateConstructor(Class<T> type) {
        return constructor(type, Either.class, Holder.class, StructureTemplatePool.Projection.class, Optional.class, Optional.class);
    }

    static <T extends StructurePoolElement> T template(Constructor<T> constructor, StructureTemplate template,
        ProcessorList processors, Projection projection, Optional<LiquidSettings> liquids, Optional<CornerConstraint> constraint) {
        return construct(constructor, Either.left(template.key().identifier()), processors.toMinecraft(),
            projection.toNms(StructureTemplatePool.Projection.class),
            liquids.map(it -> it.toNms(net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings.class)),
            constraint.map(CornerConstraint::toMinecraft));
    }
}
