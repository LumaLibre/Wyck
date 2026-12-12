package dev.wyck.renderer.packet.data;

import dev.wyck.annotations.AsOf;
import org.jspecify.annotations.NullMarked;

/**
 * Controls how often a virtual biome's position condition is evaluated.
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public enum BiomeResolution {
    /** Uses the server's biome resolution. */
    NATIVE,
    /** Evaluates each block independently (MC 26.4+). */
    BLOCK,
    /** Evaluates the minimum block coordinates of each 4 by 4 by 4 cell once per render. */
    QUART
}
