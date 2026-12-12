package dev.wyck.worldgen.material;

import com.google.common.base.Preconditions;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public record FluidStateImpl(
    @Override FluidType fluid,
    @Override int amount,
    @Override boolean isSource,
    @Override boolean falling
) implements FluidState {

    public FluidStateImpl {
        Preconditions.checkNotNull(fluid, "fluid");
        if (fluid == FluidType.EMPTY) {
            Preconditions.checkArgument(amount == 0, "empty fluid states must have an amount of 0, got %s", amount);
        } else if (isSource) {
            Preconditions.checkArgument(amount == 8, "source fluid states must have an amount of 8, got %s", amount);
        } else {
            Preconditions.checkArgument(amount >= 1 && amount <= 8, "amount must be within [1, 8], got %s", amount);
        }
    }

    @Override
    public Object toMinecraft() {
        Fluid resolved = baseType(fluid).toNms();
        if (resolved instanceof FlowingFluid flowing) {
            return isSource ? flowing.getSource() : flowing.getFlowing(amount);
        }
        return resolved.defaultFluidState();
    }

    public static FluidType baseType(FluidType type) {
        return switch (type) {
            case FLOWING_LAVA -> FluidType.LAVA;
            case FLOWING_WATER -> FluidType.WATER;
            default -> type;
        };
    }
}
