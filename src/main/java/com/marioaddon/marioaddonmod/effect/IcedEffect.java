package com.marioaddon.marioaddonmod.effect;

import com.marioaddon.marioaddonmod.datagen.ModDamageTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class IcedEffect extends MobEffect {

    public IcedEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        addAttributeModifier(
                Attributes.BLOCK_INTERACTION_RANGE,Identifier.withDefaultNamespace("ice_effect_block_inter_range"),
                -100,AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.ENTITY_INTERACTION_RANGE,Identifier.withDefaultNamespace("ice_effect_entity_inter_range"),
                -100,AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.JUMP_STRENGTH,Identifier.withDefaultNamespace("ice_effect_jump_inter_range"),
                -100,AttributeModifier.Operation.ADD_VALUE
        );

        addAttributeModifier(
                Attributes.MOVEMENT_SPEED,Identifier.withDefaultNamespace("ice_effect_move_inter_range"),
                -100,AttributeModifier.Operation.ADD_VALUE
        );


//        addAttributeModifier(Attributes.ATTACK_DAMAGE, Identifier.withDefaultNamespace("e"),-10, AttributeModifier.Operation.ADD_VALUE);
//        System.out.println("Effect you suck");
//        mob.hurtServer(serverLevel, ModDamageTypes.create(serverLevel,ModDamageTypes.TEST_DAMAGE),1.0f);
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
