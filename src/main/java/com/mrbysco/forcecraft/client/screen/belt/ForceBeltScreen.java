package com.mrbysco.forcecraft.client.screen.belt;

import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.menu.ForceBeltMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class ForceBeltScreen extends AbstractContainerScreen<ForceBeltMenu> {
	private final Identifier TEXTURE = Reference.modLoc("textures/gui/container/forcebelt.png");

	public ForceBeltScreen(ForceBeltMenu screenContainer, Inventory inv, Component titleIn) {
		super(screenContainer, inv, titleIn, 176, 134);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		graphics.blit(GuiPipeline.TEXTURED, TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor graphics) {
		this.inventoryLabelY = 42;
		super.extractLabels(graphics);
	}
}
