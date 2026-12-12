package dev.wyck.decode.worldgen.material;

import dev.wyck.worldgen.material.FluidState;
import dev.wyck.worldgen.material.FluidType;
import dev.wyck.wrapper.decode.Decodable;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class FluidStateDecoder implements Decodable<FluidState, net.minecraft.world.level.material.FluidState> {

    @Override
    public FluidState decode(net.minecraft.world.level.material.FluidState state) {
        if (state.isEmpty()) {
            return FluidState.empty();
        }

        FluidType fluid = FluidType.TRANSLATOR.fromNms(state.getType());
        return state.isSource()
            ? FluidState.source(fluid, false)
            : FluidState.flowing(flowingType(fluid), state.getAmount(), false);
    }

    public static FluidType flowingType(FluidType type) {
        return switch (type) {
            case WATER -> FluidType.FLOWING_WATER;
            case LAVA -> FluidType.FLOWING_LAVA;
            default -> type;
        };
    }
}
