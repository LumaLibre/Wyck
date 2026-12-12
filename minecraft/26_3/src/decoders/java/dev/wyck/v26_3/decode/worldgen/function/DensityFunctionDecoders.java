package dev.wyck.v26_3.decode.worldgen.function;

import dev.wyck.decode.worldgen.function.AbstractDensityFunctionDecoders;
import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.worldgen.function.misc.Marker;
import dev.wyck.worldgen.function.misc.YClampedGradient;
import net.minecraft.world.level.levelgen.densityfunction.generator.GradientFunction;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class DensityFunctionDecoders extends AbstractDensityFunctionDecoders {

    public DensityFunctionDecoders() {
        register("interpolated", this::decodeInterpolation);
    }

    private Marker decodeInterpolation(Object function) {
        var op = (net.minecraft.world.level.levelgen.densityfunction.op.InterpolatedFunction) function;
        return Marker.of(null, Marker.Type.INTERPOLATED, DensityFunction.decode(op.input()),
            op.cellSizeXz(), op.cellSizeY());
    }

    @Override
    protected YClampedGradient decodeGradient(GradientFunction gradient) {
        return YClampedGradient.of(gradient.fromCoordinate(), gradient.toCoordinate(),
            gradient.fromValue(), gradient.toValue());
    }
}
