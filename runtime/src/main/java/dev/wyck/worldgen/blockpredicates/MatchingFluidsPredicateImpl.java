package dev.wyck.worldgen.blockpredicates;

import dev.wyck.util.WorldgenConversions;
import dev.wyck.worldgen.material.FluidType;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import org.bukkit.util.BlockVector;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import static dev.wyck.worldgen.material.FluidStateImpl.baseType;

@NullMarked
@ApiStatus.Internal
public record MatchingFluidsPredicateImpl(
    @Override BlockVector offset,
    @Override List<FluidType> fluids
) implements MatchingFluidsPredicate {
    public static final StatePropertiesPredicate FLOWING =
        StatePropertiesPredicate.Builder.properties().hasProperty(FlowingFluid.SOURCE, false).build();

    @Override
    public Object toMinecraft() {
        var groups = fluids.stream().collect(Collectors.groupingBy(type -> {
            if (type == FluidType.EMPTY) {
                return BlockPredicate.ANY_FLUID_STATE;
            }
            return baseType(type) == type ? BlockPredicate.FLUID_SOURCE_BLOCK : FLOWING;
        }, LinkedHashMap::new, Collectors.toList()));
        var predicates = groups.entrySet().stream().map(group -> BlockPredicate.matchesFluids(
            WorldgenConversions.toVec3i(offset), group.getValue().stream().map(type -> baseType(type).<Fluid>toNms()).toList(), group.getKey()
        )).toList();
        return predicates.size() == 1 ? predicates.getFirst() : BlockPredicate.anyOf(predicates);
    }
}
