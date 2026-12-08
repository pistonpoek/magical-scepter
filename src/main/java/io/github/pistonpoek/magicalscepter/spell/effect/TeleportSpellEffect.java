package io.github.pistonpoek.magicalscepter.spell.effect;

import com.mojang.serialization.MapCodec;
import io.github.pistonpoek.magicalscepter.spell.cast.context.SpellContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.BlockUtil;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

public record TeleportSpellEffect() implements SpellEffect {
    public static final MapCodec<TeleportSpellEffect> MAP_CODEC = MapCodec.unit(new TeleportSpellEffect());

    @Override
    public void apply(SpellContext context) {
        Vec3 position = context.position();
        ServerLevel world = context.getWorld();
        Entity target = context.target();

        BlockPos blockPos = BlockPos.containing(position);
        BlockPos oldPos = target.blockPosition();

        if (!(blockPos.getY() > world.getMinY()
                && world.getWorldBorder().isWithinBounds(position)
                && world.noCollision(target, new AABB(blockPos).deflate(1.0E-6), true))) {
            return;
        }

        target.teleportTo(world, blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5, Set.of(), target.getYRot(), target.getXRot(), true);

        if (!(target instanceof LivingEntity living && living.isFallFlying())) {
            target.setDeltaMovement(target.getDeltaMovement().multiply(1.0, 0.0, 1.0));
            target.setOnGround(true);
        }

        if (target instanceof PathfinderMob pathAwareEntity) {
            pathAwareEntity.getNavigation().stop();
        }

        world.gameEvent(GameEvent.TELEPORT, blockPos, GameEvent.Context.of(target));
        int packedDiff = BlockUtil.packDifferenceInPosition(oldPos, target.blockPosition(), 127, 127, 127);
        world.levelEvent(target, LevelEvent.PARTICLES_CONSUME_EFFECT_TELEPORT, blockPos, packedDiff);
    }

    @Override
    public MapCodec<TeleportSpellEffect> getCodec() {
        return MAP_CODEC;
    }
}
