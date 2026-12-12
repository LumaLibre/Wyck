package dev.wyck.test.bootstrap.decode;

import dev.wyck.factory.Versions;
import dev.wyck.test.bootstrap.MinecraftBootstrap;
import dev.wyck.util.BootstrapSafeMinecraftRegistries;
import dev.wyck.worldgen.noise.Noise;
import dev.wyck.worldgen.noise.NoiseRouter;
import dev.wyck.worldgen.noise.types.NoiseGeneratorSettings;
import dev.wyck.worldgen.noise.types.ReferencedNoise;
import dev.wyck.worldgen.surface.SurfaceRule;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.material.rule.BlockRule;
import net.minecraft.world.level.levelgen.material.rule.SequenceRule;
import org.bukkit.Material;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@ExtendWith(MinecraftBootstrap.class)
class NoiseSettingsDecodeTest {

    @Test
    void defaultBlockIsAppliedAfterMaterialRules() {
        net.minecraft.world.level.levelgen.NoiseGeneratorSettings settings = NoiseGeneratorSettings.builder()
            .defaultBlock(Material.DEEPSLATE)
            .surfaceRule(SurfaceRule.block(Material.GRASS_BLOCK))
            .noiseRouter(NoiseRouter.builder().build())
            .build().asHandle();

        var decoded = Noise.decode(settings);
        var rule = settings.materialRule().value();
        if (Versions.ACTIVE == Versions.V26_3.version()) {
            assertEquals(Material.DEEPSLATE, decoded.defaultBlock().getMaterial());
            assertEquals(Blocks.GRASS_BLOCK.defaultBlockState(), assertInstanceOf(BlockRule.class, rule).resultState());
        } else {
            assertEquals(Material.AIR, decoded.defaultBlock().getMaterial());
            var sequence = assertInstanceOf(SequenceRule.class, rule).sequence();
            assertEquals(Blocks.GRASS_BLOCK.defaultBlockState(), assertInstanceOf(BlockRule.class, sequence.getFirst()).resultState());
            assertEquals(Blocks.DEEPSLATE.defaultBlockState(), assertInstanceOf(BlockRule.class, sequence.getLast()).resultState());
        }
    }

    @Test
    @Disabled("not yet fixed")
    void referencesAndEveryVanillaInlineNoiseSettingDecode() {
        var registry = BootstrapSafeMinecraftRegistries.mappedRegistry(Registries.NOISE_SETTINGS);
        registry.entrySet().forEach(entry -> {
            assertInstanceOf(ReferencedNoise.class, Noise.decode(registry.get(entry.getKey()).orElseThrow()));
            NoiseGeneratorSettings decoded = assertInstanceOf(NoiseGeneratorSettings.class,
                Noise.decode(Holder.direct(entry.getValue())));
            assertEquals(entry.getValue().seaLevel(), decoded.seaLevel());
            assertEquals(entry.getValue().spawnTarget().size(), decoded.spawnTarget().size());
        });
    }
}
