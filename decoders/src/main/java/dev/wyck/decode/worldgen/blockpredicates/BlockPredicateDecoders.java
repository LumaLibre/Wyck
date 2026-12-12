package dev.wyck.decode.worldgen.blockpredicates;

import dev.wyck.decode.FastReflection;
import dev.wyck.decode.worldgen.material.FluidStateDecoder;
import dev.wyck.worldgen.HeightmapType;
import dev.wyck.worldgen.blockpredicates.BelowHeightmapPredicate;
import dev.wyck.worldgen.blockpredicates.MatchingFluidsPredicate;
import dev.wyck.worldgen.material.FluidType;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.List;
import java.util.stream.Stream;

import static dev.wyck.worldgen.blockpredicates.MatchingFluidsPredicateImpl.FLOWING;

@NullMarked
@ApiStatus.Internal
public final class BlockPredicateDecoders extends AbstractBlockPredicateDecoders {

    public BlockPredicateDecoders() {
        register("below_heightmap", predicate -> {
            var below = (net.minecraft.world.level.levelgen.blockpredicates.BelowHeightmapPredicate) predicate;
            return BelowHeightmapPredicate.of(HeightmapType.TRANSLATOR.fromNms(below.heightmap()));
        });
        register("matching_fluids", predicate -> {
            HolderSet<Fluid> fluids = FastReflection.read(predicate, "fluids");
            var types = fluids.stream().map(holder -> FluidType.TRANSLATOR.fromNms(holder.value())).toList();
            return MatchingFluidsPredicate.of(offset(predicate), decodeMatches(predicate, types));
        });
    }

    private static List<FluidType> decodeMatches(BlockPredicate predicate, List<FluidType> types) {
        StatePropertiesPredicate state = FastReflection.read(predicate, "statePredicate");
        if (state.equals(FLOWING)) {
            return types.stream().map(FluidStateDecoder::flowingType).toList();
        }
        if (state.equals(BlockPredicate.FLUID_SOURCE_BLOCK)) {
            return types;
        }
        if (state.equals(BlockPredicate.ANY_FLUID_STATE)) {
            return types.stream().flatMap(type -> Stream.of(type, FluidStateDecoder.flowingType(type))).distinct().toList();
        }
        throw new IllegalArgumentException("Unsupported fluid state filter " + state);
    }
}
