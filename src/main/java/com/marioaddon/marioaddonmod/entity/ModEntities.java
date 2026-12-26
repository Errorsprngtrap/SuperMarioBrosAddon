package com.marioaddon.marioaddonmod.entity;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.entity.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(MarioAddonMod.MOD_ID);

    public static final ResourceKey<EntityType<?>> BALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "ball_key"));

    public static final ResourceKey<EntityType<?>> MARIO_FIREBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "mario_fireball_key"));

    public static final ResourceKey<EntityType<?>> MARIO_ICEBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "mario_iceball_key"));

    public static final Supplier<EntityType<MarioBallEntity>> BALL = ENTITY_TYPES.register("ball",
            ()-> EntityType.Builder.<MarioBallEntity>of(MarioBallEntity::new, MobCategory.MISC).noLootTable().sized(0.5F,0.5F).build(BALL_KEY));

    public static final Supplier<EntityType<MarioFireBallEntity>> MARIO_FIREBALL = ENTITY_TYPES.register("mario_fireball",
            ()-> EntityType.Builder.<MarioFireBallEntity>of(MarioFireBallEntity::new, MobCategory.MISC).noLootTable().sized(0.5F,0.5F).build(MARIO_FIREBALL_KEY));

    public static final Supplier<EntityType<MarioIceBallEntity>> MARIO_ICEBALL = ENTITY_TYPES.register("mario_iceball",
            ()-> EntityType.Builder.<MarioIceBallEntity>of(MarioIceBallEntity::new, MobCategory.MISC).noLootTable().sized(0.5F,0.5F).build(MARIO_FIREBALL_KEY));

    public static void register(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }

}
