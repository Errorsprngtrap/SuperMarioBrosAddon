package com.marioaddon.marioaddonmod.block.entity.Custom;

import com.marioaddon.marioaddonmod.block.entity.ModBlockEntities;
import com.marioaddon.marioaddonmod.menu.custom.GiftBoxSmallMenu;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import org.jspecify.annotations.Nullable;

public class GiftBoxSmallEntity extends BlockEntity implements MenuProvider {
    protected @Nullable ResourceKey<LootTable> lootTable;
    private long lootTableSeed;
    private static final String LOOT_TABLE_TAG = "LootTable";
    private static final String LOOT_TABLE_SEED_TAG = "LootTableSeed";

    public GiftBoxSmallEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.GIFTBOX_SMALL.get(), worldPosition, blockState);
    }

    public ItemStacksResourceHandler getInventory() {
        return inventory;
    }

    private final ItemStacksResourceHandler inventory = new ItemStacksResourceHandler(1){
        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            super.onContentsChanged(index, previousContents);
            GiftBoxSmallEntity.this.setChanged();
        }
    };

    //lootable bs
    public void setLootTable(@Nullable ResourceKey<LootTable> lootTable) {
        this.lootTable = lootTable;
    }

    public void unpackLootTable(@Nullable Player player) {
        ItemStack itemGot = null;

        if (this.lootTable != null) {
            LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(this.lootTable);
            Level level = this.getLevel();

            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.GENERATE_LOOT.trigger(serverPlayer, this.lootTable);
            }

            if (level instanceof ServerLevel serverLevel) {
                LootParams params = new LootParams.Builder(serverLevel)
                        .withParameter(LootContextParams.ORIGIN,Vec3.atCenterOf(this.worldPosition))
                        .create(LootContextParamSets.CHEST);
                ;
                ObjectArrayList<ItemStack> loot = lootTable.getRandomItems(params);
                itemGot = loot.get(0);
            }

            if (itemGot != null){
                this.inventory.set(0, ItemResource.of(itemGot),itemGot.getCount());
                this.setLootTable(null);
                this.setChanged();
            }

        }

//        Level level = this.getLevel();
//        BlockPos worldPosition = this.getBlockPos();
//        ResourceKey<LootTable> lootTableKey = lootTable;

//        if (lootTableKey != null && level != null && level.getServer() != null) {
//            LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(lootTableKey);
//            if (player instanceof ServerPlayer) {
//                CriteriaTriggers.GENERATE_LOOT.trigger((ServerPlayer)player, lootTableKey);
//            }
//        }
//
//        this.setLootTable(null);
//
//        LootParams.Builder params = new LootParams.Builder((ServerLevel)level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(worldPosition));
//        if (player != null) {
//            params.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
//        }
//        ObjectArrayList<ItemStack> loot = lootTable.getRandomItems(params, this.lootTableSeed);



//        Level level = this.getLevel();
//        BlockPos worldPosition = this.getBlockPos();
//        ResourceKey<LootTable> lootTableKey = this.getLootTable();
//        if (lootTableKey != null && level != null && level.getServer() != null) {
//            LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(lootTableKey);
//            if (player instanceof ServerPlayer) {
//                CriteriaTriggers.GENERATE_LOOT.trigger((ServerPlayer)player, lootTableKey);
//            }
//
//            this.setLootTable(null);
//            LootParams.Builder params = new LootParams.Builder((ServerLevel)level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(worldPosition));
//            if (player != null) {
//                params.withLuck(player.getLuck()).withParameter(LootContextParams.THIS_ENTITY, player);
//            }
//
//            lootTable.fill(this, params.create(LootContextParamSets.CHEST), this.getLootTableSeed());
//        }
    }


    //BlockEntityMenu
    @Override
    public Component getDisplayName() {
        return Component.translatable("block.marioaddonmod.giftbox");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new GiftBoxSmallMenu(containerId,inventory,this,this.inventory);
    }

    //extra
    public void drops() {
        SimpleContainer inv = new SimpleContainer(inventory.size());
        for(int i = 0; i < inventory.size(); i++) {
            ItemAccess itemAccess = ItemAccess.forHandlerIndex(inventory, i);
            inv.setItem(i, new ItemStack(itemAccess.getResource().getItem(), itemAccess.getAmount()));
        }
        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    //save
    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putChild("inventory",inventory);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        input.child("inventory").ifPresent(inventory::deserialize);
    }

    //Synch
    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }



}
