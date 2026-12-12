package dev.wyck.v26_3.decode.worldgen.heightproviders;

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
        return switch (anchor) {
            case net.minecraft.world.level.levelgen.VerticalAnchor.Absolute a -> Absolute.of(a.y());
            case net.minecraft.world.level.levelgen.VerticalAnchor.AboveBottom a -> AboveBottom.of(a.offset());
            case net.minecraft.world.level.levelgen.VerticalAnchor.BelowTop a -> BelowTop.of(a.offset());
            case net.minecraft.world.level.levelgen.VerticalAnchor.RelativeToSeaLevel a -> RelativeToSeaLevel.of(a.offset());
            default -> throw new IllegalArgumentException("Unknown vertical anchor " + anchor);
        };
    }
}
