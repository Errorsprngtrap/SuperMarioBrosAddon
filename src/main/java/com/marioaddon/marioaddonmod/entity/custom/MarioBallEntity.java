package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;

public class MarioBallEntity extends ThrowableProjectile {
    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }



}
