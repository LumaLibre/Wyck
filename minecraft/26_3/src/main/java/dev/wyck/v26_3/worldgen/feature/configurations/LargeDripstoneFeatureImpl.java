package dev.wyck.v26_3.worldgen.feature.configurations;

import dev.wyck.util.WorldgenConversions;
import dev.wyck.worldgen.feature.configurations.LargeDripstoneFeature;
import dev.wyck.worldgen.valueproviders.FloatProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import org.bukkit.Material;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.Set;

@NullMarked
@ApiStatus.Internal
public record LargeDripstoneFeatureImpl(
    @Override Set<Material> replaceableBlocks,
    @Override int floorToCeilingSearchRange,
    @Override IntProvider columnRadius,
    @Override FloatProvider heightScale,
    @Override float maxColumnRadiusToCaveHeightRatio,
    @Override FloatProvider stalactiteBluntness,
    @Override FloatProvider stalagmiteBluntness,
    @Override FloatProvider windSpeed,
    @Override int minRadiusForWind,
    @Override float minBluntnessForWind
) implements LargeDripstoneFeature {
    @Override
    public Object toMinecraft() {
        return new net.minecraft.world.level.levelgen.feature.LargeDripstoneFeature(
            WorldgenConversions.toBlockHolderSet(replaceableBlocks),
            floorToCeilingSearchRange,
            columnRadius.asHandle(),
            heightScale.asHandle(),
            maxColumnRadiusToCaveHeightRatio,
            stalactiteBluntness.asHandle(),
            stalagmiteBluntness.asHandle(),
            windSpeed.asHandle(),
            minRadiusForWind,
            minBluntnessForWind
        );
    }
}
