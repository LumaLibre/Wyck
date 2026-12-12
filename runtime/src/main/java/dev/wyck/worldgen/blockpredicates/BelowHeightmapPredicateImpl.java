package dev.wyck.worldgen.blockpredicates;

import dev.wyck.worldgen.HeightmapType;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record BelowHeightmapPredicateImpl(HeightmapType heightmap) implements BelowHeightmapPredicate {
    @Override
    public Object toMinecraft() {
        return BlockPredicate.belowHeightmap(this.heightmap().toNms(net.minecraft.world.level.levelgen.Heightmap.Types.class));
    }
}
