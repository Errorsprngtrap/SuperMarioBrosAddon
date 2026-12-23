package com.marioaddon.marioaddonmod.menu.custom;

import com.marioaddon.marioaddonmod.block.ModBlocks;
import com.marioaddon.marioaddonmod.block.entity.Custom.GiftBoxSmallEntity;
import com.marioaddon.marioaddonmod.menu.ModMenuTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class GiftBoxSmallMenu extends AbstractContainerMenu {
    public final GiftBoxSmallEntity giftBoxEntity;
    private final Level level;

    public GiftBoxSmallMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId,inventory,inventory.player.level().getBlockEntity(buf.readBlockPos()),new ItemStacksResourceHandler(1));


    }

    public GiftBoxSmallMenu(int containerId, Inventory inventory, BlockEntity blockEntity, ItemStacksResourceHandler itemStacksHandler) {
        super(ModMenuTypes.GIFTBOX_SMALL_MENU.get(), containerId);
        this.giftBoxEntity = (GiftBoxSmallEntity)blockEntity;
        this.level = blockEntity.getLevel();

        addPlayerInventory(inventory);
        addPlayerHotbar(inventory);

        addSlot(new ResourceHandlerSlot(itemStacksHandler,itemStacksHandler::set,0,80,20));
    }

    //playerInventorty
    private void addPlayerInventory(Inventory playerInventory) {
        for (int i1 = 0; i1 < 3; i1++) {
            for (int k1 = 0; k1 < 9; k1++) {
                this.addSlot(new Slot(playerInventory, k1 + i1 * 9 + 9, 8 + k1 * 18, 69 + i1 * 18 + -18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int j1 = 0; j1 < 9; j1++) {
            this.addSlot(new Slot(playerInventory, j1, 8 + j1 * 18, 109));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level,giftBoxEntity.getBlockPos()),player,
                ModBlocks.GIFTBOX_SMALL.get());
    }
}
