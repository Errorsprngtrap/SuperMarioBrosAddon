package com.marioaddon.marioaddonmod.CustomAbilities.Abilities;

import com.marioaddon.marioaddonmod.Config;
import com.marioaddon.marioaddonmod.CustomAbilities.ModAbilities;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
import net.threetag.palladium.gamerule.PalladiumGameRules;
import net.threetag.palladium.logic.context.DataContext;
import net.threetag.palladium.logic.value.holder.FloatValueHolder;
import net.threetag.palladium.power.ability.*;
import net.threetag.palladium.power.energybar.EnergyBarUsage;
import net.threetag.palladium.util.PalladiumCodecs;

import java.util.List;

public class ShockwaveAbility extends Ability {
    public static final MapCodec<ShockwaveAbility> CODEC = RecordCodecBuilder.mapCodec((
            instance) ->
            instance.group(PalladiumCodecs.POSITIVE_FLOAT_DYNAMIC.optionalFieldOf("range", new FloatValueHolder(32.0F)).forGetter((a) -> a.range),
                            Codec.FLOAT.optionalFieldOf("damage",1.0F).forGetter((a) -> a.damage),
                            Codec.FLOAT.optionalFieldOf("power",1.0F).forGetter((a) -> a.power),
                            propertiesCodec(), stateCodec(), energyBarUsagesCodec())
                    .apply(instance, ShockwaveAbility::new));

    public final FloatValueHolder range;
    public final float damage;
    public final float power;


    public ShockwaveAbility(FloatValueHolder range,float damage,float power, AbilityProperties properties, AbilityStateManager stateManager, List<EnergyBarUsage> energyBarUsages) {
        super(properties, stateManager, energyBarUsages);
        this.range = range;
        this.damage = damage;
        this.power = power;
    }

    @Override
    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        if (enabled) {
            DataContext context = DataContext.forAbility(entity, abilityInstance);
            AABB playerBoundingBox = entity.getBoundingBox();
            double height = playerBoundingBox.getYsize();

            AABB attackingBoundingBox = new AABB(
                    playerBoundingBox.minX, playerBoundingBox.minY, playerBoundingBox.minZ,
                    playerBoundingBox.maxX, playerBoundingBox.minY + (height * 0.3), playerBoundingBox.maxZ
            );

            AABB ZoneDamage = attackingBoundingBox.inflate(attackingBoundingBox.getXsize() * this.range.get(context), 0, attackingBoundingBox.getZsize() * this.range.get(context));

            if (entity.level().isClientSide()) {
                if (Config.DEBUG.getAsBoolean()) {
                    Gizmos.cuboid(ZoneDamage, GizmoStyle.stroke(0xFFFF0000))
                            .persistForMillis(1000);
                }
            } else if (!entity.level().isClientSide() && entity.level() instanceof ServerLevel serverLevel) {
                ServerLevel server = serverLevel;

                List<LivingEntity> entities = entity.level().getEntitiesOfClass(LivingEntity.class, ZoneDamage, (e) -> e != entity && e.isAlive());

                for (LivingEntity touchedEntity : entities) {
                    Vec3 push = PushAbility.Mode.VERTICAL.getVector(entity, touchedEntity, this.power);
                    touchedEntity.hurtServer(server, entity.damageSources().generic(), this.damage);
                    touchedEntity.setDeltaMovement(touchedEntity.getDeltaMovement().add(push));
                }
            }

            sendingBlockFlying(ZoneDamage,entity);
        }
        return super.tick(entity, abilityInstance, enabled);
    }

    private void sendingBlockFlying(AABB previousBox,LivingEntity entity) {
        Level var4 = entity.level();
        if (var4 instanceof ServerLevel) {
            ServerLevel level = (ServerLevel)var4;
            RandomSource random = entity.getRandom();
            int fallingBlocks = 0;
            int minX = Mth.floor(previousBox.minX);
            int minY = Mth.floor(previousBox.minY);
            int minZ = Mth.floor(previousBox.minZ);
            int maxX = Mth.floor(previousBox.maxX);
            int maxY = Mth.floor(previousBox.maxY);
            int maxZ = Mth.floor(previousBox.maxZ);
            int prevMinX = Mth.floor(previousBox.minX);
            int prevMinY = Mth.floor(previousBox.minY);
            int prevMinZ = Mth.floor(previousBox.minZ);
            int prevMaxX = Mth.ceil(previousBox.maxX) - 1;
            int prevMaxY = Mth.ceil(previousBox.maxY) - 1;
            int prevMaxZ = Mth.ceil(previousBox.maxZ) - 1;
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

            for(int x = minX; x <= maxX; ++x) {
                for (int y = minY; y <= maxY; ++y) {
                    boolean insidePrevious = x >= prevMinX && x <= prevMaxX && y >= prevMinY && y <= prevMaxY;

                    for (int z = minZ; z <= maxZ; ++z) {
                        if (insidePrevious && z >= prevMinZ && z <= prevMaxZ) {
                            z = prevMaxZ;
                        } else {
                            pos.set(x, y, z);
                            BlockState state = level.getBlockState(pos);
                            if (!state.isAir() && !state.liquid() && !(state.getDestroySpeed(level, pos) < 0.0F) && !state.getCollisionShape(level, pos).isEmpty()) {
                                BlockPos blockPos = pos.immutable();
                                if (!state.hasBlockEntity() && fallingBlocks < 64) {
                                    level.levelEvent(2001, blockPos, Block.getId(state));
                                    FallingBlockEntity fallingBlock = FallingBlockEntity.fall(level, blockPos, state);
                                    Vec3 away = Vec3.atCenterOf(blockPos).subtract(entity.getX(), (double)0.0F, entity.getZ());
                                    Vec3 direction = new Vec3(away.x, (double)0.0F, away.z);
                                    direction = direction.lengthSqr() < 1.0E-4 ? (new Vec3((double)(random.nextFloat() - 0.5F), (double)0.0F, (double)(random.nextFloat() - 0.5F))).normalize() : direction.normalize();
                                    double speed = 0.3 + (double)random.nextFloat() * 0.3;
                                    fallingBlock.setDeltaMovement(direction.x * speed, (double)0.25F + (double)random.nextFloat() * (double)0.25F, direction.z * speed);
                                    ++fallingBlocks;
                                } else {
                                    level.destroyBlock(blockPos, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return ModAbilities.SHOCKWAVE.get();
    }

    public static class Serializer extends AbilitySerializer<ShockwaveAbility> {
        public Serializer() {
        }

        public MapCodec<ShockwaveAbility> codec() {
            return ShockwaveAbility.CODEC;
        }

        public void addDocumentation(CodecDocumentationBuilder<Ability, ShockwaveAbility> builder, HolderLookup.Provider provider) {
            builder.setDescription("WIP")
                    .addOptional("range", TYPE_FLOAT_VALUE, "wip range", 32.0F)
                    .addOptional("damage", TYPE_FLOAT, "wip damages", 32.0F)
                    .addOptional("power", TYPE_FLOAT, "wip damages", 32.0F)
                    .addExampleObject(new ShockwaveAbility(new FloatValueHolder(5.0F),
                            0.0F,0.0F,
                            AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of())
                    );
        }
    }
}
