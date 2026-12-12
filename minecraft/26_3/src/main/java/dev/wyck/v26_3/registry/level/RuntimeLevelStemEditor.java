package dev.wyck.v26_3.registry.level;

import dev.wyck.registry.level.AbstractLevelStemEditor;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class RuntimeLevelStemEditor extends AbstractLevelStemEditor {

    @Override
    protected RandomState randomState(ServerLevel level, ChunkGenerator randomGenerator) {
        RegistryAccess registries = level.registryAccess();
        long seed = level.getSeed();
        if (randomGenerator instanceof NoiseBasedChunkGenerator noiseGen) {
            return RandomState.create(
                registries.lookupOrThrow(Registries.NOISE), seed, noiseGen.generatorSettings().value());
        } else {
            return RandomState.create(
                registries.lookupOrThrow(Registries.NOISE), seed,
                registries.lookupOrThrow(Registries.NOISE_SETTINGS).getOrThrow(NoiseGeneratorSettings.OVERWORLD).value());
        }
    }

    @Override
    protected ChunkGeneratorStructureState structureState(ServerLevel level, ChunkGenerator generator, RandomState randomState) {
        return generator.createState(level.registryAccess().lookupOrThrow(Registries.STRUCTURE_SET),
            randomState, level.getSeed(), level.spigotConfig);
    }
}
