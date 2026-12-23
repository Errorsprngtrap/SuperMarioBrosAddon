package com.marioaddon.marioaddonmod.block.entity;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.block.ModBlocks;
import com.marioaddon.marioaddonmod.block.entity.Custom.GiftBoxSmallEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY = DeferredRegister.create(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, MarioAddonMod.MOD_ID
    );

    public static final Supplier<BlockEntityType<GiftBoxSmallEntity>> GIFTBOX_SMALL = BLOCK_ENTITY.register(
            "gift_box",
            () -> new BlockEntityType<>(
                    GiftBoxSmallEntity::new, ModBlocks.GIFTBOX_SMALL.get()
            )
    );

    public static  void register(IEventBus bus) {
        BLOCK_ENTITY.register(bus);
    }

}
