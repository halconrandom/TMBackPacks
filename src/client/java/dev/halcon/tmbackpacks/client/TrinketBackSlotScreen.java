package dev.halcon.tmbackpacks.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import dev.halcon.tmbackpacks.TmBackpacksMod;
import dev.halcon.tmbackpacks.menu.TrinketBackSlotMenu;

public class TrinketBackSlotScreen extends AbstractContainerScreen<TrinketBackSlotMenu> {
	private static final Identifier CONTAINER_TEXTURE = TmBackpacksMod.id("textures/gui/container/trinkets_back.png");

	private static final int SCREEN_WIDTH = 176;
	private static final int SCREEN_HEIGHT = 134;

	public TrinketBackSlotScreen(TrinketBackSlotMenu menu, Inventory inventory, Component title) {
		super(menu, inventory, title, SCREEN_WIDTH, SCREEN_HEIGHT);
		this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
		this.inventoryLabelY = this.imageHeight - 94;
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.extractBackground(graphics, mouseX, mouseY, delta);
		graphics.blit(RenderPipelines.GUI_TEXTURED, CONTAINER_TEXTURE, this.leftPos, this.topPos, 0.0F, 0.0F, SCREEN_WIDTH, SCREEN_HEIGHT, BACKGROUND_TEXTURE_WIDTH, BACKGROUND_TEXTURE_HEIGHT);
	}
}
