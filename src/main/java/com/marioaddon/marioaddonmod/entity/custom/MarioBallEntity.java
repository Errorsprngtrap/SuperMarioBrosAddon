package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

public class MarioBallEntity extends ThrowableProjectile {
    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        System.out.print("touched");
        super.onHitBlock(hitResult);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

}
