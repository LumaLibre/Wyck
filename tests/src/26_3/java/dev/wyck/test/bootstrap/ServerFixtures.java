package dev.wyck.test.bootstrap;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.LevelChunkSection;

public final class ServerFixtures {
    private ServerFixtures() {
    }

    public static Registry<?> ruleTests() {
        return BuiltInRegistries.RULE_TEST;
    }

    static Holder<Biome> biomeAt(LevelChunkSection section, int x, int y, int z) {
        return section.getNoiseBiome(x >> 2, y >> 2, z >> 2);
    }
}
