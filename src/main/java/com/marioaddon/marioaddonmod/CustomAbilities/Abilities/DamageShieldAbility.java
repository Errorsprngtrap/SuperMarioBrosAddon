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

public class DamageShieldAbility extends Ability {
    public static final MapCodec<DamageShieldAbility> CODEC = RecordCodecBuilder.mapCodec((
            instance) ->
            instance.group(Codec.FLOAT.optionalFieldOf("radius",1.0F).forGetter((a) -> a.radius),
                            Codec.INT.optionalFieldOf("damage",1).forGetter((a) -> a.damage),
                            propertiesCodec(), stateCodec(), energyBarUsagesCodec())
                    .apply(instance, DamageShieldAbility::new));

    public final float radius;
    public final int damage;

    public DamageShieldAbility(float radius,int damage,AbilityProperties properties, AbilityStateManager stateManager, List<EnergyBarUsage> energyBarUsages) {
        super(properties, stateManager, energyBarUsages);
        this.radius = radius;
        this.damage = damage;
    }

    @Override
    public boolean tick(LivingEntity entity, AbilityInstance<?> abilityInstance, boolean enabled) {
        if (enabled) {

            AABB playerBoundingBox = entity.getBoundingBox();
            AABB ZoneDamage = playerBoundingBox.inflate(playerBoundingBox.getXsize() * this.radius, 0, playerBoundingBox.getZsize() * this.radius);

            if (entity.level().isClientSide()) {
                if (Config.DEBUG.getAsBoolean()) {
                    Gizmos.cuboid(ZoneDamage, GizmoStyle.stroke(0xFFFF0000))
                            .persistForMillis(1000);
                }
            } else if (!entity.level().isClientSide() && entity.level() instanceof ServerLevel serverLevel) {
                ServerLevel server = serverLevel;

                List<LivingEntity> entities = entity.level().getEntitiesOfClass(LivingEntity.class, ZoneDamage, (e) -> e != entity && e.isAlive());

                for (LivingEntity touchedEntity : entities) {
                    touchedEntity.hurtServer(server, entity.damageSources().generic(), this.damage);
                }
            }
        }

        return super.tick(entity, abilityInstance, enabled);
    }

    @Override
    public AbilitySerializer<?> getSerializer() {
        return ModAbilities.DAMAGE_SHIELD.get();

    }

    public static class Serializer extends  AbilitySerializer<DamageShieldAbility> {
        public Serializer() {
        }

        @Override
        public MapCodec<DamageShieldAbility> codec() {
            return DamageShieldAbility.CODEC;
        }

        @Override
        public void addDocumentation(CodecDocumentationBuilder<Ability, DamageShieldAbility> builder, HolderLookup.Provider provider) {
            builder.setDescription("WIP")
                    .addOptional("radius", TYPE_FLOAT, "wip radius", 1.0F)
                    .addOptional("damage", TYPE_INT, "wip damages", 1)
                    .addExampleObject(new DamageShieldAbility(
                            0.0F,0,
                            AbilityProperties.BASIC, AbilityStateManager.EMPTY, List.of())
                    );
        }
    }

}
