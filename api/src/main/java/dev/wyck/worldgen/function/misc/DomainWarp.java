package dev.wyck.worldgen.function.misc;

import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import dev.wyck.keys.ResourceKey;
import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.wrapper.Registerable;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/**
 * Samples the input at coordinates displaced by three density functions.
 *
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface DomainWarp extends DensityFunction, Registerable<DomainWarp> {

    /**
     * Returns the function sampled after applying all three offsets.
     * @return the density function to sample at the displaced coordinates
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    DensityFunction input();

    /**
     * Returns the function that displaces the sample along the X axis.
     * @return the density function that supplies the X offset
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    DensityFunction offsetX();

    /**
     * Returns the function that displaces the sample along the Y axis.
     * @return the density function that supplies the Y offset
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    DensityFunction offsetY();

    /**
     * Returns the function that displaces the sample along the Z axis.
     * @return the density function that supplies the Z offset
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    DensityFunction offsetZ();

    /**
     * Creates a density function that shifts the sampling position along each axis.
     * @param input the density function to sample at the displaced coordinates
     * @param offsetX the density function that supplies the X offset
     * @param offsetY the density function that supplies the Y offset
     * @param offsetZ the density function that supplies the Z offset
     * @return a domain warp with the given input and offsets
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static DomainWarp of(DensityFunction input, DensityFunction offsetX, DensityFunction offsetY, DensityFunction offsetZ) {
        return of(null, input, offsetX, offsetY, offsetZ);
    }

    /**
     * Creates a density function that shifts the sampling position along each axis.
     * @param key the registry key, or {@code null} for an inline function
     * @param input the density function to sample at the displaced coordinates
     * @param offsetX the density function that supplies the X offset
     * @param offsetY the density function that supplies the Y offset
     * @param offsetZ the density function that supplies the Z offset
     * @return a domain warp with the given input and offsets
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static DomainWarp of(@Nullable ResourceKey key, DensityFunction input, DensityFunction offsetX,
                         DensityFunction offsetY, DensityFunction offsetZ) {
        record Holder() {
            static final ConstructWireProvider<DomainWarp> WIRE = ConstructWireProvider.create("dev.wyck.*?.worldgen.function.misc.DomainWarpImpl");
        }
        return Holder.WIRE.construct(Optional.ofNullable(key), input, offsetX, offsetY, offsetZ);
    }
}
