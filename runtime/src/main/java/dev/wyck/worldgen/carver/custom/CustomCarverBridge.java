package dev.wyck.worldgen.carver.custom;

import com.mojang.serialization.MapCodec;
import dev.wyck.factory.ConstructWireProvider;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import org.bukkit.craftbukkit.util.RandomSourceWrapper;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public abstract class CustomCarverBridge<C> implements WorldCarver {
    protected final CustomCarver<C> delegate;
    protected final C config;
    private final MapCodec<CustomCarverBridge<C>> codec;

    public CustomCarverBridge(CustomCarver<C> delegate, C config) {
        this.delegate = delegate;
        this.config = config;
        this.codec = MapCodec.unit(() -> this);
    }

    @Override public int getRange() { return delegate.range(); }

    @Override
    public boolean isStartChunk(RandomSource random) {
        return delegate.isStartChunk(config, new RandomSourceWrapper.RandomWrapper(random));
    }

    private static final ConstructWireProvider<CustomCarverBridge<?>> WIRE =
        ConstructWireProvider.create("dev.wyck.*?.worldgen.carver.custom.CustomCarverImpl");

    public static <C> CustomCarverBridge<?> create(CustomCarver<C> delegate, C config) {
        return WIRE.construct(delegate, config);
    }

    @Override public MapCodec<? extends WorldCarver> codec() { return codec; }
}
