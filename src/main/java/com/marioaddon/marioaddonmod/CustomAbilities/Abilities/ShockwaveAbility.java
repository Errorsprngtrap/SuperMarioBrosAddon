package com.marioaddon.marioaddonmod.CustomAbilities.Abilities;

import com.marioaddon.marioaddonmod.Config;
import com.marioaddon.marioaddonmod.CustomAbilities.ModAbilities;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.threetag.palladium.documentation.CodecDocumentationBuilder;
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
        }
        return super.tick(entity, abilityInstance, enabled);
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
