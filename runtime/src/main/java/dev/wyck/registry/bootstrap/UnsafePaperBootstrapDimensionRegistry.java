package dev.wyck.registry.bootstrap;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEventType;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.entry.RegistryEntryMeta;
import io.papermc.paper.registry.event.RegistryEventTypeProviderImpl;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class UnsafePaperBootstrapDimensionRegistry extends AbstractBootstrapDimensionRegistry {

    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected RegistryEntryMeta.Buildable buildable(RegistryKey<?> apiKey, RegistryEntryMeta.ServerSide meta) {
        return new RegistryEntryMeta.Buildable(
            Registries.DIMENSION_TYPE, apiKey, org.bukkit.Keyed.class,
            meta.registryTypeMapper(), meta.serializationUpdater(),
            (_, _) -> { throw new UnsupportedOperationException("Compose-only registry"); },
            (_, _) -> { throw new UnsupportedOperationException("Compose-only registry"); },
            RegistryEntryMeta.RegistryModificationApiSupport.ADDABLE
        );
    }

    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected LifecycleEventType.Prioritizable composeEventType(RegistryKey<?> apiKey) {
        return RegistryEventTypeProviderImpl.instance().registryCompose((RegistryKey) apiKey);
    }
}
