package dev.wyck.worldgen.function.simple;

import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import org.jspecify.annotations.NullMarked;

/**
 * Adds the terrain adaptation of nearby structures to the density, which is what carves the space a
 * structure sits in or builds the ground beneath it. Vanilla adds it to the final density of its
 * noise routers.
 *
 * @see <a href="https://minecraft.wiki/w/Density_function#beardifier">Density function - beardifier</a>
 * @see dev.wyck.worldgen.structure.TerrainAdaptation
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface Beardifier extends SimpleFunction {

    /** The beardifier density function. */
    @AsOf("4.0.0")
    Beardifier INSTANCE = of();

    private static Beardifier of() {
        record Holder() {
            static final ConstructWireProvider<Beardifier> WIRE = ConstructWireProvider.create("dev.wyck.worldgen.function.simple.BeardifierImpl");
        }
        return Holder.WIRE.construct();
    }
}
