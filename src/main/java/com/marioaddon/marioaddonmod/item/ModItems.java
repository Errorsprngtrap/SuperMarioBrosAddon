package com.marioaddon.marioaddonmod.item;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.armormaterial.ModArmorMaterials;
import com.marioaddon.marioaddonmod.entity.ModEntities;
import com.marioaddon.marioaddonmod.item.Custom.Question_Mark;
import com.marioaddon.marioaddonmod.item.Custom.RockItem;
import com.marioaddon.marioaddonmod.item.Custom.TestItemComponent;
import com.marioaddon.marioaddonmod.item.Custom.WarTurtleArmor;
import com.marioaddon.marioaddonmod.toolmaterial.ModToolMaterial;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.threetag.palladium.Palladium;
import net.threetag.palladium.entity.PlayerSlot;
import net.threetag.palladium.item.PalladiumItemComponents;
import net.threetag.palladium.power.Power;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

import java.util.Locale;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MarioAddonMod.MOD_ID);

    public static final ResourceKey<Power> MEGA_MUSHROOM_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "mega_mushroom"));
    public static final ResourceKey<Power> SUPER_MUSHROOM_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "super_mushroom"));
    public static final ResourceKey<Power> SUPER_STAR_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "super_star"));
    public static final ResourceKey<Power> RED_STAR_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "red_star"));
    public static final ResourceKey<Power> MINI_MUSHROOM_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "mini_mushroom"));
    public static final ResourceKey<Power> GHOST_SHROOM_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "ghost_shroom"));
    public static final ResourceKey<Power> FIRE_FLOWER_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "fire_flower"));
    public static final ResourceKey<Power> ICE_FLOWER_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "ice_flower"));
    public static final ResourceKey<Power> GOLD_FLOWER_KEY = ResourceKey.create(PalladiumRegistryKeys.POWER, Identifier.fromNamespaceAndPath("mario", "gold_flower"));


    public static final DeferredItem<Item> TEST_ITEM = ITEMS.registerSimpleItem(
            "test_item",
            properties ->  properties
    );

    public static final DeferredItem<Item> QUESTION_BLOCK = ITEMS.registerItem(
            "question_mark",
            properties ->  new Question_Mark(properties)
    );

    public static final DeferredItem<Item> MEGA_MUSHROOM = ITEMS.registerItem(
            "mega_mushroom",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,MEGA_MUSHROOM_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> SUPER_MUSHROOM = ITEMS.registerItem(
            "super_mushroom",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,SUPER_MUSHROOM_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> SUPER_STAR = ITEMS.registerItem(
            "super_star",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,SUPER_STAR_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> RED_STAR = ITEMS.registerItem(
            "red_star",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,RED_STAR_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> MINI_MUSHROOM = ITEMS.registerItem(
            "mini_mushroom",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,MINI_MUSHROOM_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> GHOST_SHROOM = ITEMS.registerItem(
            "ghost_shroom",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,GHOST_SHROOM_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> FIRE_FLOWER = ITEMS.registerItem(
            "fire_flower",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,FIRE_FLOWER_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> ICE_FLOWER = ITEMS.registerItem(
            "ice_flower",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,ICE_FLOWER_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> GOLD_FLOWER = ITEMS.registerItem(
            "gold_flower",
            Item::new, properties -> {
                PalladiumItemComponents.powers()
                        .add(EquipmentSlot.MAINHAND,GOLD_FLOWER_KEY)
                        .applyTo(properties);

                return properties.stacksTo(1);
            });

    public static final DeferredItem<Item> TEST_ITEM_TWO = ITEMS.registerItem(
            "test_item2",
            properties ->  new TestItemComponent(properties)
    );

    public static final DeferredItem<Item> TEST_SWORD = ITEMS.registerSimpleItem(
            "test_sword",
            properties ->  properties.sword(ModToolMaterial.TestMaterial,2,2)
    );
    public static final DeferredItem<Item> TEST_PICKAXE = ITEMS.registerItem(
            "test_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolMaterial.TestMaterial,1,2))
    );
    public static final DeferredItem<Item> TEST_SHOVEL = ITEMS.registerItem(
            "test_shovel",
            properties -> new ShovelItem(ModToolMaterial.TestMaterial,1,-2,properties)
    );
    public static final DeferredItem<Item> TEST_AXE = ITEMS.registerItem(
            "test_axe",
            properties -> new AxeItem(ModToolMaterial.TestMaterial,1,-2,properties)
    );

    public static final DeferredItem<Item> TEST_HOE = ITEMS.registerItem(
            "test_hoe",
            properties -> new HoeItem(ModToolMaterial.TestMaterial,1,-2,properties)
    );

    public static final DeferredItem<Item> TEST_SPEAR = ITEMS.registerItem(
            "test_spear",
            properties -> new Item(properties.spear(ModToolMaterial.TestMaterial,1,2
            ,1,1,1,1,1,1,1)
            )
    );

    public static final DeferredItem<Item> TEST_BOOTS = ITEMS.registerItem(
            "test_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TEST_ARMOR_MATERIAL, ArmorType.BOOTS))
    );

    public static final DeferredItem<Item> TEST_HELMET = ITEMS.registerItem(
            "test_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TEST_ARMOR_MATERIAL, ArmorType.HELMET))
    );

    public static final DeferredItem<Item> TEST_LEGGINGS = ITEMS.registerItem(
            "test_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TEST_ARMOR_MATERIAL, ArmorType.LEGGINGS))
    );

    public static final DeferredItem<Item> TEST_CHESTPLATE = ITEMS.registerItem(
            "test_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.TEST_ARMOR_MATERIAL, ArmorType.CHESTPLATE))
    );

    public static final DeferredItem<Item> TEST_HORSE_ARMOR = ITEMS.registerItem(
            "test_horse_armor",
            properties -> new Item(properties.horseArmor(ModArmorMaterials.TEST_ARMOR_MATERIAL))
    );

    public static final DeferredItem<Item> CUBEMOB_SPAWN_EGG = ITEMS.registerItem(
            "cuibemob_spawn_egg".toLowerCase(Locale.ROOT),
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.CUBEMOB.get()))
    );

    public static final DeferredItem<Item> PUFFBALL_SPAWN_EGG = ITEMS.registerItem(
            "puffball_spawn_egg".toLowerCase(Locale.ROOT),
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.PUFFBALL.get()))
    );

    public static final DeferredItem<Item> WARTURTLE_SPAWN_EGG = ITEMS.registerItem(
            "war_turtle_spawn_egg".toLowerCase(Locale.ROOT),
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.WAR_TURTLE.get()))
    );

    public static final DeferredItem<Item> WARTURTLE_ARMOR = ITEMS.registerItem(
            "warturtle_armor",
            properties -> new WarTurtleArmor(properties.durability(200))
    );

    public static final DeferredItem<Item> GIRAFFE_SPAWN_EGG = ITEMS.registerItem(
            "girffe_spawn_egg".toLowerCase(Locale.ROOT),
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.GIRAFFE.get()))
    );

    public static final DeferredItem<Item> ROCK = ITEMS.registerItem(
            "rock",
            properties -> new RockItem(properties.stacksTo(64))
    );

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
