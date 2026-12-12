package dev.wyck.worldgen.feature.configurations;

import dev.wyck.tags.TagSet;
import dev.wyck.worldgen.blockpredicates.BlockPredicate;
import dev.wyck.worldgen.stateproviders.BlockStateProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import org.bukkit.Material;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record SteppedColumnClusterFeatureImpl(
    @Override BlockStateProvider block,
    @Override BlockPredicate continueThrough,
    @Override BlockPredicate canReplace,
    @Override TagSet<Material> cannotPlaceOn,
    @Override IntProvider clusterReach,
    @Override IntProvider columnCount,
    @Override IntProvider columnReach,
    @Override IntProvider height
) implements SteppedColumnClusterFeature {
    @Override
    public Object toMinecraft() {
        return new net.minecraft.world.level.levelgen.feature.SteppedColumnClusterFeature(
            block.asHandle(),
            continueThrough.asHandle(),
            canReplace.asHandle(),
            cannotPlaceOn.asHolderSet(),
            clusterReach.asHandle(),
            columnCount.asHandle(),
            columnReach.asHandle(),
            height.asHandle()
        );
    }
}
