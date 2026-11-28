package io.github.pistonpoek.magicalscepter.mixin;

import net.minecraft.world.item.ItemUseAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.MixinIntrinsics;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ItemUseAnimation.class)
public enum ItemUseAnimationMixin {
    MAGICALSCEPTER_SCEPTER(MixinIntrinsics.currentEnumOrdinal(), "magicalscepter_scepter");

    @Shadow
    ItemUseAnimationMixin(final int id, final String name) {

    }

    @Shadow
    ItemUseAnimationMixin(final int id, final String name, final boolean customArmTransform) {

    }
}
