package dev.wyck.tags;

import com.google.common.base.Preconditions;
import dev.wyck.keys.ResourceKey;
import dev.wyck.registry.internal.RegistryId;
import dev.wyck.registry.internal.WyckRegistry;
import dev.wyck.util.Either;
import dev.wyck.util.Lazy;
import dev.wyck.util.WorldgenConversions;
import dev.wyck.util.internal.InternalReflectUtil;
import net.minecraft.core.HolderSet;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

@NullMarked
@ApiStatus.Internal
public final class TagSetImpl<T extends Keyed, U> implements TagSet<T> {

    private final @Nullable ResourceKey resourceKey;
    private final Either<Set<T>, TagKey> value;
    private final RegistryId registryId;
    private final Lazy<WyckRegistry> registry;

    public TagSetImpl(@Nullable ResourceKey resourceKey, RegistryId registryId, Either<Set<T>, TagKey> value) {
        this.resourceKey = resourceKey;
        this.value = value;
        this.registryId = registryId;
        this.registry = WyckRegistry.lazy(registryId);
    }

    @Override
    @SuppressWarnings("unchecked")
    public net.minecraft.core.HolderSet<U> asHolderSet() {
        net.minecraft.core.Registry<U> nmsRegistry = registry.get().asHandle();

        return value.fold(
            elements -> {
                net.minecraft.resources.ResourceKey<? extends net.minecraft.core.Registry<U>> registryKey = nmsRegistry.key();

                return WorldgenConversions.toHolderSet(elements, (element) -> {
                    Key kyoriKey = element.key();
                    net.minecraft.resources.Identifier id = net.minecraft.resources.Identifier.fromNamespaceAndPath(kyoriKey.namespace(), kyoriKey.value());
                    net.minecraft.resources.ResourceKey<U> elementKey = net.minecraft.resources.ResourceKey.create(registryKey, id);
                    return nmsRegistry.getOrThrow(elementKey);
                });
            },
            tagKey -> {
                net.minecraft.tags.TagKey<U> tag = (net.minecraft.tags.TagKey<U>) tagKey.toMinecraft();
                Optional<net.minecraft.core.HolderSet.Named<U>> bound = nmsRegistry.get(tag);
                if (bound.isPresent()) {
                    return bound.get();
                }

                //noinspection ConstantConditions
                if (Bukkit.getServer() == null) { // TODO: checking bootstrap utility
                    return net.minecraft.core.HolderSet.emptyNamed(nmsRegistry, tag);
                }
                return nmsRegistry.getOrThrow(tag);
            }
        );
    }

    @Override
    @SuppressWarnings("unchecked")
    public net.minecraft.tags.TagKey<U> asTagKey() {
        return value.fold(
            elements -> {
                net.minecraft.core.Registry<U> nmsRegistry = registry.get().asHandle();

                Set<net.minecraft.core.Holder<U>> target = new HashSet<>(this.asHolderSet().stream().toList());

                return nmsRegistry.getTags()
                    .filter(named -> new HashSet<>(named.stream().toList()).equals(target))
                    .map(net.minecraft.core.HolderSet.Named::key)
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("could not find a tag for " + elements));
            },
            tag -> {
                return tag.asHandle();
            }
        );
    }

    @Override
    public Object toMinecraft() {
        return value.fold(
            _ -> this.asHolderSet(),
            _ -> this.asTagKey()
        );
    }

    @Override
    public TagSet<T> register() {
        return bind(false);
    }

    @Override
    public TagSet<T> append() {
        return bind(true);
    }

    private TagSet<T> bind(boolean merge) {
        Preconditions.checkState(resourceKey != null, "cannot register a TagSet without a resourceKey");
        Preconditions.checkState(value.left().isPresent(), "cannot register a TagSet that has no contents to bind to");

        net.minecraft.core.Registry<U> nms = registry.get().asHandle();
        net.minecraft.resources.Identifier identifier = resourceKey.identifier();
        net.minecraft.tags.TagKey<U> newTag = net.minecraft.tags.TagKey.create(nms.key(), identifier);

        Map<net.minecraft.tags.TagKey<U>, List<net.minecraft.core.Holder<U>>> merged = new HashMap<>();
        nms.getTags().forEach(named -> merged.put(named.key(), named.stream().toList()));

        List<net.minecraft.core.Holder<U>> bound = merged.get(newTag);
        if (merge) {
            Set<net.minecraft.core.Holder<U>> union = new LinkedHashSet<>(bound == null ? List.of() : bound);
            union.addAll(this.asHolderSet().stream().toList());
            merged.put(newTag, List.copyOf(union));
        } else {
            Preconditions.checkArgument(bound == null, "tag already exists: " + identifier);
            merged.put(newTag, this.asHolderSet().stream().toList());
        }

        net.minecraft.tags.TagLoader.LoadResult<U> result = new net.minecraft.tags.TagLoader.LoadResult<>(nms.key(), merged);
        prepareReload(nms, result).apply();
        return this;
    }

    // Only bootstrap tags are reused by prepareTagReload. Others (including vanilla
    // tags loaded from data packs in 26.4) would leave existing references stale.
    private static <T> Registry.PendingTags<T> prepareReload(Registry<T> registry, net.minecraft.tags.TagLoader.LoadResult<T> result) {
        if (!(registry instanceof MappedRegistry<T> mapped)) {
            return registry.prepareTagReload(result);
        }

        Map<net.minecraft.tags.TagKey<T>, HolderSet.Named<T>> frozen = InternalReflectUtil.getFieldValue(mapped, "frozenTags");
        List<net.minecraft.tags.TagKey<T>> temporary = new ArrayList<>();
        try {
            mapped.getTags().forEach(named -> {
                if (frozen.putIfAbsent(named.key(), named) == null) {
                    temporary.add(named.key());
                }
            });
            return mapped.prepareTagReload(result);
        } finally {
            temporary.forEach(frozen::remove);
        }
    }

    @Override
    public Optional<ResourceKey> resourceKey() {
        return Optional.ofNullable(this.resourceKey);
    }

    @Override
    public Either<Set<T>, TagKey> value() {
        return this.value;
    }

    @Override
    public RegistryId registryId() {
        return this.registryId;
    }

    @Override
    public Key key() {
        if (this.resourceKey == null) {
            throw new NoSuchElementException("resourceKey not present");
        }
        return this.resourceKey;
    }

    @Override
    public String toString() {
        return "TagSetImpl{" +
            "resourceKey=" + resourceKey +
            ", value=" + value +
            ", registryId=" + registryId +
            '}';
    }
}
