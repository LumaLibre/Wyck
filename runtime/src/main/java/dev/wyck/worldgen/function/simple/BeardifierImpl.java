package dev.wyck.worldgen.function.simple;

import dev.wyck.keys.ResourceKey;
import net.kyori.adventure.key.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public record BeardifierImpl() implements Beardifier {

    private static final ResourceKey KEY = ResourceKey.minecraft("beardifier");

    @Override
    public Object toMinecraft() {
        return net.minecraft.world.level.levelgen.densityfunction.DensityFunctions.beardifier();
    }

    @Override
    public Optional<ResourceKey> resourceKey() {
        return Optional.of(KEY);
    }

    @Override
    public Key key() {
        return KEY;
    }
}
