package io.github.pistonpoek.magicalscepter.util;

import io.github.pistonpoek.magicalscepter.mixin.ParrotEntityMixin;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for the parrot entity.
 */
public class ParrotEntityUtil {
    /**
     * Add sound for parrots to mimic specified entity type.
     *
     * @param entityType    Entity type to mimic.
     * @param sound         Parrot mimic sound event.
     */
    public static void AddMobSound(EntityType<?> entityType, SoundEvent sound) {
        Map<EntityType<?>, SoundEvent> mobSounds = ParrotEntityMixin.getMobSounds();

        if (!(mobSounds instanceof HashMap)) {
            mobSounds = new HashMap<>(mobSounds);
            ParrotEntityMixin.setMobSounds(mobSounds);
        }

        mobSounds.put(entityType, sound);
    }
}
