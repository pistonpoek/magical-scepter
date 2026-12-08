package io.github.pistonpoek.magicalscepter;

import io.github.pistonpoek.magicalscepter.advancement.criterion.ModCriteria;
import io.github.pistonpoek.magicalscepter.command.ModCommands;
import io.github.pistonpoek.magicalscepter.component.ModDataComponentTypes;
import io.github.pistonpoek.magicalscepter.enchantment.ModEnchantmentEffectComponentTypes;
import io.github.pistonpoek.magicalscepter.entity.ModEntityTypes;
import io.github.pistonpoek.magicalscepter.entity.effect.ModStatusEffects;
import io.github.pistonpoek.magicalscepter.item.ModItems;
import io.github.pistonpoek.magicalscepter.item.map.ModMapDecorationTypes;
import io.github.pistonpoek.magicalscepter.loot.context.ModLootContextParamSets;
import io.github.pistonpoek.magicalscepter.loot.function.ModLootFunctionTypes;
import io.github.pistonpoek.magicalscepter.network.packet.ModPlayPackets;
import io.github.pistonpoek.magicalscepter.particle.ModParticleTypes;
import io.github.pistonpoek.magicalscepter.predicate.component.ModComponentPredicateTypes;
import io.github.pistonpoek.magicalscepter.recipe.ModRecipeSerializer;
import io.github.pistonpoek.magicalscepter.registry.ModRegistries;
import io.github.pistonpoek.magicalscepter.scepter.ScepterInfusion;
import io.github.pistonpoek.magicalscepter.sound.ModSoundEvents;
import io.github.pistonpoek.magicalscepter.spell.cast.delay.SpellCastingManager;
import io.github.pistonpoek.magicalscepter.spell.cast.delay.SpellCastingTimerCallback;
import io.github.pistonpoek.magicalscepter.util.ModIdentifier;
import io.github.pistonpoek.magicalscepter.world.ModGameRules;
import io.github.pistonpoek.magicalscepter.world.event.ModGameEvent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.world.level.timers.TimerCallbacks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Initializer of the magical scepter mod.
 */
public class MagicalScepter implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(ModIdentifier.MOD_NAME);

    @Override
    public void onInitialize() {
        ModRegistries.init();
        ModItems.init();
        ModMapDecorationTypes.init();
        ModRecipeSerializer.init();
        ModStatusEffects.init();
        ModDataComponentTypes.init();
        ModComponentPredicateTypes.init();
        ModEntityTypes.init();
        ModLootFunctionTypes.init();
        ModLootContextParamSets.init();
        ModPlayPackets.init();
        ModCriteria.init();
        ModGameEvent.init();
        ModGameRules.init();
        ModSoundEvents.init();
        ModParticleTypes.init();
        ModEnchantmentEffectComponentTypes.init();
        ModCommands.init();

        ServerLivingEntityEvents.AFTER_DEATH.register(SpellCastingManager::afterDeath);
        ServerLivingEntityEvents.ALLOW_DAMAGE.register(ModStatusEffects::allowDamage);
        ServerLivingEntityEvents.AFTER_DAMAGE.register(ScepterInfusion::afterDamage);

        TimerCallbacks.SERVER_CALLBACKS.register(SpellCastingTimerCallback.ID,
                SpellCastingTimerCallback.MAP_CODEC);
    }
}