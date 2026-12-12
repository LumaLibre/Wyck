package dev.wyck.v26_3.paper.configs;

import org.jetbrains.annotations.ApiStatus;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.loader.ConfigurationLoader;
import org.spongepowered.configurate.yaml.NodeStyle;
import org.spongepowered.configurate.yaml.YamlConfigurationLoader;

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
