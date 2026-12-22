package com.marioaddon.marioaddonmod.event;

import com.marioaddon.marioaddonmod.CustomAbilities.ModAbilities;
import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.datagen.ModDamageTypeTagProvider;
import com.marioaddon.marioaddonmod.entity.ModEntities;
import com.marioaddon.marioaddonmod.entity.custom.CubeMobEntity;
import com.marioaddon.marioaddonmod.entity.custom.GiraffeEntity;
import com.marioaddon.marioaddonmod.entity.custom.PuffBallEntity;
import com.marioaddon.marioaddonmod.entity.custom.WarTurtleEntity;
import com.marioaddon.marioaddonmod.item.ModItems;
import com.marioaddon.marioaddonmod.potion.ModPotion;
import com.marioaddon.marioaddonmod.tags.ModTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.threetag.palladium.power.PowerUtil;
import net.threetag.palladium.power.SuperpowerUtil;
import net.threetag.palladium.power.ability.AbilityUtil;

@EventBusSubscriber(modid = MarioAddonMod.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
        event.getBuilder().addMix(Potions.AWKWARD, ModItems.TEST_ITEM.asItem(), ModPotion.ICE_POTION);
    }

    @SubscribeEvent
    public static void onRegisterAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CUBEMOB.get(), CubeMobEntity.createCubeMobAttributes().build());
        event.put(ModEntities.PUFFBALL.get(), PuffBallEntity.createPuffBallAttributes().build());
        event.put(ModEntities.WAR_TURTLE.get(), WarTurtleEntity.createWarTurtleAttributes().build());
        event.put(ModEntities.GIRAFFE.get(), GiraffeEntity.createGiraffeAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacement(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.GIRAFFE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                PathfinderMob::checkMobSpawnRules,RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }


    @SubscribeEvent
    public static void registerDamageTaken(LivingDamageEvent.Post event) {
        LivingEntity livingEntity = event.getEntity();
        if (!livingEntity.level().isClientSide()){
            if(event.getInflictedDamage() > 3.0F) {
                SuperpowerUtil.removeSuperpower(livingEntity,power ->
                        power.unwrapKey().orElseThrow().identifier().toString().equals("mario:super_mushroom_form"));

                SuperpowerUtil.removeSuperpower(livingEntity,power ->
                        power.unwrapKey().orElseThrow().identifier().toString().equals("mario:red_star_form"));

                SuperpowerUtil.removeSuperpower(livingEntity,power ->
                        power.unwrapKey().orElseThrow().identifier().toString().equals("mario:mini_mushroom_form"));
            } else if (event.getInflictedDamage() > 4.0F) {
                SuperpowerUtil.removeSuperpower(livingEntity,power ->
                        power.unwrapKey().orElseThrow().identifier().toString().equals("mario:ice_flower_form"));
            }
        }
    }

    @SubscribeEvent
    public static void registerDeath(LivingDeathEvent event) {
        LivingEntity livingEntity = event.getEntity();

        if (!livingEntity.level().isClientSide()){
            SuperpowerUtil.removeSuperpower(livingEntity,power ->
                    power.unwrapKey().orElseThrow().identifier().getNamespace().equals("mario_giant_form"));

            SuperpowerUtil.removeSuperpower(livingEntity,power ->
                    power.unwrapKey().orElseThrow().identifier().getNamespace().equals("mario_replacable_form"));

            SuperpowerUtil.removeSuperpower(livingEntity,power ->
                    power.unwrapKey().orElseThrow().identifier().getNamespace().equals("mario_superstar_form"));
        }
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();

        if(AbilityUtil.isTypeEnabled(entity, ModAbilities.INVULNERABILITY.get())){
            if (event.getSource().is(ModTags.Damages.STAR_NOT_IMMUNE)){
                return;
            }
            event.setCanceled(true);
        }

    }
}
