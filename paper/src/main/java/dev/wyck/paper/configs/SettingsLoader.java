package dev.wyck.paper.configs;

import org.geysermc.configurate.yaml.NodeStyle;
import org.geysermc.configurate.yaml.YamlConfigurationLoader;
import org.jetbrains.annotations.ApiStatus;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.loader.ConfigurationLoader;

import java.nio.file.Path;
import java.util.function.Function;

@ApiStatus.Internal
public final class SettingsLoader implements Function<Path, ConfigurationLoader<CommentedConfigurationNode>> {

    @Override
    public ConfigurationLoader<CommentedConfigurationNode> apply(Path path) {
        return YamlConfigurationLoader.builder()
            .path(path)
            .nodeStyle(NodeStyle.BLOCK)
            .indent(2)
            .build();
    }
}
