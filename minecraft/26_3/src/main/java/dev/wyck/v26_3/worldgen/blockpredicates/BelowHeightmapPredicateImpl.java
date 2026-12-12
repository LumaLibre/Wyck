package dev.wyck.v26_3.worldgen.blockpredicates;

import dev.wyck.worldgen.HeightmapType;
import dev.wyck.worldgen.blockpredicates.BelowHeightmapPredicate;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record BelowHeightmapPredicateImpl(HeightmapType heightmap) implements BelowHeightmapPredicate {
    @Override
    public Object toMinecraft() {
        throw new UnsupportedOperationException("BelowHeightmapPredicate requires Minecraft 26.4 or later");
    }
}
