package dev.wyck.v26_3.decode.worldgen.feature;

import dev.wyck.decode.Decoders;
import dev.wyck.decode.worldgen.feature.AbstractFeatureConfigurationDecoders;
import dev.wyck.worldgen.feature.configurations.LargeDripstoneFeature;
import dev.wyck.worldgen.valueproviders.FloatProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class FeatureConfigurationDecoders extends AbstractFeatureConfigurationDecoders {

    public FeatureConfigurationDecoders() {
        register("large_dripstone", this::decodeLargeFeature);
    }

    private LargeDripstoneFeature decodeLargeFeature(Feature feature) {
        var config = (net.minecraft.world.level.levelgen.feature.LargeDripstoneFeature) feature;
        return LargeDripstoneFeature.of(
            Decoders.materials(config.replaceableBlocks()),
            config.floorToCeilingSearchRange(), IntProvider.decode(config.columnRadius()), FloatProvider.decode(config.heightScale()),
            config.maxColumnRadiusToCaveHeightRatio(), FloatProvider.decode(config.stalactiteBluntness()),
            FloatProvider.decode(config.stalagmiteBluntness()), FloatProvider.decode(config.windSpeed()),
            config.minRadiusForWind(), config.minBluntnessForWind()
        );
    }
}
