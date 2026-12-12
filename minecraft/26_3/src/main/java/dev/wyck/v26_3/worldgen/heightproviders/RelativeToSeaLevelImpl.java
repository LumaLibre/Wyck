package dev.wyck.v26_3.worldgen.heightproviders;

import dev.wyck.worldgen.heightproviders.RelativeToSeaLevel;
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
