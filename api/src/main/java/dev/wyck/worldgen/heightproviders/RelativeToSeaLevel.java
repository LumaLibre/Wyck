package dev.wyck.worldgen.heightproviders;

import dev.wyck.annotations.AsOf;
import dev.wyck.factory.ConstructWireProvider;
import org.jspecify.annotations.NullMarked;

/**
 * A vertical anchor measured in blocks above or below sea level.
 *
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public interface RelativeToSeaLevel extends VerticalAnchor {

    /**
     * Positive offsets move the anchor up and negative offsets move it down.
     * @return the offset from sea level in blocks
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    int offset();

    /**
     * Creates a vertical anchor relative to sea level.
     * @param offset the offset from sea level in blocks
     * @return a vertical anchor at the given offset from sea level
     * @since 4.0.0
     */
    @AsOf("4.0.0")
    static RelativeToSeaLevel of(int offset) {
        record Holder() {
            static final ConstructWireProvider<RelativeToSeaLevel> WIRE = ConstructWireProvider.create("dev.wyck.*?.worldgen.heightproviders.RelativeToSeaLevelImpl");
        }
        return Holder.WIRE.construct(offset);
    }
}
