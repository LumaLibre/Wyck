package dev.wyck.decode.worldgen.function;

import dev.wyck.worldgen.function.DensityFunction;
import dev.wyck.worldgen.function.misc.DomainWarp;
import dev.wyck.worldgen.function.misc.Marker;
import dev.wyck.worldgen.function.misc.YClampedGradient;
import net.minecraft.world.level.levelgen.densityfunction.generator.GradientFunction;
import net.minecraft.world.level.levelgen.densityfunction.op.upscale.UpscaleFunction;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class DensityFunctionDecoders extends AbstractDensityFunctionDecoders {

    public DensityFunctionDecoders() {
        register("domain_warp", this::decodeDomainWarp);
        register("upscale", this::decodeInterpolation);
    }

    private Marker decodeInterpolation(Object function) {
        var op = (UpscaleFunction) function;
        if (!op.x().equals(op.z()) || op.x().mode() != UpscaleFunction.Mode.INTERPOLATE_LINEAR
            || op.y().mode() != UpscaleFunction.Mode.INTERPOLATE_LINEAR) {
            throw new IllegalArgumentException("Wyck interpolation requires linear upscale with equal X/Z cells");
        }
        return Marker.of(null, Marker.Type.INTERPOLATED, DensityFunction.decode(op.input()),
            op.x().cellSize(), op.y().cellSize());
    }

    @Override
    protected YClampedGradient decodeGradient(GradientFunction gradient) {
        if (gradient.fromCoordinate() instanceof GradientFunction.Coordinate.Absolute from
            && gradient.toCoordinate() instanceof GradientFunction.Coordinate.Absolute to) {
            return YClampedGradient.of(from.coordinate(), to.coordinate(), gradient.fromValue(), gradient.toValue());
        }
        throw new IllegalArgumentException("Wyck gradients require absolute coordinates");
    }

    private DomainWarp decodeDomainWarp(Object value) {
        var warp = (net.minecraft.world.level.levelgen.densityfunction.op.DomainWarpFunction) value;
        return DomainWarp.of(
            DensityFunction.decode(warp.input()),
            DensityFunction.decode(warp.offsetX()),
            DensityFunction.decode(warp.offsetY()),
            DensityFunction.decode(warp.offsetZ())
        );
    }
}
