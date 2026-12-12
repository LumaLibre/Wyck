package dev.wyck.v26_3.decode.worldgen.noise;

import dev.wyck.decode.worldgen.noise.AbstractNoiseDecoder;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class NoiseDecoder extends AbstractNoiseDecoder {

    @Override
    protected BlockState defaultBlock(net.minecraft.world.level.levelgen.NoiseGeneratorSettings settings) {
        return settings.defaultBlock();
    }
}
