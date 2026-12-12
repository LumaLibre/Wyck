package dev.wyck.v26_3.worldgen.function.misc;

import dev.wyck.keys.ResourceKey;
import dev.wyck.registry.internal.RegistryId;
import dev.wyck.registry.internal.WyckRegistry;
import dev.wyck.util.Lazy;
import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.worldgen.function.misc.DomainWarp;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record DomainWarpImpl(
    @Override Optional<ResourceKey> resourceKey,
    @Override DensityFunction input,
    @Override DensityFunction offsetX,
    @Override DensityFunction offsetY,
    @Override DensityFunction offsetZ
) implements DomainWarp {

    private static final Lazy<WyckRegistry> REGISTRY = WyckRegistry.lazy(RegistryId.DENSITY_FUNCTION);

    @Override
    public Object toMinecraft() {
        throw new UnsupportedOperationException("DomainWarp requires Minecraft 26.4 or later");
    }

    @Override
    public DomainWarp register() {
        ResourceKey key = this.resourceKey.orElseThrow();
        REGISTRY.get().register(key, this);
        return this;
    }

    @Override
    public Key key() {
        return this.resourceKey.orElseThrow();
    }
}
