package com.mrbysco.forcecraft.datagen.client.compat;

import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.registry.ForceRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemStackTemplate;
import xyz.brassgoggledcoders.patchouliprovider.BookBuilder;
import xyz.brassgoggledcoders.patchouliprovider.CategoryBuilder;
import xyz.brassgoggledcoders.patchouliprovider.PatchouliBookProvider;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class PatchouliProvider extends PatchouliBookProvider {
	public PatchouliProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(packOutput, Reference.MOD_ID, "en_us", lookupProvider);
	}

	@Override
	protected void addBooks(Consumer<BookBuilder> consumer, HolderLookup.Provider provider) {
		BookBuilder bookBuilder = createBookBuilder("book_of_mudora", "item.forcecraft.book.name", "info.forcecraft.book.landing", provider)
				.setSubtitle("info.forcecraft.book.subtitle")
				.setCustomBookItem(new ItemStackTemplate(ForceRegistry.BOOK_OF_MUDORA.asItem()))
				.setAdvancementsTab("forcecraft:root")
				.setCreativeTab("forcecraft:tab")
				.setBookTexture("forcecraft:textures/gui/book.png")
				.setShowProgress(false)
				.setI18n(true)
				.setFillerTexture("forcecraft:textures/gui/page_filler.png")
				.addMacro("$(item)", "$(#b89232)")
				.setDontGenerateBook(true)
				.setUseResourcePack(true);

		CategoryBuilder gettingStarted = bookBuilder.addCategory("getting_started", "info.forcecraft.book.getting_started.name", "info.forcecraft.book.getting_started.desc", "forcecraft:force_gem");

		gettingStarted = gettingStarted.addEntry("getting_started/force_gem", "info.forcecraft.book.force_gem.entry.name", "forcecraft:force_gem")
				.addSimpleTextPage("info.forcecraft.book.force_gem.text")
				.setSortnum(0)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/force_ingot", "info.forcecraft.book.force_ingot.entry.name", "forcecraft:force_ingot")
				.addSimpleTextPage("info.forcecraft.book.force_ingot.text")
				.addCraftingPage(Reference.modLoc("force_ingot_from_iron"))
				.setRecipe2(Reference.modLoc("force_ingot_from_gold")).build()
				.setSortnum(1)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/force_rod", "info.forcecraft.book.force_rod.entry.name", "forcecraft:force_rod")
				.addSimpleTextPage("info.forcecraft.book.force_rod.text")
				.addSimpleTextPage("info.forcecraft.book.force_rod.text2")
				.addSimpleTextPage("info.forcecraft.book.force_rod.text3", "info.forcecraft.book.force_rod.text3.title")
				.setSortnum(2)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/force_tree", "info.forcecraft.book.force_tree.entry.name", "forcecraft:force_log")
				.addSimpleTextPage("info.forcecraft.book.force_tree.text")
				.setSortnum(3)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/infuser", "info.forcecraft.book.infuser.entry.name", "forcecraft:force_infuser")
				.addSimpleTextPage("info.forcecraft.book.infuser.text")
				.addCraftingPage(Reference.modLoc("transmutation/infuser_from_enchanting_table"))
				.setText("info.forcecraft.book.infuser.recipe_text").build()
				.addSimpleTextPage("info.forcecraft.book.infuser.text2", "info.forcecraft.book.infuser.title2")
				.setSortnum(4)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/upgrade_tome", "info.forcecraft.book.upgrade_tome.entry.name", "forcecraft:upgrade_tome")
				.addSimpleTextPage("info.forcecraft.book.upgrade_tome.text")
				.addCraftingPage(Reference.modLoc("transmutation/upgrade_tome"))
				.setText("info.forcecraft.book.upgrade_tome.recipe_text").build()
				.setSortnum(5)
				.build();


		gettingStarted = gettingStarted.addEntry("getting_started/force_engine", "info.forcecraft.book.force_engine.entry.name", "forcecraft:force_engine")
				.addSimpleTextPage("info.forcecraft.book.force_engine.text")

				.addCraftingPage(Reference.modLoc("force_engine"))
				.setRecipe2(Reference.modLoc("force_gear")).build()

				.addSimpleTextPage("info.forcecraft.book.force_engine.text2")
				.setSortnum(6)
				.build();

		gettingStarted = gettingStarted.addEntry("getting_started/force_furnace", "info.forcecraft.book.force_furnace.entry.name", "forcecraft:force_furnace")
				.addSimpleTextPage("info.forcecraft.book.force_furnace.text")
				.addCraftingPage(Reference.modLoc("force_furnace"))
				.setText("info.forcecraft.book.force_furnace.recipe_text").build()
				.addSimpleTextPage("info.forcecraft.book.force_engine.text2")
				.setSortnum(7)
				.build();

		//Back to book builder
		bookBuilder = gettingStarted.build();

//		bookBuilder = bookBuilder.addEntry("infuser/requirements", "info.forcecraft.book.requirements.entry.name", "forcecraft:infuser")
//				.addTextPage("info.forcecraft.book.requirements_info.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.FORCE_GEM.get()))
//				.setText("info.forcecraft.book.requirements_gem.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.UPGRADE_TOME.get()))
//				.setText("info.forcecraft.book.requirements_tome.text").build().build()
//
//				.addEntry("infuser/force_engine", "info.forcecraft.book.force_engine.entry.name", "forcecraft:force_engine")
//				.addTextPage("info.forcecraft.book.force_engine_info.text").build()
//				.addTextPage("info.forcecraft.book.force_engine_info_2.text").build()
//				.addTextPage("info.forcecraft.book.force_engine_info_3.text").build()
//				.addCraftingPage(Reference.modLoc("force_engine")).setText("info.forcecraft.book.force_engine_recipe.text").build().build()
//
//				.addEntry("infuser/force_rod", "info.forcecraft.book.force_rod.entry.name", "forcecraft:force_rod")
//				.addTextPage("info.forcecraft.book.force_rod_info.text").build()
//				.addCraftingPage(Reference.modLoc("force_rod"))
//				.setText("info.forcecraft.book.force_rod_recipe.text").build().build()
//
//				.addEntry("infuser/force_ingot", "info.forcecraft.book.force_ingot.entry.name", "forcecraft:force_ingot")
//				.addTextPage("info.forcecraft.book.force_ingot_info.text").build()
//				.addCraftingPage(Reference.modLoc("force_ingot_from_iron"))
//				.setText("info.forcecraft.book.force_ingot_recipe.text").build()
//				.addCraftingPage(Reference.modLoc("force_ingot_from_gold"))
//				.setText("info.forcecraft.book.force_ingot_recipe2.text").build()
//				.addCraftingPage(Reference.modLoc("force_ingot_from_nuggets"))
//				.setText("info.forcecraft.book.force_ingot_recipe3.text").build().build()
//
//				.addEntry("infuser/force_shears", "info.forcecraft.book.force_shears.entry.name", "forcecraft:force_shears")
//				.addTextPage("info.forcecraft.book.force_shears_info.text").build()
//				.addTextPage("info.forcecraft.book.force_shears_info2.text").build()
//				.addCraftingPage(Reference.modLoc("force_shears"))
//				.setText("info.forcecraft.book.force_shears_recipe.text").build().build()
//
//				.addEntry("infuser/baconator", "info.forcecraft.book.baconator.entry.name", "forcecraft:baconator")
//				.addTextPage("info.forcecraft.book.baconator_info.text").build()
//				.addCraftingPage(Reference.modLoc("baconator"))
//				.setText("info.forcecraft.book.baconator_recipe.text").build()
//				.build()
//
//				.addEntry("infuser/bacon", "info.forcecraft.book.bacon.entry.name", "forcecraft:raw_bacon")
//				.addTextPage("info.forcecraft.book.bacon_info.text").build()
//				.addSmeltingPage(Reference.modLoc("cooked_bacon_from_smelting"))
//				.setText("info.forcecraft.book.bacon_recipe.text").build()
//				.addEntityPage("minecraft:pig").build()
//				.addEntityPage("forcecraft:cold_pig").build()
//				.build()
//
//				.addEntry("infuser/claw", "info.forcecraft.book.claw.entry.name", "forcecraft:claw")
//				.addTextPage("info.forcecraft.book.claw_info.text").build()
//				.addEntityPage("minecraft:bat").build().build()
//
//				.addEntry("infuser/bottled_wither", "info.forcecraft.book.bottled_wither.entry.name", "forcecraft:bottled_wither")
//				.addTextPage("info.forcecraft.book.bottled_wither_info.text").build()
//				.addEntityPage("minecraft:wither").build().build()
//
//				.addEntry("infuser/inert_core", "info.forcecraft.book.inert_core.entry.name", "forcecraft:inert_core")
//				.addTextPage("info.forcecraft.book.inert_core_info.text").build()
//				.addImagePage(Reference.modLoc("textures/gui/entries/burning_inert.png"))
//				.setText("info.forcecraft.book.inert_core_info2.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.BOTTLED_WITHER.get())).build()
//				.build()
//
//				.addEntry("infuser/force_flask", "info.forcecraft.book.force_flask.entry.name", "forcecraft:force_flask")
//				.addTextPage("info.forcecraft.book.force_flask_info.text").build()
//				.addCraftingPage(Reference.modLoc("force_flask"))
//				.setText("info.forcecraft.book.force_flask_recipe.text").build()
//				.addCraftingPage(Reference.modLoc("force_flask_from_entity_flask"))
//				.setText("info.forcecraft.book.force_flask_recipe2.text").build()
//				.build()
//
//				.addEntry("infuser/furnace", "info.forcecraft.book.force_furnace.entry.name", "forcecraft:force_furnace")
//				.addTextPage("info.forcecraft.book.force_furnace_info.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.SPEED_CORE.get()))
//				.setText("info.forcecraft.book.force_furnace_speed_core.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.HEAT_CORE.get()))
//				.setText("info.forcecraft.book.force_furnace_heat_core.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.GRINDING_CORE.get()))
//				.setText("info.forcecraft.book.force_furnace_grinding_core.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.FREEZING_CORE.get()))
//				.setText("info.forcecraft.book.force_furnace_freezing_core.text").build()
//				.addSpotlightPage(new ItemStack(ForceRegistry.EXPERIENCE_CORE.get()))
//				.setText("info.forcecraft.book.force_furnace_experience_core.text").build()
//				.addCraftingPage(Reference.modLoc("force_furnace")).setText("info.forcecraft.book.force_furnace_recipe.text").build().build()
//
//				.addEntry("infuser/upgrade_core", "info.forcecraft.book.upgrade_core.entry.name", "forcecraft:upgrade_core")
//				.addTextPage("info.forcecraft.book.upgrade_core_info.text").build()
//				.addCraftingPage(Reference.modLoc("transmutation/upgrade_core")).setText("info.forcecraft.book.upgrade_core_recipe.text").build().build()

		consumer.accept(bookBuilder);
	}
}
