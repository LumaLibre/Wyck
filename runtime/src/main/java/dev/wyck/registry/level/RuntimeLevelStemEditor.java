package dev.wyck.registry.level;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.RandomState;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class RuntimeLevelStemEditor extends AbstractLevelStemEditor {

    @Override
    protected RandomState randomState(ServerLevel level, ChunkGenerator randomGenerator) {
        return RandomState.createForGenerator(level.registryAccess().lookupOrThrow(Registries.NOISE),
            level.getSeed(), randomGenerator, level);
    }

    @Override
    protected ChunkGeneratorStructureState structureState(ServerLevel level, ChunkGenerator generator, RandomState randomState) {
        return generator.createState(level.registryAccess().lookupOrThrow(Registries.STRUCTURE_SET),
            randomState, level.getSeed(), level.paperConfig());
    }
}
