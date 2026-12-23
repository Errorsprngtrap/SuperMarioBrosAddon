package com.marioaddon.marioaddonmod.datagen;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.armormaterial.ModArmorMaterials;
import com.marioaddon.marioaddonmod.block.ModBlocks;
import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.PackOutput;

public class ModModelProviders extends ModelProvider {

    public ModModelProviders(PackOutput output) {
        super(output, MarioAddonMod.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        //items
        itemModels.generateFlatItem(ModItems.TEST_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.QUESTION_BLOCK.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.MEGA_MUSHROOM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SUPER_MUSHROOM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SUPER_STAR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RED_STAR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MINI_MUSHROOM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GHOST_SHROOM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FIRE_FLOWER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ICE_FLOWER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GOLD_FLOWER.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.TEST_ITEM_TWO.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.TEST_SWORD.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.TEST_PICKAXE.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.TEST_SHOVEL.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.TEST_HOE.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.TEST_AXE.get(),ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateSpear(ModItems.TEST_SPEAR.get());

//        itemModels.generateFlatItem(ModItems.TEST_HELMET.get(), ModelTemplates.FLAT_ITEM);
//        itemModels.generateFlatItem(ModItems.TEST_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
//        itemModels.generateFlatItem(ModItems.TEST_BOOTS.get(), ModelTemplates.FLAT_ITEM);
//        itemModels.generateFlatItem(ModItems.TEST_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateTrimmableItem(ModItems.TEST_HELMET.get(), ModArmorMaterials.TEST_KEY,ItemModelGenerators.TRIM_PREFIX_HELMET,false);
        itemModels.generateTrimmableItem(ModItems.TEST_CHESTPLATE.get(), ModArmorMaterials.TEST_KEY,ItemModelGenerators.TRIM_PREFIX_CHESTPLATE,false);
        itemModels.generateTrimmableItem(ModItems.TEST_LEGGINGS.get(), ModArmorMaterials.TEST_KEY,ItemModelGenerators.TRIM_PREFIX_LEGGINGS,false);
        itemModels.generateTrimmableItem(ModItems.TEST_BOOTS.get(), ModArmorMaterials.TEST_KEY,ItemModelGenerators.TRIM_PREFIX_BOOTS,false);

        itemModels.generateFlatItem(ModItems.TEST_HORSE_ARMOR.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.CUBEMOB_SPAWN_EGG.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.PUFFBALL_SPAWN_EGG.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WARTURTLE_SPAWN_EGG.get(),ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.GIRAFFE_SPAWN_EGG.get(),ModelTemplates.FLAT_ITEM);


        itemModels.generateFlatItem(ModItems.WARTURTLE_ARMOR.get(),ModelTemplates.FLAT_ITEM);

        itemModels.declareCustomModelItem(ModItems.ROCK.get());
        //blocks
        blockModels.createTrivialCube(ModBlocks.TOAD_HOUSE_FLOOR.get());
        blockModels.createDoor(ModBlocks.TOAD_HOUSE_DOOR.get());
        blockModels.createHorizontallyRotatedBlock(ModBlocks.GIFTBOX_SMALL.get(), TexturedModel.COLUMN);
    }
}
