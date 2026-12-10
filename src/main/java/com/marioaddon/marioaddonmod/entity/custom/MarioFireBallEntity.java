package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;

public class MarioFireBallEntity extends MarioBallEntity{
    public MarioFireBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


}
