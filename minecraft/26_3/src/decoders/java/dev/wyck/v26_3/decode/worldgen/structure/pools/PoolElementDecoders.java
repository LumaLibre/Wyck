package dev.wyck.v26_3.decode.worldgen.structure.pools;

import dev.wyck.worldgen.structure.templatesystem.CornerConstraint;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
@ApiStatus.Internal
public final class PoolElementDecoders extends dev.wyck.decode.worldgen.structure.pools.PoolElementDecoders {

    @Override
    protected @Nullable CornerConstraint cornerConstraint(StructurePoolElement element) {
        return null;
    }
}
