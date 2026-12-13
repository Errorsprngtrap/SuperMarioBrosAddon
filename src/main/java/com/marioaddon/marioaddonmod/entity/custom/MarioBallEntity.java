package com.marioaddon.marioaddonmod.entity.custom;

import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class MarioBallEntity extends ThrowableProjectile {
    private int bounceAmount = 2;
    private float bouncePower = 0.35F;
    private float waterBouncePower = 0.6F;
    private float waterInertia = 0.95F;
    protected float damage = 4.0F;

    public MarioBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    //tick
    @Override
    public void tick() {
        super.tick();

        if (this.isInWater()) {
            this.setDeltaMovement(this.getDeltaMovement().scale(waterInertia / 0.8F));
        }

        if (level() instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel) level();
           tickServer(serverLevel);
        }
    }

    protected void tickServer(ServerLevel serverLevel) {
        trailParticle(serverLevel);
        surroundingBlock(serverLevel);
        surroundingEntity(serverLevel);
    }

    protected void trailParticle(ServerLevel serverLevel) {
        ((ServerLevel) level()).sendParticles(
                getParticle(),
                this.position().x,this.position().y,this.position().z,
                5,
                .001,.001,.001,
                0.05
        );
    }

    //data stuff
    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putFloat("Damage", this.damage);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.damage = input.getFloatOr("Damage", this.damage);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    //getter and setter
    protected ParticleOptions getParticle() {
        return ParticleTypes.CLOUD;
    }


    //on block hit
    private boolean canBounce(BlockHitResult hitResult){
        BlockPos blockPos = hitResult.getBlockPos();
        BlockState state = this.level().getBlockState(blockPos);
        double HeightImpact = hitResult.getLocation().y - blockPos.getY();
        double HeightBlock = state.getCollisionShape(this.level(), blockPos).max(Direction.Axis.Y);

        if (this.bounceAmount > 0 && HeightImpact >= HeightBlock - 0.1) {
            if (hitResult.getDirection() == Direction.UP) {
                return true;
            }
        }
        return false;
    }

    protected void onBounce(){
        Vec3 vSpeed = this.getDeltaMovement();
        if (this.isInWater()){
            this.setDeltaMovement(vSpeed.x,waterBouncePower,vSpeed.z);

        }else{
            this.setDeltaMovement(vSpeed.x,bouncePower,vSpeed.z);
        }

        this.bounceAmount -= 1;
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        if (canBounce(hitResult)) {
            onBounce();
            hitBlockEffect(hitResult);
        } else {
            hitBlockEffect(hitResult);
            destroyParticle(hitResult);
        }
        super.onHitBlock(hitResult);
    }

    protected void hitBlockEffect(BlockHitResult hitResult) {

    }

    protected void surroundingBlock(ServerLevel serverLevel){

    }

    //particles
    private void destroyParticle(BlockHitResult hitResult){
        Level level = level();

        if (!level.isClientSide()) {
            ((ServerLevel) level).sendParticles(
                    getParticle(),
                    hitResult.getLocation().x + 0.5 ,hitResult.getLocation().y + 0.5,hitResult.getLocation().z + 0.5,
                    60,
                    .002,.002,.002,
                    0.2
            );
            discard();
        }
    }

    //entity hit
    protected void damageEntity(EntityHitResult hitResult){
        Entity entity = hitResult.getEntity();
        if (this.damage > 0 && level() instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel) level();
            entity.hurtServer(serverLevel,entity.damageSources().generic(),damage);
        }
    }

    protected void applyEffecty(EntityHitResult hitResult){

    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        damageEntity(hitResult);
        applyEffecty(hitResult);
        discard();
    }

    protected void surroundingEntity(ServerLevel serverLevel){

    }


}
