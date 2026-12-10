package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

public class MarioFireBallEntity extends MarioBallEntity{


    public MarioFireBallEntity(EntityType<? extends ThrowableProjectile> type, Level level, ParticleOptions particle) {
        super(type, level, particle);
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
    }
}
