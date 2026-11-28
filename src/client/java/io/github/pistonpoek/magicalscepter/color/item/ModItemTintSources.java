package io.github.pistonpoek.magicalscepter.color.item;

import com.mojang.serialization.MapCodec;
import io.github.pistonpoek.magicalscepter.scepter.ScepterTintSource;
import io.github.pistonpoek.magicalscepter.util.ModIdentifier;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

/**
 *
 * @see net.minecraft.client.color.item.ItemTintSources
 */
public class ModItemTintSources {
    /**
     * Initialize the class for the static fields.
     */
    public static void init() {
        register("scepter", ScepterTintSource.MAP_CODEC);
    }

    /**
     * Register an item tint source for the name.
     *
     * @param name       Name to register item tint source under.
     * @param source     Map codec of the tint source to register.
     * @param <T>        Type of item tint source to register.
     */
    private static <T extends ItemTintSource> void register(
            String name,
            MapCodec<T> source
    ) {
        Registry.register(
                BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE,
                ModIdentifier.of(name),
                source);
    }
}
