package dev.wyck.worldgen.heightproviders;

import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record RelativeToSeaLevelImpl(int offset) implements RelativeToSeaLevel {
    @Override
    public Object toMinecraft() {
        return net.minecraft.world.level.levelgen.VerticalAnchor.relativeToSeaLevel(offset);
    }
}
