package com.marioaddon.marioaddonmod.creativetab;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.block.ModBlocks;
import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarioAddonMod.MOD_ID);

//remove laters
    public static final Supplier<CreativeModeTab> TEST_TAB = CREATIVE_MODE_TABS.register("test_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TEST_ITEM.get()))
                    .title(Component.translatable("creativetabs.templatemod.test_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.MEGA_MUSHROOM);
                        output.accept(ModItems.TEST_ITEM);
                        output.accept(ModItems.TEST_ITEM_TWO);

                        output.accept(ModBlocks.TOAD_HOUSE_FLOOR);
                        output.accept(ModBlocks.TOAD_HOUSE_DOOR);
                        output.accept(ModBlocks.GIFTBOX_SMALL);


                        output.accept(ModItems.TEST_SWORD);
                        output.accept(ModItems.TEST_PICKAXE);
                        output.accept(ModItems.TEST_AXE);
                        output.accept(ModItems.TEST_SHOVEL);
                        output.accept(ModItems.TEST_HOE);
                        output.accept(ModItems.TEST_SPEAR);

                        output.accept(ModItems.TEST_HELMET);
                        output.accept(ModItems.TEST_CHESTPLATE);
                        output.accept(ModItems.TEST_BOOTS);
                        output.accept(ModItems.TEST_LEGGINGS);
                        output.accept(ModItems.TEST_HORSE_ARMOR);

                        output.accept(ModItems.CUBEMOB_SPAWN_EGG);
                        output.accept(ModItems.PUFFBALL_SPAWN_EGG);
                        output.accept(ModItems.WARTURTLE_SPAWN_EGG);
                        output.accept(ModItems.GIRAFFE_SPAWN_EGG);

                        output.accept(ModItems.WARTURTLE_ARMOR);

                        output.accept(ModItems.ROCK);
                    })
                    .build()
    );

    public static final Supplier<CreativeModeTab> POWER_UP_TAB = CREATIVE_MODE_TABS.register("power_up_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MEGA_MUSHROOM.get()))
                    .title(Component.translatable("creativetabs.templatemod.test_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.QUESTION_BLOCK);

                        output.accept(ModItems.SUPER_MUSHROOM);
                        output.accept(ModItems.MEGA_MUSHROOM);
                        output.accept(ModItems.SUPER_STAR);
                        output.accept(ModItems.RED_STAR);
                        output.accept(ModItems.MINI_MUSHROOM);
                        output.accept(ModItems.GHOST_SHROOM);
                        output.accept(ModItems.FIRE_FLOWER);
                        output.accept(ModItems.ICE_FLOWER);
                        output.accept(ModItems.GOLD_FLOWER);
                    })
                    .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
