package com.marioaddon.marioaddonmod.entity.custom;

import com.marioaddon.marioaddonmod.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class MarioIceBallEntity extends MarioBallEntity{
    private int radius = 1;
    private int tickEffectTime = 0;

    public MarioIceBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.tickEffectTime = input.getIntOr("TickEffectTime",this.tickEffectTime);
        this.radius = input.getIntOr("Radius",this.radius);

        super.readAdditionalSaveData(input);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putInt("TickEffectTime",this.tickEffectTime);
        output.putInt("Radius",this.radius);

        super.addAdditionalSaveData(output);
    }

    @Override
    protected ParticleOptions getParticle() {
        return ParticleTypes.SNOWFLAKE;
    }

    @Override
    protected void tickServer(ServerLevel serverLevel) {
        if (!this.isInWater()){
            icingBlock(serverLevel);
        }

        super.tickServer(serverLevel);
    }

    private void icingBlock(ServerLevel serverLevel) {
        Vec3 currentPos = this.position();
        Vec3 to = currentPos.add(this.getDeltaMovement());


        BlockHitResult hit = serverLevel.clip(new ClipContext(
                currentPos,to,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.SOURCE_ONLY,
                this
        ));

        if (hit.getType() == HitResult.Type.BLOCK) {
            BlockPos blockPos = hit.getBlockPos();

            if (serverLevel.getFluidState(blockPos).is(FluidTags.WATER)) {
                serverLevel.setBlockAndUpdate(blockPos, Blocks.FROSTED_ICE.defaultBlockState());
                serverLevel.scheduleTick(blockPos, Blocks.FROSTED_ICE, Mth.nextInt(this.getRandom(),20,120));
            }

            FrozeDisc(serverLevel, blockPos);
        }
    }

    private void FrozeDisc(ServerLevel serverLevel,BlockPos center) {
        int r2 = radius * radius;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (x * x + z * z <= r2) {
                    pos.set(center.getX() + x, center.getY(), center.getZ() + z);
                    if (serverLevel.getFluidState(pos).is(FluidTags.WATER)) {
                        serverLevel.setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
                        serverLevel.scheduleTick(pos.immutable(), Blocks.FROSTED_ICE, Mth.nextInt(this.getRandom(),20,120));
                    }
                }
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);

        Entity entity = hitResult.getEntity();

        if (entity instanceof LivingEntity){
            ((LivingEntity)entity).addEffect(new MobEffectInstance(ModEffects.ICE_EFFECT, this.tickEffectTime), this);
        }

    }
}
