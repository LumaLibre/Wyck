package dev.wyck.worldgen.biome.custom;

import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.NoiseBiomeResolver;

public final class CustomBiomeSourceImpl extends CustomBiomeSourceBridge {
    public CustomBiomeSourceImpl(CustomBiomeSource delegate) {
        super(delegate);
    }

    @Override
    public NoiseBiomeResolver createResolver(Climate.Sampler sampler) {
        return (x, y, z) -> resolveBiome(x, y, z, sampler);
    }
}
