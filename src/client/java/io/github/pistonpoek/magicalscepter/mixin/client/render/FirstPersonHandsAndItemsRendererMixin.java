package io.github.pistonpoek.magicalscepter.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import io.github.pistonpoek.magicalscepter.model.effects.ScepterAnimations;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemUseAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public class FirstPersonHandsAndItemsRendererMixin {
    @Shadow
    private void applyItemArmTransform(PoseStack poseStack, HumanoidArm arm, float inverseArmHeight) {

    }

    @WrapOperation(
            method = "submitArmWithItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemUseAnimation;hasCustomArmTransform()Z"
            )
    )
    private boolean wrapCustomArmTransform(
            ItemUseAnimation instance,
            Operation<Boolean> original,
            @Local(name = "inverseArmHeight", argsOnly = true) float inverseArmHeight,
            @Local(name = "attack", argsOnly = true) float attack,
            @Local(name = "poseStack", argsOnly = true) PoseStack poseStack,
            @Local(name = "arm") HumanoidArm arm,
            @Local(name = "invert") int invert
    ) {
        boolean hasCustom = original.call(instance);

        if (instance == ItemUseAnimation.MAGICALSCEPTER_SCEPTER) {
            if (!hasCustom) {
                this.applyItemArmTransform(poseStack, arm, inverseArmHeight);
            }

            ScepterAnimations.firstPersonSwing(
                    attack,
                    poseStack,
                    invert,
                    arm
            );

            return true;
        }

        return hasCustom;
    }
}
