package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class MarioBallEntity extends ThrowableProjectile {
    private int bounceAmount = 2;
    private float bouncePower = 0.35F;


    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        System.out.print("touched");
        BlockPos blockPos = hitResult.getBlockPos();
        BlockState state = this.level().getBlockState(blockPos);
        Level level = this.level();
        double HeightImpact = hitResult.getLocation().y - blockPos.getY();
        double HeightBlock = state.getCollisionShape(this.level(), blockPos).max(Direction.Axis.Y);

        if (this.bounceAmount > 0 && HeightImpact >= HeightBlock - 0.1) {
            if (hitResult.getDirection() == Direction.UP) {
                Vec3 vSpeed = this.getDeltaMovement();
                this.setDeltaMovement(vSpeed.x,bouncePower,vSpeed.z);
                this.bounceAmount -= 1;
            } else {
                destroyParticle(ParticleTypes.CLOUD,hitResult);
            }
        }else {
            destroyParticle(ParticleTypes.CLOUD,hitResult);
        }
        super.onHitBlock(hitResult);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    private void destroyParticle(ParticleOptions particle, BlockHitResult hitResult){
        Level level = level();

        if (!level.isClientSide()) {
            ((ServerLevel) level).sendParticles(
                    particle,
                    hitResult.getLocation().x + 0.5 ,hitResult.getLocation().y + 0.5,hitResult.getLocation().z + 0.5,
                    20,
                    .1,.1,.1,
                    1
            );
            discard();
        }
    }
}
