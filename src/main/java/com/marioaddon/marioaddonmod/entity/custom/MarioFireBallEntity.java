package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class MarioFireBallEntity extends MarioBallEntity{


    public MarioFireBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected ParticleOptions getParticle() {
        return ParticleTypes.FLAME;
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
    }

    @Override
    protected void applyEffecty(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        entity.igniteForSeconds(3);
    }

    @Override
    protected void hitBlockEffect(BlockHitResult hitResult) {
        if (this.level() instanceof ServerLevel){

            ServerLevel serverLevel = (ServerLevel) this.level();

            BlockPos blockpos = hitResult.getBlockPos();
            BlockPos posUp = blockpos.above();
            BlockState targetBlock = serverLevel.getBlockState(blockpos);

            if (targetBlock.isSolidRender() && !targetBlock.isAir()) {
                BlockState fireState = BaseFireBlock.getState(serverLevel,posUp);
                serverLevel.setBlockAndUpdate(posUp, fireState);
            }
        }
    }

    @Override
    protected void surroundingBlock() {
        Entity entity = this;

    }
}
