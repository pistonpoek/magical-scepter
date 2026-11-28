package io.github.pistonpoek.magicalscepter;

import io.github.pistonpoek.magicalscepter.attack.ItemAttackCallback;
import io.github.pistonpoek.magicalscepter.color.item.ModItemTintSources;
import io.github.pistonpoek.magicalscepter.entity.ModEntityTypes;
import io.github.pistonpoek.magicalscepter.network.ClientPlayPackets;
import io.github.pistonpoek.magicalscepter.render.entity.SorcererEntityRenderer;
import io.github.pistonpoek.magicalscepter.render.entity.SpellDragonFireballRenderer;
import io.github.pistonpoek.magicalscepter.render.entity.SpellGuardianBeamRenderer;
import io.github.pistonpoek.magicalscepter.render.entity.SpellWitherSkullEntityRenderer;
import io.github.pistonpoek.magicalscepter.render.entity.model.ModEntityModelLayers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

/**
 * Initializer of the magical scepter mod for the client.
 */
@Environment(EnvType.CLIENT)
public class MagicalScepterClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayPackets.init();
        ModItemTintSources.init();

        registerEntityRenderer(ModEntityTypes.SORCERER, SorcererEntityRenderer::new);
        ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.SORCERER,
                IllagerModel::createBodyLayer);

        registerEntityRenderer(ModEntityTypes.SPELL_GUARDIAN_BEAM, SpellGuardianBeamRenderer::new);
        registerEntityRenderer(ModEntityTypes.SPELL_DRAGON_FIREBALL, SpellDragonFireballRenderer::new);
        registerEntityRenderer(ModEntityTypes.SPELL_FIRE_CHARGE, context -> new ThrownItemRenderer<>(context, 0.75F, true));
        registerEntityRenderer(ModEntityTypes.SPELL_FIREBALL, context -> new ThrownItemRenderer<>(context, 3.0F, true));
        registerEntityRenderer(ModEntityTypes.SPELL_WITHER_SKULL, SpellWitherSkullEntityRenderer::new);
        ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.WITHER_SKULL,
                SpellWitherSkullEntityRenderer::getTexturedModelData);

        ClientPreAttackCallback.EVENT.register(new ItemAttackCallback());
    }

    /**
     * register an entity renderer to the build in client registry.
     *
     * @param type Entity type to register renderer for.
     * @param renderer Renderer to register.
     * @param <T> Type of the entity to register.
     */
    private static <T extends Entity> void registerEntityRenderer(final EntityType<? extends T> type, final EntityRendererProvider<T> renderer) {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type, renderer);
    }
}