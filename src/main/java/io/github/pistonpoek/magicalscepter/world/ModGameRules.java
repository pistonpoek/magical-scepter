package io.github.pistonpoek.magicalscepter.world;

import com.mojang.serialization.Codec;
import io.github.pistonpoek.magicalscepter.util.ModIdentifier;
import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.*;

import java.util.function.ToIntFunction;

/**
 * Mod specific class that provides similar functionality to respective vanilla class.
 *
 * @see net.minecraft.world.level.gamerules.GameRules
 */
public class ModGameRules {
    public static final GameRule<Integer> MAX_SPELL_CASTS = registerIntRule(
            "max_spell_casts", GameRuleCategory.MISC, 65536, 0);

    /**
     * Initialize the class for the static fields.
     */
    public static void init() {

    }

    public static String getDescriptionTranslationKey(GameRule<?> gameRule) {
        return gameRule.getDescriptionId() + ".description";
    }

    private static GameRule<Boolean> registerBooleanRule(String name, GameRuleCategory category, boolean defaultValue) {
        return register(
                name,
                category,
                GameRuleType.BOOL,
                BooleanArgument.INSTANCE,
                Codec.BOOL,
                defaultValue,
                FeatureFlagSet.of(),
                GameRuleTypeVisitor::visitBoolean,
                value -> value ? 1 : 0
        );
    }

    private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue,
                                                     int minValue) {
        return registerIntRule(name, category, defaultValue, MinMaxBounds.Bounds.atLeast(minValue), FeatureFlagSet.of());
    }

    private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue,
                                                     int minValue, int maxValue) {
        return registerIntRule(name, category, defaultValue, MinMaxBounds.Bounds.between(minValue, maxValue), FeatureFlagSet.of());
    }

    private static GameRule<Integer> registerIntRule(String name, GameRuleCategory category, int defaultValue,
                                                     MinMaxBounds.Bounds<Integer> bounds, FeatureFlagSet requiredFeatures
    ) {
        return register(
                name,
                category,
                GameRuleType.INT,
                new IntegerArgument(bounds),
                ExtraCodecs.inRange(Codec.INT, bounds.asRange()),
                defaultValue,
                requiredFeatures,
                GameRuleTypeVisitor::visitInteger,
                value -> value
        );
    }

    private static <T> GameRule<T> register(
            String name,
            GameRuleCategory category,
            GameRuleType type,
            SerializableArgument.ContextFree<T> argument,
            Codec<T> codec,
            T defaultValue,
            FeatureFlagSet requiredFeatures,
            GameRules.VisitorCaller<T> acceptor,
            ToIntFunction<T> commandResultSupplier
    ) {
        return Registry.register(
                BuiltInRegistries.GAME_RULE, ModIdentifier.of(name),
                new GameRule<>(category, type, argument, acceptor, codec, commandResultSupplier,
                        defaultValue, requiredFeatures)
        );
    }
}
