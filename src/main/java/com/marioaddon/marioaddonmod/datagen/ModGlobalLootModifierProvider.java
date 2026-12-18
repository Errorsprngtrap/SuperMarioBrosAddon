package com.marioaddon.marioaddonmod.datagen;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.item.ModItems;
import com.marioaddon.marioaddonmod.loot.AddItemStackModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {

    public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, MarioAddonMod.MOD_ID);
    }

    @Override
    protected void start() {
        add(
                "test_loot_modifier_mob",
                new AddItemStackModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(Identifier.withDefaultNamespace("entities/zombie")).build(),
                        LootItemRandomChanceCondition.randomChance(0.9f).build()},
                        1000,
                        new ItemStackTemplate(ModItems.TEST_AXE.get(),1))
        );

        add(
                "super_mushroom_in_villager_house",
                new AddItemStackModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(Identifier.withDefaultNamespace("chests/village_plains_house")).build(),
                        LootItemRandomChanceCondition.randomChance(0.62f).build()},
                        1000,
                        new ItemStackTemplate(ModItems.SUPER_MUSHROOM.get(),1))
        );

        add(
                "super_mushroom_in_desert_pyramid",
                new AddItemStackModifier(new LootItemCondition[]{
                        new LootTableIdCondition.Builder(Identifier.withDefaultNamespace("chests/desert_pyramid")).build(),
                        LootItemRandomChanceCondition.randomChance(0.62f).build()},
                        1000,
                        new ItemStackTemplate(ModItems.SUPER_MUSHROOM.get(),1))
        );
    }
}
