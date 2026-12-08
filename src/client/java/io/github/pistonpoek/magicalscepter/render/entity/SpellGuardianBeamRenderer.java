package io.github.pistonpoek.magicalscepter.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.pistonpoek.magicalscepter.entity.spell.SpellGuardianBeamEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.GuardianRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@Environment(EnvType.CLIENT)
public class SpellGuardianBeamRenderer extends EntityRenderer<SpellGuardianBeamEntity, SpellGuardianBeamRenderState> {

    public SpellGuardianBeamRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public boolean shouldRender(SpellGuardianBeamEntity entity, Frustum culler, double camX, double camY, double camZ, float partialTicks) {
        if (super.shouldRender(entity, culler, camX, camY, camZ, partialTicks)) {
            return true;
        } else {
            Entity target = entity.getTarget();
            if (target != null) {
                Vec3 targetPos = this.getPosition(target, target.getBbHeight() * 0.5, 1.0F);
                Vec3 entityPos = this.getPosition(entity, 0.0F, 1.0F);
                return culler.isVisible(new AABB(
                        entityPos.x, entityPos.y, entityPos.z,
                        targetPos.x, targetPos.y, targetPos.z)
                );
            }
            return false;
        }
    }

    private Vec3 getPosition(Entity entity, double yOffset, float delta) {
        double d = Mth.lerp(delta, entity.xOld, entity.getX());
        double e = Mth.lerp(delta, entity.yOld, entity.getY()) + yOffset;
        double f = Mth.lerp(delta, entity.zOld, entity.getZ());
        return new Vec3(d, e, f);
    }

    @Override
    public void submit(
            SpellGuardianBeamRenderState state,
            PoseStack matrixStack,
            SubmitNodeCollector orderedRenderCommandQueue,
            CameraRenderState cameraRenderState
    ) {
        super.submit(state, matrixStack, orderedRenderCommandQueue, cameraRenderState);
        Vec3 targetPos = state.targetPos;
        if (targetPos != null) {
            float f = state.ageInTicks * 0.5F % 1.0F;
            matrixStack.pushPose();
            GuardianRenderer.renderBeam(
                    matrixStack,
                    orderedRenderCommandQueue,
                    targetPos.subtract(state.x, state.y, state.z),
                    state.ageInTicks,
                    state.progress,
                    f
            );
            matrixStack.popPose();
        }
    }

    @Override
    public SpellGuardianBeamRenderState createRenderState() {
        return new SpellGuardianBeamRenderState();
    }

    @Override
    public void extractRenderState(SpellGuardianBeamEntity spellGuardianBeamEntity, SpellGuardianBeamRenderState state, float tickProgress) {
        super.extractRenderState(spellGuardianBeamEntity, state, tickProgress);
        Entity target = spellGuardianBeamEntity.getTarget();
        if (target != null) {
            state.progress = spellGuardianBeamEntity.getProgress(tickProgress);
            state.targetPos = this.getPosition(target, target.getBbHeight() * 0.5, tickProgress);
        } else {
            state.targetPos = null;
        }
    }
}
