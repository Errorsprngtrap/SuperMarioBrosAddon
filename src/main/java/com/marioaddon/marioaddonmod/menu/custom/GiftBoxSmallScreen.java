package com.marioaddon.marioaddonmod.menu.custom;

import com.marioaddon.marioaddonmod.MarioAddonMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class GiftBoxSmallScreen extends AbstractContainerScreen<GiftBoxSmallMenu> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MarioAddonMod.MOD_ID, "textures/gui/giftbox/giftbox_small_ui.png");

    public GiftBoxSmallScreen(GiftBoxSmallMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title,176,133);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED,TEXTURE,x,y,0,0,imageWidth,imageHeight
        ,176,133);
    }
}
