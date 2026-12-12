package dev.wyck.decode.worldgen.noise;

import dev.wyck.decode.Decoders;
import dev.wyck.keys.ResourceKey;
import dev.wyck.worldgen.noise.AquiferSettings;
import dev.wyck.worldgen.noise.NoiseRouter;
import dev.wyck.worldgen.noise.NoiseSettings;
import dev.wyck.worldgen.noise.SpawnTargetPoint;
import dev.wyck.worldgen.noise.types.NoiseGeneratorSettings;
import dev.wyck.worldgen.surface.rule.RuleSource;
import dev.wyck.wrapper.decode.Decodable;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public abstract class AbstractNoiseDecoder implements Decodable<NoiseGeneratorSettings, Object> {
    @Override
    @SuppressWarnings("deprecation") // disableMobGeneration
    public NoiseGeneratorSettings decode(Object minecraftObject) {
        ResourceKey nullableResourceKey = null;

        if (minecraftObject instanceof Holder<?> holder && holder.unwrapKey().isPresent()) {
            nullableResourceKey = Decoders.referenceKey(holder);
        }
        net.minecraft.world.level.levelgen.NoiseGeneratorSettings settings = Decoders.value(minecraftObject);
        return NoiseGeneratorSettings.of(
            nullableResourceKey,
            NoiseSettings.decode(settings.noiseSettings()),
            Decoders.blockData(defaultBlock(settings)),
            Decoders.blockData(settings.defaultFluid()),
            NoiseRouter.decode(settings.noiseRouter()),
            RuleSource.decode(settings.materialRule()),
            settings.spawnTarget().stream().map(SpawnTargetPoint::decode).toList(),
            settings.seaLevel(),
            settings.disableMobGeneration(),
            settings.aquifers().map(AquiferSettings::decode).orElse(null),
            settings.useLegacyRandomSource()
        );
    }

    protected abstract BlockState defaultBlock(net.minecraft.world.level.levelgen.NoiseGeneratorSettings settings);
}
