package dev.wyck.test.bootstrap;

import dev.wyck.biome.Biomes;
import dev.wyck.worldgen.biome.FixedBiomeSource;
import dev.wyck.worldgen.biome.custom.BiomeSourceContext;
import dev.wyck.worldgen.biome.custom.CustomBiomeSource;
import dev.wyck.worldgen.chunk.ChunkGenerator;
import dev.wyck.worldgen.chunk.FlatLevelSource;
import dev.wyck.worldgen.chunk.flat.FlatLevelGeneratorSettings;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import org.bukkit.Material;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MinecraftBootstrap.class)
class ChunkGeneratorTest {

    private static final LevelHeightAccessor OVERWORLD = LevelHeightAccessor.create(-64, 384);

    private static net.minecraft.world.level.block.state.BlockState layer(
        net.minecraft.world.level.chunk.ChunkGenerator generator, int y
    ) {
        var layers = ((net.minecraft.world.level.levelgen.FlatLevelSource) generator).settings().getLayers();
        int index = y - OVERWORLD.getMinY();
        return index < layers.size() ? layers.get(index) : Blocks.AIR.defaultBlockState();
    }

    private static net.minecraft.world.level.chunk.ChunkGenerator classicFlat() {
        return FlatLevelSource.builder()
                .biomeSource(FixedBiomeSource.of(Biomes.PLAINS))
                .settings(FlatLevelGeneratorSettings.builder()
                        .biome(Biomes.PLAINS)
                        .layer(Material.BEDROCK, 1)
                        .layer(Material.DIRT, 2)
                        .layer(Material.GRASS_BLOCK, 1)
                        .build())
                .build()
                .asHandle();
    }

    @Test
    void aFlatGeneratorProducesItsLayersInOrderFromTheBottom() {
        var generator = classicFlat();

        assertSame(Blocks.BEDROCK, layer(generator, -64).getBlock(), "layer 1 (bedrock) at the world floor");
        assertSame(Blocks.DIRT, layer(generator, -63).getBlock(), "layer 2 (dirt) directly above bedrock");
        assertSame(Blocks.DIRT, layer(generator, -62).getBlock(), "layer 2 is two blocks tall");
        assertSame(Blocks.GRASS_BLOCK, layer(generator, -61).getBlock(), "layer 3 (grass) on top");
        assertSame(Blocks.AIR, layer(generator, -60).getBlock(), "nothing above the last layer");
    }

    @Test
    void aFlatGeneratorReportsTheHeightItActuallyBuilt() {
        int height = classicFlat().getFirstFreeHeight(0, 0, Heightmap.Types.WORLD_SURFACE_WG, OVERWORLD, DensityTestSupport.STATE);

        assertEquals(-60, height);
    }

    @Test
    void layerThicknessIsHonored() {
        net.minecraft.world.level.chunk.ChunkGenerator thick = FlatLevelSource.builder()
                .biomeSource(FixedBiomeSource.of(Biomes.PLAINS))
                .settings(FlatLevelGeneratorSettings.builder()
                        .biome(Biomes.PLAINS)
                        .layer(Material.STONE, 10)
                        .build())
                .build()
                .asHandle();

        assertSame(Blocks.STONE, layer(thick, -64).getBlock(), "bottom of the stone layer");
        assertSame(Blocks.STONE, layer(thick, -55).getBlock(), "top of the stone layer");
        assertSame(Blocks.AIR, layer(thick, -54).getBlock(), "one past a 10-block layer");
    }

    @Test
    void aFixedBiomeSourceOffersOnlyItsOneBiome() {
        net.minecraft.world.level.biome.BiomeSource source = classicFlat().getBiomeSource();

        assertEquals(1, source.possibleBiomes().size(), "a fixed source should carry exactly one biome");
        assertEquals(Identifier.parse("minecraft:plains"),
                source.possibleBiomes().iterator().next().unwrapKey().orElseThrow().identifier());
    }

