package dev.wyck.v26_3.decode.worldgen.blockpredicates;

import dev.wyck.decode.FastReflection;
import dev.wyck.decode.worldgen.blockpredicates.AbstractBlockPredicateDecoders;
import dev.wyck.worldgen.blockpredicates.MatchingFluidsPredicate;
import dev.wyck.worldgen.material.FluidType;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class BlockPredicateDecoders extends AbstractBlockPredicateDecoders {

    public BlockPredicateDecoders() {
        register("matching_fluids", predicate -> {
            HolderSet<Fluid> fluids = FastReflection.read(predicate, "fluids");
            var types = fluids.stream().map(holder -> FluidType.TRANSLATOR.fromNms(holder.value())).toList();
            return MatchingFluidsPredicate.of(offset(predicate), types);
        });
    }
}
