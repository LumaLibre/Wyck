package dev.wyck.decode.worldgen.ruletest;

import dev.wyck.decode.Decoders;
import dev.wyck.decode.FastReflection;
import dev.wyck.keys.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@NullMarked
@ApiStatus.Internal
public final class RuleTestDecoders extends AbstractRuleTestDecoders {

    @Override
    protected ResourceKey discriminate(net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest minecraftObject) {
        return Decoders.registryKey(BuiltInRegistries.RULE_TEST_TYPE, FastReflection.call(minecraftObject, "codec"));
    }
}
