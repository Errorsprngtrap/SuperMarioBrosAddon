package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class MarioBallEntity extends ThrowableProjectile {
    private int bounceAmount = 2;


    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        System.out.print("touched");

        if (this.bounceAmount > 0) {
            System.out.print("bounced");
            System.out.print(this.bounceAmount);
            System.out.print(this.position());
            this.bounceAmount -= 1;
            this.addDeltaMovement(new Vec3(0,0.5,0));
        }else {
            this.discard();
        }
        super.onHitBlock(hitResult);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

}
