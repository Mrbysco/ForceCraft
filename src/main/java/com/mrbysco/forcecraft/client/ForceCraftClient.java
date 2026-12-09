package com.mrbysco.forcecraft.client;

import com.mrbysco.forcecraft.Reference;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Reference.MOD_ID, dist = Dist.CLIENT)
public class ForceCraftClient {

	public ForceCraftClient(IEventBus eventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		ClientHandler.PIPELINE_MODIFIERS.register(eventBus);
		ClientHandler.MENU_SCREENS.register(eventBus);
		ClientHandler.ENTITY_RENDERS.register(eventBus);
		ClientHandler.BLOCKENTITY_RENDERS.register(eventBus);
		ClientHandler.ITEM_TINT_SOURCES.register(eventBus);
	}
}
