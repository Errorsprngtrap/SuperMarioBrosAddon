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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

import java.util.HashSet;
import java.util.Set;

public class MarioFireBallEntity extends MarioBallEntity{
    protected boolean surviveInWater = false;
    private Set<BlockPos> checkedBlocks = new HashSet<BlockPos>();

    public MarioFireBallEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void tickServer(ServerLevel serverLevel) {
        if (this.isInWater() && !this.surviveInWater) {
            discard();
        }
        super.tickServer(serverLevel);
    }

    //data
    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.surviveInWater = input.getBooleanOr("surviveinwater",this.surviveInWater);
        super.readAdditionalSaveData(input);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putBoolean("surviveinwater", this.surviveInWater);
        super.addAdditionalSaveData(output);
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
    protected void surroundingBlock(ServerLevel level) {
        AABB zone = this.getBoundingBox().inflate(1);

        for (BlockPos blockpos : BlockPos.betweenClosed(
                BlockPos.containing(zone.minX,zone.minY,zone.minZ),
                BlockPos.containing(zone.maxX,zone.maxY,zone.maxZ))) {

            BlockState state = level.getBlockState(blockpos);

            if (!this.checkedBlocks.add(blockpos.immutable())) {
                if (state.is(Blocks.NETHERRACK)) {
                    BlockPos posUp = blockpos.above();
                    BlockState targetBlockUp = level.getBlockState(posUp);

                    if (state.isSolidRender() && targetBlockUp.isAir()){
                        if (this.getRandom().nextFloat() < 0.02F) {
                            BlockState fireState = BaseFireBlock.getState(level,posUp);
                            level.setBlockAndUpdate(posUp, fireState);
                        }
                    }
                } else if (state.is(Blocks.ICE)) {
                    level.setBlockAndUpdate(blockpos, Blocks.WATER.defaultBlockState());
                }
            }
        }
    }

}
