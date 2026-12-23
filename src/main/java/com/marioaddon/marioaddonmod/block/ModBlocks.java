package com.marioaddon.marioaddonmod.block;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.block.custom.GiftBoxSmall;
import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MarioAddonMod.MOD_ID);

    public static final DeferredBlock<Block> TOAD_HOUSE_FLOOR = registerBlock(
            "toad_house_floor",
            properties -> new Block(properties)
    );

    public static final DeferredBlock<Block> TOAD_HOUSE_DOOR = registerBlock(
            "toad_house_door",
            properties -> new DoorBlock(BlockSetType.OAK,
            properties.strength(3.0F).noOcclusion()
                    .ignitedByLava().pushReaction(PushReaction.DESTROY)
            )
    );

    public static final DeferredBlock<Block> GIFTBOX_SMALL = registerBlock(
            "giftbox_small",
            properties -> new GiftBoxSmall(properties)
    );

    //Register Block Item
    private static  <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties,T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name,function);
        registerBlockItem(name,toReturn);
        return toReturn;
    }

    //Create an item for the block
    private static <T extends Block> void registerBlockItem(String name,DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name,properties -> new BlockItem(block.get(),properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
