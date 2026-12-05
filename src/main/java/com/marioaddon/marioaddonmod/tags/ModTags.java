package com.marioaddon.marioaddonmod.tags;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class  Items{
        //create tag example just below
        //public static final TagKey<Item> NEEDS_TEST_TOOL = createTag("need_test_tool");
        //public static final TagKey<Item> INCORRECT_FOR_TEST_TOOL = createTag("incorrect_for_test_tool");


        //that shit create the tags
        private static TagKey<Item> createTag(String name){
            return ItemTags.create(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,name));
        }
    }

    public static class  Blocks{
        //create tag example just below
        public static final TagKey<Block> NEEDS_TEST_TOOL = createTag("need_test_tool");
        public static final TagKey<Block> INCORRECT_FOR_TEST_TOOL = createTag("incorrect_for_test_tool");


        //that shit create the tags
        private static TagKey<Block> createTag(String name){
            return BlockTags.create(Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,name));
        }
    }

    public static class Damages {
        public static final TagKey<DamageType> STAR_NOT_IMMUNE = createTag("star_not_immune");

        private static TagKey<DamageType> createTag(String name) {
            return TagKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID,name));
        }
    }

}