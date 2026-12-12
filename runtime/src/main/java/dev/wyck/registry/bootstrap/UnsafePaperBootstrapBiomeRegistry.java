package dev.wyck.registry.bootstrap;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEventType;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.entry.RegistryEntryMeta;
import io.papermc.paper.registry.event.RegistryEventTypeProviderImpl;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class UnsafePaperBootstrapBiomeRegistry extends AbstractBootstrapBiomeRegistry {

    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected RegistryEntryMeta.Buildable buildable(RegistryEntryMeta.ServerSide meta) {
        return new RegistryEntryMeta.Buildable(
            meta.mcKey(), meta.apiKey(), meta.classToPreload(),
            meta.registryTypeMapper(), meta.serializationUpdater(),
            (_, _) -> { throw new UnsupportedOperationException("Compose-only registry"); },
            (_, _) -> { throw new UnsupportedOperationException("Compose-only registry"); },
            RegistryEntryMeta.RegistryModificationApiSupport.ADDABLE
        );
    }

    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected LifecycleEventType.Prioritizable composeEventType() {
        return RegistryEventTypeProviderImpl.instance().registryCompose((RegistryKey) RegistryKey.BIOME);
    }
}
