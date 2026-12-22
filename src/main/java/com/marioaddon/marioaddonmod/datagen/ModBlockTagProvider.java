package com.marioaddon.marioaddonmod.datagen;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.block.ModBlocks;
import com.marioaddon.marioaddonmod.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MarioAddonMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        //here you put tags ect with tag add ect
        tag(ModTags.Blocks.NEEDS_TEST_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL)
                .add(Blocks.OBSIDIAN);

        tag(ModTags.Blocks.INCORRECT_FOR_TEST_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_TEST_TOOL);

        tag(BlockTags.DOORS)
                .add(ModBlocks.TOAD_HOUSE_DOOR.get());
    }
}