    @Test
    void theChunkGeneratorFactoryReturnsTheSameShapeAsTheBuilder() {
        net.minecraft.world.level.chunk.ChunkGenerator viaFactory = ChunkGenerator.flat()
                .biomeSource(FixedBiomeSource.of(Biomes.PLAINS))
                .settings(FlatLevelGeneratorSettings.builder()
                        .biome(Biomes.PLAINS)
                        .layer(Material.BEDROCK, 1)
                        .layer(Material.DIRT, 2)
                        .layer(Material.GRASS_BLOCK, 1)
                        .build())
                .build()
                .asHandle();

        var viaFactoryColumn = viaFactory.getBaseColumn(0, 0, OVERWORLD, DensityTestSupport.STATE);
        var viaBuilderColumn = classicFlat().getBaseColumn(0, 0, OVERWORLD, DensityTestSupport.STATE);

        for (int y = -64; y < -58; y++) {
            assertSame(viaBuilderColumn.getBlock(y), viaFactoryColumn.getBlock(y), "ChunkGenerator.flat() and FlatLevelSource.builder() disagree at y=" + y);
        }
    }

    @Test
    void disablingDecorationSuppressesFeaturesFromEveryCustomSourceBiome() {
        CustomBiomeSource source = new CustomBiomeSource(Biomes.THE_VOID, Biomes.SMALL_END_ISLANDS) {
            @Override
            public dev.wyck.biome.Biome biome(BiomeSourceContext context) {
                return Biomes.THE_VOID;
            }
        };

        net.minecraft.world.level.levelgen.FlatLevelSource generator = FlatLevelSource.builder()
            .biomeSource(source)
            .settings(FlatLevelGeneratorSettings.builder()
                .biome(Biomes.THE_VOID)
                .layer(Material.AIR, 1)
                .decoration(false)
                .build())
            .build()
            .asHandle();

        Holder<net.minecraft.world.level.biome.Biome> voidBiome = possibleBiome(generator, "the_void");
        Holder<net.minecraft.world.level.biome.Biome> smallEndIslands = possibleBiome(generator, "small_end_islands");
        int rawGeneration = GenerationStep.Decoration.RAW_GENERATION.ordinal();

        assertSame(voidBiome, generator.settings().getBiome(),
            "flat settings and the biome source should share the registry-backed biome holder");
        assertTrue(smallEndIslands.value().getGenerationSettings().features().get(rawGeneration).size() > 0,
            "the vanilla small-end-islands biome should carry its island feature");

        BiomeGenerationSettings suppressed = generator.getBiomeGenerationSettings(smallEndIslands);
        assertTrue(rawGeneration >= suppressed.features().size()
                || suppressed.features().get(rawGeneration).size() == 0,
            "decoration(false) should suppress the small End island feature");
        assertSame(suppressed, generator.getBiomeGenerationSettings(voidBiome),
            "all source biomes should use the same decoration-free flat settings");
        assertTrue(suppressed.features().stream().anyMatch(features -> features.size() > 0),
            "flat-owned handling for the AIR layer should remain available");
    }

    @Test
    void enablingDecorationRetainsFeaturesFromCustomSourceBiomes() {
        CustomBiomeSource source = new CustomBiomeSource(Biomes.THE_VOID, Biomes.SMALL_END_ISLANDS) {
            @Override
            public dev.wyck.biome.Biome biome(BiomeSourceContext context) {
                return Biomes.THE_VOID;
            }
        };

        net.minecraft.world.level.chunk.ChunkGenerator generator = FlatLevelSource.builder()
            .biomeSource(source)
            .settings(FlatLevelGeneratorSettings.builder()
                .biome(Biomes.THE_VOID)
                .layer(Material.AIR, 1)
                .decoration(true)
                .build())
            .build()
            .asHandle();

        Holder<net.minecraft.world.level.biome.Biome> smallEndIslands = possibleBiome(generator, "small_end_islands");

        assertSame(
            smallEndIslands.value().getGenerationSettings(),
            generator.getBiomeGenerationSettings(smallEndIslands),
            "decoration(true) should retain the source biome's generation settings"
        );
    }

    private static Holder<net.minecraft.world.level.biome.Biome> possibleBiome(
        net.minecraft.world.level.chunk.ChunkGenerator generator,
        String path
    ) {
        Identifier id = Identifier.withDefaultNamespace(path);
        return generator.getBiomeSource().possibleBiomes().stream()
            .filter(holder -> holder.unwrapKey().orElseThrow().identifier().equals(id))
            .findFirst()
            .orElseThrow();
    }
}
