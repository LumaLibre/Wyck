package dev.wyck.decode.worldgen.feature;

import dev.wyck.decode.Decoders;
import dev.wyck.worldgen.blockpredicates.BlockPredicate;
import dev.wyck.worldgen.feature.configurations.CrevasseFeature;
import dev.wyck.worldgen.feature.configurations.LargeDripstoneFeature;
import dev.wyck.worldgen.stateproviders.BlockStateProvider;
import dev.wyck.worldgen.valueproviders.FloatProvider;
import dev.wyck.worldgen.valueproviders.IntProvider;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class FeatureConfigurationDecoders extends AbstractFeatureConfigurationDecoders {

    public FeatureConfigurationDecoders() {
        register("crevasse", this::decodeCrevasse);
        register("large_speleothem", this::decodeLargeFeature);
    }

    private LargeDripstoneFeature decodeLargeFeature(Feature feature) {
        var config = (net.minecraft.world.level.levelgen.feature.LargeSpeleothemFeature) feature;
        if (!config.baseBlock().is(Blocks.DRIPSTONE_BLOCK)) {
            throw new IllegalArgumentException("LargeDripstoneFeature requires a dripstone base");
        }
        return LargeDripstoneFeature.of(
            Decoders.materials(config.replaceableBlocks()),
            config.floorToCeilingSearchRange(), IntProvider.decode(config.columnRadius()), FloatProvider.decode(config.heightScale()),
            config.maxColumnRadiusToCaveHeightRatio(), FloatProvider.decode(config.stalactiteBluntness()),
            FloatProvider.decode(config.stalagmiteBluntness()), FloatProvider.decode(config.windSpeed()),
            config.minRadiusForWind(), config.minBluntnessForWind()
        );
    }

    private CrevasseFeature decodeCrevasse(Feature value) {
        var config = (net.minecraft.world.level.levelgen.feature.CrevasseFeature) value;
        return CrevasseFeature.of(
            config.maxWidth(), config.maxLength(), config.minFootprint(),
            config.cursorSurfaceSearchRange(), config.columnSurfaceSearchRange(),
            config.twistiness(), config.tapering(), config.turnFactor(),
            IntProvider.decode(config.carveDepth()), IntProvider.decode(config.fillDepth()),
            BlockStateProvider.decode(config.surfaceBlock()), BlockStateProvider.decode(config.fillBlock()),
            BlockPredicate.decode(config.carvableBlocks()),
            BlockPredicate.decode(config.acceptableBarrier())
        );
    }
}
