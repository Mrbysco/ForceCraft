package com.mrbysco.forcecraft.datagen.client;

import java.util.function.BiConsumer;

/**
 * Separate class for registering guide entries to avoid cluttering the language provider.
 */
public class ForceGuideEntries {

	public static void registerEntries(BiConsumer<String, String> consumer) {
		consumer.accept("forcecraft.book_of_mudora.disabled", "The Book of Mudora is disabled because Patchouli is not installed.");

		consumer.accept("item.forcecraft.book.name", "Book of Mudora");
		consumer.accept("info.forcecraft.book.subtitle", "ForceCraft 101");
		consumer.accept("info.forcecraft.book.landing", "ForceCraft is a mod focused around a power called \"Force\". $(br)Here you'll learn how to use it.");

		// Getting Started
		consumer.accept("info.forcecraft.book.getting_started.name", "Getting Started");
		consumer.accept("info.forcecraft.book.getting_started.desc", "The basics of ForceCraft.$(br2)" +
				"This section will cover the basics of ForceCraft, from obtaining Force Gems to doing your first Infusion.");
		// Force Gem
		consumer.accept("info.forcecraft.book.force_gem.entry.name", "Force Gems");
		consumer.accept("info.forcecraft.book.force_gem.text", "You know them, they are obtained through mining Power Ore. More can be obtained by using a tool enhanced with Fortune. " +
				"$(br)Force Gems can be used to craft $(l:forcecraft:getting_started/force_ingot)$(item)Force Ingots$() directly, or to be turned into Liquid Force by placing them inside a $(l:forcecraft:getting_started/infuser)$(item)Force Infuser$().");
		// Force Ingot
		consumer.accept("info.forcecraft.book.force_ingot.entry.name", "Force Ingots");
		consumer.accept("info.forcecraft.book.force_ingot.text", "Force Ingots can be crafted from Force Gems and various other types of ingots. They are used for many items in ForceCraft.");
		// Force Rod
		consumer.accept("info.forcecraft.book.force_rod.entry.name", "Force Rod");
		consumer.accept("info.forcecraft.book.force_rod.text", "Force Rods can be used to Transmute certain items into various other items, at the cost of durability per use. $(br2)" +
				"Upgrading a Force Rod will give its user special abilities when used. $(br2)" +
				"Valid upgrades for Force Rods are: $(l)Speed$(), $(l)Heat$(), $(l)Sight$(), $(l)Ender$() and $(l)Healing$()"
		);
		consumer.accept("info.forcecraft.book.force_rod.text2", "To use a Force Rod simple right click with the rod in hand.$(br2)Most Force Rods simple give a potion effect to the user when activated, however the Ender upgrade functions a little differently.$(br2)" +
				"All Force Rods may be infused with Liquid Force which will be used to repair and damage they take.");
		consumer.accept("info.forcecraft.book.force_rod.text3", "The $(item)Rod of Return$() must be initialized by shift right-clicking it. Once initialized they may be used to teleport their user to the set location.$(br2)");
		consumer.accept("info.forcecraft.book.force_rod.text3.title", "Rod of Return");
		// Force Tree
		consumer.accept("info.forcecraft.book.force_tree.entry.name", "Force Trees");
		consumer.accept("info.forcecraft.book.force_tree.text", "Force Trees can be grown by Force Transmuting a vanilla sapling into a Force Sapling.$(br2)" +
				"$(item)Force Logs$() can be used to craft $(item)Force Planks$() which are needed to make $(item)Force Sticks$() are used to craft Force Tools and Weapons. (And to craft a $(l:forcecraft:getting_started/force_rod)$(item)Force Rod$() that won't break immediately...");
		// Upgrade Tome
		consumer.accept("info.forcecraft.book.upgrade_tome.entry.name", "Upgrade Tome");
		consumer.accept("info.forcecraft.book.upgrade_tome.text", "To use the $(l:forcecraft:getting_started/infuser)$(item)Force Infuser$() you will need to craft an Upgrade Tome. The Upgrade Tome is placed in the top-left slot of the Infuser GUI. $(br2)" +
				"To level up the tome you will need to perform every infusion from the current level to reach the next level. Every infusion will unlock the darkened material in the Infuser Guide.");
		consumer.accept("info.forcecraft.book.upgrade_tome.recipe_text", "You make the Upgrade Tome by placing a $(l:forcecraft:getting_started/force_rod)$(item)Force Rod$() and a Vanilla Book into the crafting grid.");
		// Infuser
		consumer.accept("info.forcecraft.book.infuser.entry.name", "Force Infuser");
		consumer.accept("info.forcecraft.book.infuser.text", "The Force Infuser is used to infuse Force Tools and armor with various upgrades. $(br2)" +
				"To make a Force Infuser you will have to Force Transmute an Enchanting Table. $(br)" +
				"For the Force Infuser to function you will need to craft an $(l:forcecraft:getting_started/upgrade_tome)$(item)Upgrade Tome$() and place it in the top-left slot of the Infuser GUI.");
		consumer.accept("info.forcecraft.book.infuser.recipe_text", "You make the Force Infuser by placing an $(l:forcecraft:getting_started/force_rod)$(item)Force Rod$() and an Enchanting Table into the crafting grid.");
		consumer.accept("info.forcecraft.book.infuser.text2", "You will need to insert Liquid Force and RF before you can infuse anything. $(br2)" +
				"Liquid Force is obtained by placing $(l:forcecraft:getting_started/force_gem)$(item)Force Gems$() or a $(item)Force Bucket$() into the gem slot into the Infuser. $(br)" +
				"A $(l:forcecraft:getting_started/force_engine)$(item)Force Engine$() works well to provide RF to the Infuser.$(br2)" +
				"For information on specific upgrades please refer to the Force Infuser's built-in guide.");
		consumer.accept("info.forcecraft.book.infuser.title2", "Infuser Requirements");
		// Force Engine
		consumer.accept("info.forcecraft.book.force_engine.entry.name", "Force Engine");
		consumer.accept("info.forcecraft.book.force_engine.text", "Force Engines are capable of producing RF. This is great because the $(l:forcecraft:getting_started/infuser)$(item)Force Infuser$() requires RF to function. $(br2)");
		consumer.accept("info.forcecraft.book.force_engine.text2", "The Force Engine has two tanks: $(br)" +
				"The tank on the left is for fuels that the engine will burn to output energy. $(br2)" +
				"The right tank is for throttle liquids. Which will multiply the output of the Force Engine based on their effectiveness, which can drastically increase the amount of energy you produce.");
		// Force Furnace
		consumer.accept("info.forcecraft.book.force_furnace.entry.name", "Force Furnace");
		consumer.accept("info.forcecraft.book.force_furnace.text", "Force Furnaces are capable of smelting just like a vanilla furnace, but they can also be upgraded! $(br2)" +
				"Force Furnaces can be upgraded with specific $(item)Upgrade Cores$() to change their functionality.");
		consumer.accept("info.forcecraft.book.force_furnace.recipe_text", "Valid cores for the Force Furnace are: $(l)Heat$(), $(l)Speed$(), $(l)Sight$(), $(l)Grinding$(), $(l)Freezing$() and $(l)Experience$().");

	}
}
