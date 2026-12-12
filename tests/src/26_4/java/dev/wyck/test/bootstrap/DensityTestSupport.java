package dev.wyck.test.bootstrap;

import dev.wyck.util.BootstrapSafeMinecraftRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;

final class DensityTestSupport {
    static final RandomState STATE = RandomState.createForTesting(
        BootstrapSafeMinecraftRegistries.getter(Registries.NOISE), 0L,
        BootstrapSafeMinecraftRegistries.mappedRegistry(Registries.NOISE_SETTINGS)
            .getOrThrow(NoiseGeneratorSettings.OVERWORLD).value()
    );

    private DensityTestSupport() {
    }

    static float sample(DensityFunction function) {
        return STATE.sampleBlockValueUncached(function, 0, 0, 0);
    }
}
