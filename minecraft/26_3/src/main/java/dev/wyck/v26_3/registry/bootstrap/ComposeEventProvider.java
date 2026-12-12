package dev.wyck.v26_3.registry.bootstrap;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEventType;
import io.papermc.paper.registry.RegistryKey;
import io.papermc.paper.registry.event.RegistryEventProvider;
import io.papermc.paper.registry.event.RegistryEventTypeProviderImpl;
import io.papermc.paper.registry.event.type.RegistryEntryAddEventType;

@SuppressWarnings({"rawtypes", "unchecked"})
record ComposeEventProvider(RegistryKey registryKey) implements RegistryEventProvider {
    @Override
    public RegistryEntryAddEventType entryAdd() {
        throw new UnsupportedOperationException("Compose-only registry");
    }

    @Override
    public LifecycleEventType.Prioritizable compose() {
        return RegistryEventTypeProviderImpl.instance().registryCompose(this);
    }
}
