package com.marioaddon.marioaddonmod.datagen;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import com.marioaddon.marioaddonmod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.threetag.palladium.datagen.internal.PalladiumLootTableProvider;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModChestLootTableProvider extends LootTableProvider {
    public ModChestLootTableProvider(PackOutput output,CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Collections.emptySet(), List.of(
                new LootTableProvider.SubProviderEntry(ChestLoot::new, LootContextParamSets.CHEST)
        ), registries);
    }

    public record ChestLoot(HolderLookup.Provider registry) implements LootTableSubProvider {
        @Override
        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
            biConsumer.accept(
                    ResourceKey.create(
                            Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "example_loot_table")
                    ),LootTable.lootTable()
                            .withPool(LootPool.lootPool()
                                    .setRolls(ConstantValue.exactly(3))
                                    .add(LootItem.lootTableItem(ModItems.TEST_AXE))
                                    .add(LootItem.lootTableItem(ModItems.TEST_BOOTS))
                            )
            );
        }
    }
}
