package dev.wyck.v26_3.worldgen.heightproviders;

import dev.wyck.worldgen.heightproviders.BelowTop;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record BelowTopImpl(@Override int offset) implements BelowTop {

    @Override
    public Object toMinecraft() {
        return net.minecraft.world.level.levelgen.VerticalAnchor.belowTop(offset);
    }
}
