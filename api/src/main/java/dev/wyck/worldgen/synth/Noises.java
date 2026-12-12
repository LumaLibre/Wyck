package dev.wyck.worldgen.synth;

import dev.wyck.annotations.AsOf;
import dev.wyck.annotations.Generated;
import dev.wyck.keys.KeyChains;
import dev.wyck.keys.ResourceKey;
import java.lang.String;
import java.lang.UnsupportedOperationException;
import org.jspecify.annotations.NullMarked;

/**
 * Auto-generated. Do not modify!
 * Run ./gradlew generateSources to regenerate.
 * <p>
 * Typed references that point to vanilla's noise parameters.
 * </p>
 *
 *
 * @since 2.4.0
 * @version 4.0.0
 * @author Wyck codegen
 */
@NullMarked
@AsOf("2.4.0")
@Generated("2026-12-12T09:06:36.538823Z")
public final class Noises {
    // From: Noises
    @AsOf("2.4.0")
    public static final NoiseParameters TEMPERATURE = reference("temperature");
    @AsOf("2.4.0")
    public static final NoiseParameters VEGETATION = reference("vegetation");
    @AsOf("2.4.0")
    public static final NoiseParameters CONTINENTALNESS = reference("continentalness");
    @AsOf("2.4.0")
    public static final NoiseParameters EROSION = reference("erosion");
    @AsOf("2.4.0")
    public static final NoiseParameters TEMPERATURE_LARGE = reference("temperature_large");
    @AsOf("2.4.0")
    public static final NoiseParameters VEGETATION_LARGE = reference("vegetation_large");
    @AsOf("2.4.0")
    public static final NoiseParameters CONTINENTALNESS_LARGE = reference("continentalness_large");
    @AsOf("2.4.0")
    public static final NoiseParameters EROSION_LARGE = reference("erosion_large");
    @AsOf("2.4.0")
    public static final NoiseParameters RIDGE = reference("ridge");
    @AsOf("2.4.0")
    public static final NoiseParameters SHIFT = reference("offset");
    @AsOf("2.4.0")
    public static final NoiseParameters TEMPERATURE_NETHER = reference("nether/temperature");
    @AsOf("2.4.0")
    public static final NoiseParameters VEGETATION_NETHER = reference("nether/vegetation");
    @AsOf("2.4.0")
    public static final NoiseParameters AQUIFER_BARRIER = reference("aquifer_barrier");
    @AsOf("2.4.0")
    public static final NoiseParameters AQUIFER_FLUID_LEVEL_FLOODEDNESS = reference("aquifer_fluid_level_floodedness");
    @AsOf("2.4.0")
    public static final NoiseParameters AQUIFER_LAVA = reference("aquifer_lava");
    @AsOf("2.4.0")
    public static final NoiseParameters AQUIFER_FLUID_LEVEL_SPREAD = reference("aquifer_fluid_level_spread");
    @AsOf("2.4.0")
    public static final NoiseParameters PILLAR = reference("pillar");
    @AsOf("2.4.0")
    public static final NoiseParameters PILLAR_RARENESS = reference("pillar_rareness");
    @AsOf("2.4.0")
    public static final NoiseParameters PILLAR_THICKNESS = reference("pillar_thickness");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_2D = reference("spaghetti_2d");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_2D_ELEVATION = reference("spaghetti_2d_elevation");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_2D_MODULATOR = reference("spaghetti_2d_modulator");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_2D_THICKNESS = reference("spaghetti_2d_thickness");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_3D_1 = reference("spaghetti_3d_1");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_3D_2 = reference("spaghetti_3d_2");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_3D_RARITY = reference("spaghetti_3d_rarity");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_3D_THICKNESS = reference("spaghetti_3d_thickness");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_ROUGHNESS = reference("spaghetti_roughness");
    @AsOf("2.4.0")
    public static final NoiseParameters SPAGHETTI_ROUGHNESS_MODULATOR = reference("spaghetti_roughness_modulator");
    @AsOf("2.4.0")
    public static final NoiseParameters CAVE_ENTRANCE = reference("cave_entrance");
    @AsOf("2.4.0")
    public static final NoiseParameters CAVE_LAYER = reference("cave_layer");
    @AsOf("2.4.0")
    public static final NoiseParameters CAVE_CHEESE = reference("cave_cheese");
    @AsOf("2.4.0")
    public static final NoiseParameters ORE_VEININESS = reference("ore_veininess");
    @AsOf("2.4.0")
    public static final NoiseParameters ORE_VEIN_A = reference("ore_vein_a");
    @AsOf("2.4.0")
    public static final NoiseParameters ORE_VEIN_B = reference("ore_vein_b");
    @AsOf("2.4.0")
    public static final NoiseParameters ORE_GAP = reference("ore_gap");
    @AsOf("2.4.0")
    public static final NoiseParameters NOODLE = reference("noodle");
    @AsOf("2.4.0")
    public static final NoiseParameters NOODLE_THICKNESS = reference("noodle_thickness");
    @AsOf("2.4.0")
    public static final NoiseParameters NOODLE_RIDGE_A = reference("noodle_ridge_a");
    @AsOf("2.4.0")
    public static final NoiseParameters NOODLE_RIDGE_B = reference("noodle_ridge_b");
    @AsOf("2.4.0")
    public static final NoiseParameters JAGGED = reference("jagged");
    @AsOf("2.4.0")
    public static final NoiseParameters SURFACE = reference("surface");
    @AsOf("2.4.0")
    public static final NoiseParameters SURFACE_SECONDARY = reference("surface_secondary");
    @AsOf("2.4.0")
    public static final NoiseParameters CLAY_BANDS_OFFSET = reference("clay_bands_offset");
    @AsOf("2.4.0")
    public static final NoiseParameters BADLANDS_PILLAR = reference("badlands_pillar");
    @AsOf("2.4.0")
    public static final NoiseParameters BADLANDS_PILLAR_ROOF = reference("badlands_pillar_roof");
    @AsOf("2.4.0")
    public static final NoiseParameters BADLANDS_SURFACE = reference("badlands_surface");
    @AsOf("2.4.0")
    public static final NoiseParameters ICEBERG_PILLAR = reference("iceberg_pillar");
    @AsOf("2.4.0")
    public static final NoiseParameters ICEBERG_PILLAR_ROOF = reference("iceberg_pillar_roof");
    @AsOf("2.4.0")
    public static final NoiseParameters ICEBERG_SURFACE = reference("iceberg_surface");
    @AsOf("4.0.0")
    public static final NoiseParameters ICE_CAVE_GRADIENT = reference("ice_cave_gradient");
    @AsOf("2.4.0")
    public static final NoiseParameters SULFUR_CAVE_GRADIENT = reference("sulfur_cave_gradient");
    @AsOf("2.4.0")
    public static final NoiseParameters SWAMP = reference("surface_swamp");
    @AsOf("2.4.0")
    public static final NoiseParameters CALCITE = reference("calcite");
    @AsOf("2.4.0")
    public static final NoiseParameters GRAVEL = reference("gravel");
    @AsOf("2.4.0")
    public static final NoiseParameters POWDER_SNOW = reference("powder_snow");
    @AsOf("2.4.0")
    public static final NoiseParameters PACKED_ICE = reference("packed_ice");
    @AsOf("2.4.0")
    public static final NoiseParameters ICE = reference("ice");
    @AsOf("2.4.0")
    public static final NoiseParameters SOUL_SAND_LAYER = reference("soul_sand_layer");
    @AsOf("2.4.0")
    public static final NoiseParameters GRAVEL_LAYER = reference("gravel_layer");
    @AsOf("2.4.0")
    public static final NoiseParameters PATCH = reference("patch");
    @AsOf("4.0.0")
    public static final NoiseParameters SMALL_PATCH = reference("small_patch");
    @AsOf("2.4.0")
    public static final NoiseParameters NETHERRACK = reference("netherrack");
    @AsOf("2.4.0")
    public static final NoiseParameters NETHER_WART = reference("nether_wart");
    @AsOf("2.4.0")
    public static final NoiseParameters NETHER_STATE_SELECTOR = reference("nether_state_selector");

    Noises() {
        throw new UnsupportedOperationException("Not intended for instantiation");
    }

    private static NoiseParameters reference(String path) {
        NoiseParameters keyed = NoiseParameters.reference(ResourceKey.minecraft(path));
        KeyChains.NOISE.append(keyed);
        return keyed;
    }
}
