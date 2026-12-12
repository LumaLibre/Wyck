package dev.wyck.decode.worldgen.heightproviders;

import dev.wyck.worldgen.heightproviders.AboveBottom;
import dev.wyck.worldgen.heightproviders.Absolute;
import dev.wyck.worldgen.heightproviders.BelowTop;
import dev.wyck.worldgen.heightproviders.RelativeToSeaLevel;
import dev.wyck.worldgen.heightproviders.VerticalAnchor;
import dev.wyck.wrapper.decode.Decodable;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class VerticalAnchorDecoders implements Decodable<VerticalAnchor, net.minecraft.world.level.levelgen.VerticalAnchor> {
    @Override
    public VerticalAnchor decode(net.minecraft.world.level.levelgen.VerticalAnchor anchor) {
        return switch (anchor.type()) {
            case ABSOLUTE -> Absolute.of(anchor.offset());
            case ABOVE_BOTTOM -> AboveBottom.of(anchor.offset());
            case BELOW_TOP -> BelowTop.of(anchor.offset());
            case RELATIVE_TO_SEA_LEVEL -> RelativeToSeaLevel.of(anchor.offset());
        };
    }
}
