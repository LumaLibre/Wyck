package dev.wyck.v26_3.registry.level;

import dev.wyck.level.LevelCreator;
import dev.wyck.level.entity.LevelSpawner;
import dev.wyck.registry.level.AbstractLevelFactory;
import dev.wyck.util.internal.InternalReflectUtil;
import io.papermc.paper.world.PaperWorldLoader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.CustomSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.WorldGenSettings;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.storage.SavedDataStorage;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;

@ApiStatus.Internal
public final class SimpleLevelFactory extends AbstractLevelFactory {

    @Override
    protected ServerLevel createLevel(MinecraftServer minecraftServer, WorldGenSettings genSettings, ResourceKey<Level> dimensionKey,
                                   LevelStem stem, ResourceKey<LevelStem> stemKey, LevelCreator world,
                                   PaperWorldLoader.LoadedWorldData loadedWorldData) {
        long biomeZoomSeed = BiomeManager.obfuscateSeed(genSettings.options().seed());

        SavedDataStorage savedDataStorage = new SavedDataStorage(
            minecraftServer.storageSource.getDimensionPath(dimensionKey).resolve(LevelResource.DATA.id()),
            minecraftServer.getFixerUpper(),
            minecraftServer.registryAccess()
        );
        savedDataStorage.set(WorldGenSettings.TYPE, genSettings);

        List<CustomSpawner> spawners = new ArrayList<>();
        for (LevelSpawner spawner : world.spawners()) {
            spawners.add((CustomSpawner) spawner.toMinecraft(savedDataStorage));
        }

        //noinspection DataFlowIssue
        return new ServerLevel(
            minecraftServer,
            InternalReflectUtil.getFieldValue(minecraftServer, "executor"),
            minecraftServer.storageSource,
            genSettings,
            dimensionKey,
            stem,
            minecraftServer.getWorldData().isDebugWorld(),
            biomeZoomSeed,
            spawners,
            true,
            stemKey,
            world.environment(),
            null,
            null,
            savedDataStorage,
            loadedWorldData
        );
    }
}
