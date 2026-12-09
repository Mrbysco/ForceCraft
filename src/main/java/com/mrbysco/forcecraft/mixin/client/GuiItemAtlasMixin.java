package com.mrbysco.forcecraft.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mrbysco.forcecraft.client.ClientHandler;
import com.mrbysco.forcecraft.client.ForceRenderStateHolder;
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = GuiItemAtlas.class)
public class GuiItemAtlasMixin {

	@WrapMethod(method = "drawToSlot")
	private void forcecraft$wrapDrawToSlot(int slotX, int slotY, boolean clear, ItemStackRenderState item, Operation<Void> original) {
		boolean isSilhouette = ((ForceRenderStateHolder) item).forcecraft$isSilhouette();
		if (!isSilhouette) {
			original.call(slotX, slotY, clear, item);
			return;
		}

		RenderSystem.pushPipelineModifier(ClientHandler.SILHOUTTE.key());
		try {
			original.call(slotX, slotY, clear, item);
		} finally {
			RenderSystem.popPipelineModifier();
		}
	}
}
