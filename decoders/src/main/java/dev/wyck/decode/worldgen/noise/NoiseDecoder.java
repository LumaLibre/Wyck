package dev.wyck.decode.worldgen.noise;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class NoiseDecoder extends AbstractNoiseDecoder {

    @Override
    protected BlockState defaultBlock(net.minecraft.world.level.levelgen.NoiseGeneratorSettings settings) {
        return Blocks.AIR.defaultBlockState();
    }
}
