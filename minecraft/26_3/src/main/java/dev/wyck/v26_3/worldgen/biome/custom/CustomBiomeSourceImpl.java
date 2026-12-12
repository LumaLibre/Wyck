package dev.wyck.v26_3.worldgen.biome.custom;

import dev.wyck.worldgen.biome.custom.CustomBiomeSource;
import dev.wyck.worldgen.biome.custom.CustomBiomeSourceBridge;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.Climate;

public final class CustomBiomeSourceImpl extends CustomBiomeSourceBridge {
    public CustomBiomeSourceImpl(CustomBiomeSource delegate) {
        super(delegate);
    }

    @Override
    public BiomeResolver createResolver(Climate.Sampler sampler) {
        return (x, y, z) -> resolveBiome(x, y, z, sampler);
    }
}
