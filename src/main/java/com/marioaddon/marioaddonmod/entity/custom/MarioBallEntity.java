package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.core.Direction;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class MarioBallEntity extends ThrowableProjectile {
    private int bounceAmount = 2;
    private float bouncePower = 0.2F;


    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        System.out.print("touched");

        if (this.bounceAmount > 0) {
            if (hitResult.getDirection() == Direction.UP) {
                Vec3 vSpeed = this.getDeltaMovement();
                this.setDeltaMovement(vSpeed.x,bouncePower * bounceAmount,vSpeed.z);
                this.bounceAmount -= 1;
            } else {
                this.discard();
            }
        }else {
            this.discard();
        }
        super.onHitBlock(hitResult);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

}
