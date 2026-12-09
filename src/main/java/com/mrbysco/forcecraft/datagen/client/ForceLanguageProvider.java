package com.mrbysco.forcecraft.datagen.client;

import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.registry.ForceEffects;
import com.mrbysco.forcecraft.registry.ForceEntities;
import com.mrbysco.forcecraft.registry.ForceFluids;
import com.mrbysco.forcecraft.registry.ForceRegistry;
import com.mrbysco.forcecraft.registry.ForceSounds;
import com.mrbysco.forcecraft.registry.ForceTags;
import com.mrbysco.forcecraft.registry.helper.ForceBrickReg;
import com.mrbysco.forcecraft.registry.helper.ForceFurnaceReg;
import com.mrbysco.forcecraft.registry.helper.ForceTorchReg;
import net.minecraft.data.PackOutput;
import net.minecraft.locale.Language;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class ForceLanguageProvider extends LanguageProvider {
	public ForceLanguageProvider(PackOutput packOutput) {
		super(packOutput, Reference.MOD_ID, Language.DEFAULT);
	}

	@Override
	protected void addTranslations() {
		add("itemGroup.forcecraft", "ForceCraft");

		addTags();

		addEntityType(ForceEntities.BOMB, "Bomb");
		addEntityType(ForceEntities.FORCE_ARROW, "Force Arrow");
		addEntityType(ForceEntities.COLD_CHICKEN, "Cold Chicken");
		addEntityType(ForceEntities.COLD_COW, "Cold Cow");
		addEntityType(ForceEntities.COLD_PIG, "Cold Pig");
		addEntityType(ForceEntities.CREEPER_TOT, "Creeper Tot");
		addEntityType(ForceEntities.ENDER_TOT, "Ender Tot");
		addEntityType(ForceEntities.ANGRY_ENDERMAN, "Angry Enderman");

		addBlock(ForceRegistry.POWER_ORE, "Power Ore");
		addBlock(ForceRegistry.DEEPSLATE_POWER_ORE, "Deepslate Power Ore");
		addBlock(ForceRegistry.NETHER_POWER_ORE, "Nether Power Ore");
		addBlock(ForceRegistry.FORCE_LOG, "Force Log");
		addBlock(ForceRegistry.FORCE_WOOD, "Force Wood");
		addBlock(ForceRegistry.FORCE_LEAVES, "Force Leaves");
		addBlock(ForceRegistry.FORCE_SAPLING, "Force Sapling");
		addBlock(ForceRegistry.FORCE_PLANKS.getPlanks(), "Force Planks");
		addBlock(ForceRegistry.FORCE_PLANKS.getButton(), "Force Button");
		addBlock(ForceRegistry.FORCE_PLANKS.getFence(), "Force Fence");
		addBlock(ForceRegistry.FORCE_PLANKS.getFenceGate(), "Force Fence Gate");
		addBlock(ForceRegistry.FORCE_PLANKS.getPressurePlate(), "Force Pressure Plate");
		addBlock(ForceRegistry.FORCE_PLANKS.getSign(), "Force Sign");
		addBlock(ForceRegistry.FORCE_PLANKS.getHangingSign(), "Force Hanging Sign");
		addBlock(ForceRegistry.FORCE_PLANKS.getStairs(), "Force Stairs");
		addBlock(ForceRegistry.FORCE_PLANKS.getSlab(), "Force Slab");
		addBlock(ForceRegistry.FORCE_PLANKS.getDoor(), "Force Door");
		addBlock(ForceRegistry.FORCE_PLANKS.getTrapdoor(), "Force Trapdoor");
		addBlock(ForceRegistry.FORCE_PLANKS.getShelf(), "Force Shelf");
		addBlock(ForceRegistry.FORCE_ENGINE, "Force Engine");
		addBlock(ForceRegistry.FORCE_INFUSER, "Force Infuser");
		addBlock(ForceRegistry.FORCE_FURNACE, "Force Furnace");
		for (ForceFurnaceReg reg : ForceRegistry.getFurnaces()) {
			String colorPrefix = getColorPrefix(reg.getColor());
			addBlock(reg.getFurnace(), colorPrefix + "Force Furnace");
		}

		addItem(ForceRegistry.FORCE_HELMET, "Force Cap");
		addItem(ForceRegistry.FORCE_CHEST, "Force Tunic");
		addItem(ForceRegistry.FORCE_LEGS, "Force Kilt");
		addItem(ForceRegistry.FORCE_BOOTS, "Force Boots");

		addItem(ForceRegistry.FORCE_GEM, "Force Gem");
		addItem(ForceRegistry.FORCE_NUGGET, "Force Nugget");
		addItem(ForceRegistry.FORCE_INGOT, "Force Ingot");
		addItem(ForceRegistry.FORCE_STICK, "Force Stick");
		addItem(ForceRegistry.FORCE_GEAR, "Force Gear");
		addItem(ForceRegistry.GOLDEN_POWER_SOURCE, "Golden Power Source");
		addItem(ForceRegistry.CLAW, "Claw");
		addItem(ForceRegistry.INERT_CORE, "Inert Core");
		addItem(ForceRegistry.ROCS_FEATHER, "Roc's Feather");
		addItem(ForceRegistry.FEATHER_DUST, "Feather Dust");
		addItem(ForceRegistry.TREASURE_CORE, "Treasure Core");
		addItem(ForceRegistry.LIFE_CARD, "Life Card");
		addItem(ForceRegistry.DARKNESS_CARD, "Darkness Card");
		addItem(ForceRegistry.UNDEATH_CARD, "Undeath Card");
		addItem(ForceRegistry.SOUL_WAFER, "Soul Wafer");
		addItem(ForceRegistry.RAW_BACON, "Raw Bacon");
		addItem(ForceRegistry.COOKED_BACON, "Cooked Bacon");
		addItem(ForceRegistry.UPGRADE_TOME, "Upgrade Tome");
		addItem(ForceRegistry.EXPERIENCE_TOME, "Experience Tome");
		addItem(ForceRegistry.FORTUNE_COOKIE, "Fortune Cookie");
		add("item.forcecraft.fortune_cookie.tooltip", "Eat me!");
		addItem(ForceRegistry.FORTUNE, "Fortune");
		addItem(ForceRegistry.FORCE_ROD, "Force Rod");
		add("item.forcecraft.force_rod.time", "Rod of Time");
		add("item.forcecraft.force_rod.speed1", "Rod of Speed I");
		add("item.forcecraft.force_rod.speed2", "Rod of Speed II");
		add("item.forcecraft.force_rod.speed3", "Rod of Speed III");
		add("item.forcecraft.force_rod.speed4", "Rod of Speed IV");
		add("item.forcecraft.force_rod.speed5", "Rod of Speed V");
		add("item.forcecraft.force_rod.healing1", "Rod of Restoration MK1");
		add("item.forcecraft.force_rod.healing2", "Rod of Restoration MK2");
		add("item.forcecraft.force_rod.heat", "Rod of Fire Resistance");
		add("item.forcecraft.force_rod.ender", "Rod of Return");
		add("item.forcecraft.force_rod.camo", "Rod of Invisibility");
		add("item.forcecraft.force_rod.sight", "Rod of Vision");
		addItem(ForceRegistry.FORCE_PICKAXE, "Force Pickaxe");
		addItem(ForceRegistry.FORCE_AXE, "Force Axe");
		addItem(ForceRegistry.FORCE_SWORD, "Force Sword");
		addItem(ForceRegistry.FORCE_SHOVEL, "Force Shovel");
		addItem(ForceRegistry.FORCE_SHEARS, "Force Shears");
		addItem(ForceRegistry.FORCE_BOW, "Force Bow");
		addItem(ForceRegistry.FORCE_MITT, "Force Mitt");
		addItem(ForceRegistry.FORCE_BUCKET, "Force Bucket");
		addItem(ForceRegistry.FORCE_ARROW, "Force Arrow");
		addItem(ForceRegistry.SNOW_COOKIE, "Snow Cookie");
		addItem(ForceRegistry.PILE_OF_GUNPOWDER, "Small Pile of Gunpowder");
		for (Map.Entry<DyeColor, DeferredItem<Item>> entry : ForceRegistry.getMobChunks().entrySet()) {
			String colorPrefix = getColorPrefix(entry.getKey());
			addItem(entry.getValue(), colorPrefix + "Mob Chunk");
		}
		add("item.forcecraft.mob_chunk.bound", "%s Mob Chunk");
		for (Map.Entry<DyeColor, DeferredItem<Item>> entry : ForceRegistry.getMobIngots().entrySet()) {
			String colorPrefix = getColorPrefix(entry.getKey());
			addItem(entry.getValue(), colorPrefix + "Mob Ingot");
		}
		addItem(ForceRegistry.BOMB, "Bomb");
		addItem(ForceRegistry.SUPER_BOMB, "Super Bomb");

		addItem(ForceRegistry.FORCE_PACK, "Force Pack");
		addItem(ForceRegistry.FORCE_PACK_UPGRADE, "Force Pack Upgrade");
		addItem(ForceRegistry.FORCE_BELT, "Force Belt");
		addItem(ForceRegistry.UPGRADE_CORE, "Upgrade Core");
		addItem(ForceRegistry.EXPERIENCE_CORE, "Experience Core");
		addItem(ForceRegistry.FROZEN_CORE, "Frozen Core");
		addItem(ForceRegistry.GRINDING_CORE, "Grinding Core");
		addItem(ForceRegistry.HEAT_CORE, "Heat Core");
		addItem(ForceRegistry.SPEED_CORE, "Speed Core");

		add(ForceRegistry.FORCE_FLUID_BLOCK.get(), "Liquid Force");
		add(ForceFluids.FORCE_FLUID.get().getDescriptionId(), "Liquid Force");
		add("fluid.forcecraft.fluid_force_source", "Liquid Force");

		for (ForceBrickReg brickReg : ForceRegistry.getBricks()) {
			String colorPrefix = getColorPrefix(brickReg.getColor());
			addBlock(brickReg.getBrick(), colorPrefix + "Force Brick");
			addBlock(brickReg.getWall(), colorPrefix + "Force Brick Wall");
			addBlock(brickReg.getStairs(), colorPrefix + "Force Brick Stairs");
			addBlock(brickReg.getSlab(), colorPrefix + "Force Brick Slab");
		}

		addTorch(ForceRegistry.FORCE_TORCH, "Force Torch");
		for (ForceTorchReg torchReg : ForceRegistry.getTorches()) {
			if (torchReg.getColor() != null) {
				String colorPrefix = getColorPrefix(torchReg.getColor());
				addTorch(torchReg, colorPrefix + "Force Torch");
			}
		}
		addTorch(ForceRegistry.HEAT_TORCH, "Heat Torch");
		addTorch(ForceRegistry.HEALING_TORCH, "Healing Torch");
		addTorch(ForceRegistry.BANE_TORCH, "Bane Torch");
		addTorch(ForceRegistry.CAMO_TORCH, "Camo Torch");
		addTorch(ForceRegistry.TIME_TORCH, "Time Torch");

		// Keybinds
		add("key.category.forcecraft.category", "Forcecraft");
		add("key.forcecraft.open_hotbar_pack", "Open hotbar Force Pack");
		add("key.forcecraft.open_hotbar_belt", "Open hotbar Force Belt");
		add("key.forcecraft.force", "Force Key");
		add("key.category.forcecraft.quick_use", "Forcecraft Quick Use");
		add("key.forcecraft.quick_use_1", "Force Belt Slot 1");
		add("key.forcecraft.quick_use_2", "Force Belt Slot 2");
		add("key.forcecraft.quick_use_3", "Force Belt Slot 3");
		add("key.forcecraft.quick_use_4", "Force Belt Slot 4");
		add("key.forcecraft.quick_use_5", "Force Belt Slot 5");
		add("key.forcecraft.quick_use_6", "Force Belt Slot 6");
		add("key.forcecraft.quick_use_7", "Force Belt Slot 7");
		add("key.forcecraft.quick_use_8", "Force Belt Slot 8");

		// Config
		addConfig("general", "General", "General Settings");
		addConfig("forceInfusingTime", "Force Infusing Time", "The max amount of ticks it takes to charge a tool with Force [Default: 120 (6 seconds)]");
		addConfig("enderSwordCooldown", "Ender Sword Cooldown", "The cooldown of the Ender Sword in ticks [Default: 30]");
		addConfig("repeatInfusePenalty", "Repeat Infuse Penalty", "When enabled repeating an infusion will not give full points [Default: true]");
		addConfig("allowEnchantingTable", "Allow Enchanting Table", "When enabled the Force tools can be enchanted regularly in an Enchantment Table [Default: false]");
		addConfig("furnaceOutputBlacklist", "Furnace Output Blacklist", "An additional list of blockentities the Force Furnace can NOT insert into [Syntax: modid:blockentity_id]\n" +
				"Examples: \"minecraft:shulker_box\" would stop it inserting into shulkers");

		addConfig("fortunes", "Fortunes", "Fortune Messages");
		addConfig("fortuneMessages", "Fortune Messages", "Adding lines / removing lines specifies what the fortunes can say");

		addConfig("rod", "Rod", "Rod Settings");
		addConfig("buffRadius", "Buff Radius", "The radius of the buff effect around the activated position [Default: 5]");
		addConfig("timeRadius", "Time Radius", "The radius of the time effect around the activated position [Default: 5]");
		addConfig("timeCooldown", "Time Cooldown", "The cooldown of the Rod of Time in ticks [Default: 100]");

		addConfig("torch", "Torch", "Torch Settings");
		addConfig("torchRadius", "Torch Radius", "The radius of the torch effect around the activated position [Default: 3]");
		addConfig("timeTorchRadius", "Time Torch Radius", "The radius of the time torch effect around the activated position [Default: 3]");
		addConfig("timeTorchEnabled", "Time Torch Enabled", "Enable Time Torch infusing [Default: true]");
		addConfig("timeRodEnabled", "Time Rod Enabled", "Enable Time Rod infusing [Default: true]");
		addConfig("timeWeaponEnabled", "Time Weapon Enabled", "Enable Time Weapon infusing [Default: true]");
		addConfig("timeTorchLogging", "Time Torch Logging", "Log when a player places a Time Torch [Default: true]");
		addConfig("defaultTimeMode", "Default Time Mode", "The default time mode for the Time Torch [Default: STOP]");

		addConfig("time", "Time", "Time Settings");
		addConfig("entitySpeedDuration", "Entity Speed Duration", "The duration of the speed effect for entities in ticks (20 ticks = 1 second) [Default: 200]");
		addConfig("blockSpeedDuration", "Block Speed Duration", "The duration of the speed effect for blocks in ticks (20 ticks = 1 second) [Default: 200]");
		addConfig("timeMaxStacks", "Time Max Stacks", "The maximum number of time stacks [Default: 3]");
		addConfig("slowSpeed", "Slow Speed", "The speed multiplier for slow time mode [Default: 0.25]");
		addConfig("fastSpeed", "Fast Speed", "The speed multiplier for fast time mode [Default: 2.0]");
		addConfig("hyperSpeed", "Hyper Speed", "The speed multiplier for hyper time mode [Default: 4.0]");

		addConfig("worldgen", "World Generation", "World Generation Settings");
		addConfig("generateForceOre", "Generate Force Ore", "Enable Force Ore generation [Default: true]");
		addConfig("generateNetherForceOre", "Generate Nether Force Ore", "Enable Force Ore generation in The Nether [Default: true]");
		addConfig("generateForceTree", "Generate Force Tree", "Enable Force Tree generation [Default: true]");

		//Networking
		add("forcecraft.networking.ender_pos_change.failed", "Failed to change Rod Position: %s");
		add("forcecraft.networking.pack_change.failed", "Failed to change Force Pack: %s");
		add("forcecraft.networking.stop_infuser_sound.failed", "Failed to stop Infuser sound: %s");
		add("forcecraft.networking.open_force_menu.failed", "Failed to open Force Menu: %s");

		//Subtitles
		addSubtitle(ForceSounds.WHOOSH, "Whooshing");
		addSubtitle(ForceSounds.FAIRY_PICKUP, "Fairy being absorbed");
		addSubtitle(ForceSounds.FAIRY_LISTEN, "Fairy yelling");
		addSubtitle(ForceSounds.FAIRY_LISTEN_SPECIAL, "Fairy wishing a happy birthday");
		addSubtitle(ForceSounds.INFUSER_DONE, "Infuser Completes");
		addSubtitle(ForceSounds.INFUSER_DONE2, "Infuser Completes");
		addSubtitle(ForceSounds.INFUSER_WORKING, "Infuser Processing");
		addSubtitle(ForceSounds.INFUSER_SPECIAL_BEEP, "Infuser Beeps");
		addSubtitle(ForceSounds.INFUSER_SPECIAL_DONE, "Infuser Completes");
		addSubtitle(ForceSounds.INFUSER_SPECIAL, "Infuser Humming");
		addSubtitle(ForceSounds.HEART_PICKUP, "Heart Pickup");
		addSubtitle(ForceSounds.FORCE_PUNCH, "Force Punched");

		//Effects
		addEffect(ForceEffects.BLEEDING, "Bleeding");
		addEffect(ForceEffects.FROZEN, "Frozen");
		addEffect(ForceEffects.TIME_SLOWDOWN, "Time Slowdown");
		addEffect(ForceEffects.TIME_SPEEDUP, "Time Speedup");

		// Components
		add("forcecraft.component.force_stored", "Force Stored: %s");

		add("forcecraft.component.force1", "Force I");
		add("forcecraft.component.force2", "Force II");

		add("forcecraft.component.damage", "Damage");
		add("forcecraft.component.damage1", "Damage I");
		add("forcecraft.component.damage2", "Damage II");
		add("forcecraft.component.damage3", "Damage III");
		add("forcecraft.component.damage4", "Damage IV");
		add("forcecraft.component.damage5", "Damage V");

		add("forcecraft.component.speed1", "Speed I");
		add("forcecraft.component.speed2", "Speed II");
		add("forcecraft.component.speed3", "Speed III");
		add("forcecraft.component.speed4", "Speed IV");
		add("forcecraft.component.speed5", "Speed V");

		add("forcecraft.component.lumberjack", "Lumberjack");
		add("forcecraft.component.rainbow", "§bRain§ebow");

		add("forcecraft.component.luck1", "Luck I");
		add("forcecraft.component.luck2", "Luck II");
		add("forcecraft.component.luck3", "Luck III");
		add("forcecraft.component.luck4", "Luck IV");

		add("forcecraft.component.grinding", "Grinding");
		add("forcecraft.component.freezing", "Freezing");
		add("forcecraft.component.false", "False");
		add("forcecraft.component.touch", "Touch");

		add("forcecraft.component.bleed1", "Bleeding I");
		add("forcecraft.component.bleed2", "Bleeding II");
		add("forcecraft.component.bleed3", "Bleeding III");

		add("forcecraft.component.time_mode", "Mode: %s");
		add("forcecraft.time_mode.stop", "Stop");
		add("forcecraft.time_mode.slow", "Slow");
		add("forcecraft.time_mode.fast", "Fast");
		add("forcecraft.time_mode.hyper", "Hyper");

		add("forcecraft.component.craft", "Craft");
		add("forcecraft.component.time", "Time");
		add("forcecraft.component.heat", "Heat");
		add("forcecraft.component.bane", "Bane");
		add("forcecraft.component.forge", "Forge");
		add("forcecraft.component.wing", "Wing");

		add("forcecraft.component.healing1", "Healing I");
		add("forcecraft.component.healing2", "Healing II");

		add("forcecraft.component.camo", "Camo");
		add("forcecraft.component.sight", "Sight");

		add("forcecraft.component.sturdy1", "Sturdy I");
		add("forcecraft.component.sturdy2", "Sturdy II");

		add("forcecraft.component.ender", "Ender");
		add("forcecraft.component.soul", "Soul");

		add("forcecraft.component.light1", "Light I");
		add("forcecraft.component.light2", "Light II");
		add("forcecraft.component.light3", "Light III");
		add("forcecraft.component.light4", "Light IV");
		add("forcecraft.component.light5", "Light V");

		add("forcecraft.component.treasure", "Treasure");

		//Item tooltips
		add("forcecraft.component.upgrade_book.tier", "Tier %s");
		add("forcecraft.component.upgrade_book.points", "%s Force Points");
		add("forcecraft.component.upgrade_book.next_tier", "Next Tier: %s");
		add("forcecraft.component.upgrade_book.max_tier", "Max Tier");
		add("forcecraft.serious_bomb.tooltip", "Serious Business.");
		add("forcecraft.experience_tome.tooltip", "EXP: %s");


		//UI
		add("forcecraft.gui.guide_book", "Book of Mudora");
		add("forcecraft.container.belt", "Force Belt");
		add("forcecraft.container.pack", "Force Pack");
		add("forcecraft.container.force_furnace", "Force Furnace");
		add("forcecraft.container.spoils_bag", "Spoils Bag");
		add("forcecraft.container.card", "Item Card");
		add("forcecraft.container.force_engine", "Force Engine");
		add("forcecraft.container.force", "Force");

		//Infuser UI
		add("gui.forcecraft.infuser.nobook", "Upgrade Tome required");
		add("gui.forcecraft.infuser.patchouli", "The info screen requires Patchouli");
		add("gui.forcecraft.infuser.empty.tooltip", "Empty");
		add("gui.forcecraft.infuser.help.tooltip", "Help");
		add("gui.forcecraft.infuser.start.tooltip", "Start Infusion");
		add("gui.forcecraft.infuser.missing.tooltip", "Upgrade Tome or Center Slot empty");
		add("gui.forcecraft.infuser.missing.rf.tooltip", "Need more RF to operate");
		add("gui.forcecraft.infuser.missing.recipe", "Cannot find matching infusion recipe");
		add("gui.forcecraft.infuser.button.guide", "Open Guide GUI");
		add("gui.forcecraft.infuser.button.button", "Start Button");
		add("gui.forcecraft.infuser.button.left", "Previous Page");
		add("gui.forcecraft.infuser.button.right", "Next Page");
		add("gui.forcecraft.infuser.button.close_guide", "Return");

		//Force Engine UI
		add("gui.forcecraft.force_engine.empty", "Empty");

		//Rename and recolor screen
		add("gui.forcecraft.rename.title", "Rename and Recolor");

		// Interactions
		add("forcecraft.bow.switch_mode", "Changed to %s.");
		add("forcecraft.bow.no_torch", "No torch available.");
		add("forcecraft.bow.mode.normal", "Normal");
		add("forcecraft.bow.mode.torch", "Torch");
		add("forcecraft.bow.mode.ice", "Ice");
		add("forcecraft.bow.mode.fire", "Fire");
		add("forcecraft.bow.mode.ender", "Ender");

		// Infuser Guide
		add("forcecraft.gui.infuser.guide.unknown", "Unknown Upgrade");
		addGuideEntry("force",
				"It appears to be a small fragment of Force. Perhaps I could use this to modify a sword.",
				"This upgrade can be used to turn certain items into more Forceful versions of themselves. It also seems to imbue Force Swords with Knockback.",
				"[Force] Tier: 1 Mlvl: 2");
		addGuideEntry("damage",
				"They say that bats hold the secret to increased damage.",
				"This upgrade serves to boost the damage of the weapon to which it is attached. On Force Swords it gives Sharpness, while Punch is given to Force Bows.",
				"[Damage] Tier: 1 Mlvl: 5");
		addGuideEntry("speed",
				"Tastes like win, and diabetes.",
				"This upgrade imbues Force Tools with the ability to break blocks faster, and gives an overall speed boost to players when used on a Force Rod. If used to upgrade armor the player will move faster.",
				"[Speed] Tier: 1 Mlvl: 5");
		addGuideEntry("lumberjack",
				"Apparently these Forceful Logs hold the power to quickly destroying their brethren.",
				"This upgrade transforms a Force Axe into a treebliterating tool of mass destruction, although the durability cost for such monstrous tool is also, well, monstrous.",
				"[Lumberjack] Tier: 1 Mlvl: 1");
		addGuideEntry("experience",
				"I might be able to get one from an Enchanted Book. Now where did that Force Rod go? If I can manage to get one I should put it on a book.",
				"This upgrade has only one function: to upgrade a normal book into an Experience Tome, which is able to store an infinite amount of experience for the player. Shift right-click it to store experience, and right-click to recall it. There is a small percent loss, but it's free.",
				"[Experience] Tier: 2 Mlvl: 1");
		addGuideEntry("freezing",
				"Is this made out of snow?",
				"Don't eat that cookie! It doesn't do anything anyway. Upgrading your Force Bow with Freezing will allow it to shoot Ice Arrows which will freeze your enemies in place for a short time, and even change some blocks in the world.",
				"[Freezing] Tier: 2 Mlvl: 1");
		addGuideEntry("grinding",
				"This is either a rock, or a really misshapen pancreas.",
				"This upgrade allows for certain items and drops to be ground into powdery substances or other useful materials.", //Try mining some ore with it and you'll get more return than usual.
				"[Grinding] Tier: 2 Mlvl: 1");
		addGuideEntry("luck",
				"A nugget of otherworldly wisdom stuffed inside a delicious confection.",
				"The Luck upgrade enhances the amount of loot one receives for performing almost any task. on the Force Sword it gives Looting, causing enemies slain to drop more loot. On any standard block breaking tool it will give Fortune, which increases the drop rate of certain items.",
				"[Luck] Tier! 2 Mlvl: 4");
		addGuideEntry("pack_upgrade",
				"I might try and upgrade a Force Pack with this strange item.",
				"This unique upgrade serves to increase the storage capacity of Force Packs by 8 slots per upgrade, up to a total size of 40 slots. Force Packs oan only be upgraded once per tier, so you'll have to get to tier 5 before you can max out any Force Pack.",
				"[Holding] Tier: 2 Mlvl: 1");
		addGuideEntry("rainbow",
				"Colorful cloth abounds with this gorgeous gem.",
				"This upgrade is only valid on the Force Shears and randomly changes the color of wool dropped from sheep, Try it out!",
				"[Rainbow] Tier: 2 Mlvl: 1");
		addGuideEntry("bleed",
				"You'll shoot your eye out!",
				"Bleeding will cause entities that are struck to quickly take small amounts of bleed damage over time. This works on both the Force Sword and Bow and does stack with burning damage.",
				"[Bleed] Tier: 3 Mlvl: 3");
		addGuideEntry("false",
				"It appears to be some discarded glass left behind by a Flask-wielding lunatic.",
				"The False upgrade, when present on a Force Sword will never deal a finishing blow to an enemy when struck.", //This could be useful for weakening monsters so they can be easily captured in Force Flasks.
				"[False] Tier: 3 Mlvl: 1");
		addGuideEntry("time",
				"A perfect timepiece.",
				"Time is relative, At least it will be when you place this upgrade on a Force Sword or Force Rod. Shift right clicking the rod will change modes while right clicking will use it. Try it out!",
				"[Time] Tier: 3 Mlvl: 1");
		addGuideEntry("touch",
				"Spiders aren't the only ones who can weave this Silky material.",
				"This upgrade imbues basic Force Tools with Silk Touch, which generally applies before upgrades like Grinding or Heat.",
				"[Touch] Tier: 3 Mlvl: 1");
		addGuideEntry("bane",
				"You probably shouldn't eat this... Just jam it on a sword.",
				"When an entity is struck with a Bane imbued weapon they are likely to lose some of their inherent abilities. Creepers and Enderman are perfect examples of this principle.",
				"[Bane] Tier: 4 Mlvl: 1");
		addGuideEntry("heat",
				"This Golden Power is not so hard to obtain.",
				"Heat is valid on every iteration of Force Tool and has a tendency to ignite things it comes into contact with. If you put Heat on shears. You're a terrible person.",
				"[Heat] Tier: 4 Mlvl: 1");
		addGuideEntry("camo",
				"Nothing to see here, except a floating set of armor.",
				"Camo will make Force Armor invisible, if you'd rather not appear to be wearing armor, or it can be placed on a Force Rod to give short spurts of invisibility to its user.",
				"[Camo] Tier: 5 Mlvl: 1");
		addGuideEntry("healing",
				"Your tears give me strength... and regeneration.",
				"Healing will heal any entity it hits for 1 heart per level, unless of course that entity happens to be undead. Healing can be placed on a sword, bow and rod, and will heal the user when the rod is used.",
				"[Healing] Tier: 5 Mlvl: 2");
		addGuideEntry("sight",
				"I'm pretty sure it's a potion of some kind, but then again I'm just a sentence. Perhaps if I could just See a little better...",
				"Upgrading a Force Rod with Sight will give Night Vision to the user for about a minute per use. It's worth noting that only an unmodified Potion of Night Vision may be used.",
				"[Sight] Tier: 5 Mlvl: 1");
		addGuideEntry("wing",
				"May contain feathers.",
				"Wing Swords will fling their user when they right-click while holding the jump key, or allow small amounts of flight with a sneak jump right-click combination. On armor it will also allow flight and increase the maximum duration of flight.",
				"[Wing] Tier: 5 MLvl: 1");
		addGuideEntry("sturdy",
				"The hardest substance known to post-apocalyptic blocky man.",
				"This upgrade can be used to imbue Unbreaking on all Force Tools but the Shears and Sword, or it can be attached to Force Armor once to reduce incoming damage by a fairly signifoant amount. Sturdy can also be used to upgrade packs and belts to make them immune to damage and despauning.",
				"[Sturdy] Tier: 6 Mlvl: 2");
		addGuideEntry("ender",
				"This dark orb must house some potent spatial magic.",
				"Teleportation - not just for Endermen anymore! Harness this space-bending upgrade on a Force Sword or Rod for easy transportation, or have loads of fun griefing your buddies with the Ender Bow. Teleport responsibly.",
				"[Ender] Tier: 6 Mlvl: 1");
		addGuideEntry("soul",
				"A thin, brittle wafer holds a restless spirit.",
				"The Soul upgrade on Force Swords will occasionally cause Mob Chunks to drop, which can be used to craft vanilla spawners for that mob or even be smelted into colored Mob Ingots.",
				"[Soul] Tier: 6 Mlvl: 1");
		addGuideEntry("light",
				"It's glowing, yet stone-like.",
				"At the moment this can only be used to add Smite to Force Swords. (This will change eventually.)",
				"[Light] Tier: 7 Mlvl: 5");
		addGuideEntry("treasure",
				"Everyone loves treasure.",
				"When entities are killed with a Treasure imbued weapon they will occasionally drop Treasure Cards, which can then be crafted into a Spoils Bag for some phat loot. Fortune increases the drop rate as well.",
				"[Treasure] Tier: 7 Mlvl: 1");

		//JEI Compat
		add("forcecraft.gui.jei.category.freezing", "Freezing");
		add("forcecraft.gui.jei.category.grinding", "Grinding");
		add("forcecraft.gui.jei.category.grinding.tooltip", "% Chance");
		add("forcecraft.gui.jei.category.infuser", "Infuser");
		add("forcecraft.gui.jei.category.infuser.tier", "Tier: %s");

		// Advancements
		addAdvancement("root", "Forcecraft", "This is where it all begins!");
		addAdvancement("force_ingot", "May the Force B with U", "Craft a Force Ingot");
		addAdvancement("force_shears", "What a jerk", "Unnaturally shear an unsuspecting animal");
		addAdvancement("force_rod", "A Rod For All Seasons", "Craft a Force Rod");
		addAdvancement("force_pack", "Smart Storage", "Craft a Force Pack");
		addAdvancement("force_pack_upgrade", "Upgrade Time", "Upgrade your Force Pack");
		addAdvancement("force_sapling", "Shiny Trees", "Transmutate a Sapling into a Force Sapling using a Force Rod");
		addAdvancement("force_stick", "Better than Sticks", "Craft Force Sticks from Force planks");
		addAdvancement("force_infuser", "Precision Enchanting", "Craft a Force Infuser");
		addAdvancement("upgrade_tome", "Room for Improvement", "Craft an Upgrade Tome");
		addAdvancement("bane", "Bane of Undeadthropods", "Infuse a tool with Bane");
		addAdvancement("tome_mastery", "Mastery", "Upgrade an Upgrade Tome to tier 7");
	}

	private String getColorPrefix(@Nullable DyeColor dyeColor) {
		String colorPrefix = dyeColor == null ? "" : dyeColor.getName() + " ";
		if (!colorPrefix.isBlank()) {
			colorPrefix = Arrays.stream(colorPrefix.split("_"))
					.map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
					.collect(Collectors.joining(" "));
		}
		return colorPrefix;
	}

	private void addTags() {
		addTag(() -> ForceTags.BlockItems.FORCE_LOGS.block(), "Force Logs");
		addTag(() -> ForceTags.BlockItems.FORCE_BRICKS.block(), "Force Bricks");
		addTag(() -> ForceTags.BlockItems.FORCE_TORCHES.block(), "Force Torches");
		addTag(() -> ForceTags.BlockItems.FORCE_FURNACES.block(), "Force Furnaces");
		addTag(() -> ForceTags.Blocks.INCORRECT_FOR_FORCE, "Incorrect for Force");
		addTag(() -> ForceTags.Blocks.MINEABLE_WITH_MITTS, "Mineable with Mitts");
		addTag(() -> ForceTags.Blocks.TICKING_NOT_SUPPORTED, "Ticking Not Supported");
		addTag(() -> ForceTags.BlockItems.ORES.block(), "Ores");
		addTag(() -> ForceTags.BlockItems.ORES_POWER.block(), "Power Ores");
		addTag(() -> ForceTags.Blocks.COLD_EDIBLE_GRASS_BLOCKS, "Cold Edible Grass Blocks");
		addTag(() -> ForceTags.Blocks.ENDERTOT_HOLDABLE, "Ender Tot Holdable");

		addTag(() -> ForceTags.BlockItems.FORCE_LOGS.item(), "Force Logs");
		addTag(() -> ForceTags.BlockItems.FORCE_BRICKS.item(), "Force Bricks");
		addTag(() -> ForceTags.BlockItems.FORCE_TORCHES.item(), "Force Torches");
		addTag(() -> ForceTags.Items.CAN_STORE_FORCE, "Can Store Force");
		addTag(() -> ForceTags.Items.FORCE_REPAIR_INGREDIENTS, "Force Repair Ingredients");
		addTag(() -> ForceTags.Items.FORCE_ARMOR, "Force Armor");
		addTag(() -> ForceTags.Items.UPGRADE_CORES, "Upgrade Cores");
		addTag(() -> ForceTags.BlockItems.FORCE_FURNACES.item(), "Force Furnaces");
		addTag(() -> ForceTags.Items.FORCE_TOOLS, "Force Tools");
		addTag(() -> ForceTags.Items.FORCE_WEAPONS, "Force Weapons");
		addTag(() -> ForceTags.Items.MOB_CHUNKS, "Mob Chunks");
		addTag(() -> ForceTags.Items.HOLDS_ITEMS, "Holds Items");
		addTag(() -> ForceTags.Items.VALID_INFUSER_MODIFIERS, "Valid Infuser Modifiers");
		addTag(() -> ForceTags.Items.VALID_INFUSER_TOOLS, "Valid Infuser Tools");
		addTag(() -> ForceTags.Items.VALID_INFUSER_CHARGE, "Valid Infuser Charge");
		addTag(() -> ForceTags.Items.VALID_FORCE_BELT, "Valid Force Belt");
		addTag(() -> ForceTags.Items.VALID_FORCE_ITEMS, "Valid Force Items");
		addTag(() -> ForceTags.Items.VALID_DAMAGE_ITEMS, "Valid Damage Items");
		addTag(() -> ForceTags.Items.VALID_SPEED_ITEMS, "Valid Speed Items");
		addTag(() -> ForceTags.Items.VALID_LUMBERJACK_ITEMS, "Valid Lumberjack Items");
		addTag(() -> ForceTags.Items.VALID_RAINBOW_ITEMS, "Valid Rainbow Items");
		addTag(() -> ForceTags.Items.VALID_LUCK_ITEMS, "Valid Luck Items");
		addTag(() -> ForceTags.Items.VALID_GRINDING_ITEMS, "Valid Grinding Items");
		addTag(() -> ForceTags.Items.VALID_FREEZING_ITEMS, "Valid Freezing Items");
		addTag(() -> ForceTags.Items.VALID_EXPERIENCE_ITEMS, "Valid Experience Items");
		addTag(() -> ForceTags.Items.VALID_FALSE_ITEMS, "Valid False Items");
		addTag(() -> ForceTags.Items.VALID_TOUCH_ITEMS, "Valid Touch Items");
		addTag(() -> ForceTags.Items.VALID_BLEED_ITEMS, "Valid Bleed Items");
		addTag(() -> ForceTags.Items.VALID_CRAFT_ITEMS, "Valid Craft Items");
		addTag(() -> ForceTags.Items.VALID_TIME_ITEMS, "Valid Time Items");
		addTag(() -> ForceTags.Items.VALID_HEAT_ITEMS, "Valid Heat Items");
		addTag(() -> ForceTags.Items.VALID_BANE_ITEMS, "Valid Bane Items");
		addTag(() -> ForceTags.Items.VALID_FORGE_ITEMS, "Valid Forge Items");
		addTag(() -> ForceTags.Items.VALID_WING_ITEMS, "Valid Wing Items");
		addTag(() -> ForceTags.Items.VALID_HEALING_ITEMS, "Valid Healing Items");
		addTag(() -> ForceTags.Items.VALID_CAMO_ITEMS, "Valid Camo Items");
		addTag(() -> ForceTags.Items.VALID_SIGHT_ITEMS, "Valid Sight Items");
		addTag(() -> ForceTags.Items.VALID_STURDY_ITEMS, "Valid Sturdy Items");
		addTag(() -> ForceTags.Items.VALID_ENDER_ITEMS, "Valid Ender Items");
		addTag(() -> ForceTags.Items.VALID_SOUL_ITEMS, "Valid Soul Items");
		addTag(() -> ForceTags.Items.VALID_LIGHT_ITEMS, "Valid Light Items");
		addTag(() -> ForceTags.Items.VALID_TREASURE_ITEMS, "Valid Treasure Items");
		addTag(() -> ForceTags.Items.VALID_INFUSE_TORCHES, "Valid Infuse Torches");
		addTag(() -> ForceTags.Items.LIMITED_STURDY_ITEMS, "Limited Sturdy Items");
		addTag(() -> ForceTags.Items.LIMITED_DAMAGE_ITEMS, "Limited Damage Items");
		addTag(() -> ForceTags.BlockItems.ORES_POWER.item(), "Power Ores");
		addTag(() -> ForceTags.Items.GEMS_FORCE, "Force Gems");
		addTag(() -> ForceTags.Items.INGOTS_FORCE, "Force Ingots");
		addTag(() -> ForceTags.Items.NUGGETS_FORCE, "Force Nuggets");
		addTag(() -> ForceTags.Items.RODS_FORCE, "Force Rods");

		addTag(() -> ForceTags.Fluids.FORCE, "Force");
		addTag(() -> ForceTags.Fluids.FUEL, "Fuel");
		addTag(() -> ForceTags.Fluids.BIOFUEL, "Biofuel");

		addTag(() -> ForceTags.EntityTypes.VALID_BANE, "Valid Bane Entities");
		addTag(() -> ForceTags.EntityTypes.TICKING_NOT_SUPPORTED, "Ticking Not Supported");
	}

	/**
	 * Helper method for adding torch keys
	 */
	private void addTorch(ForceTorchReg torchReg, String name) {
		addBlock(torchReg.getTorch(), name);
		addBlock(torchReg.getWallTorch(), name);
	}

	public void addSubtitle(DeferredHolder<SoundEvent, SoundEvent> sound, String name) {
		String path = Reference.MOD_ID + "." + sound.getId().getPath() + ".subtitle";
		this.add(path, name);
	}

	private void addGuideEntry(String key, String hint, String text, String header) {
		String prefix = "guide." + Reference.MOD_ID + ".infuser." + key;
		this.add(prefix + ".hint", hint);
		this.add(prefix + ".text", text);
		this.add(prefix + ".header", header);
	}


	/**
	 * Add the translation of an advancement
	 *
	 * @param id          The advancement id
	 * @param name        The name of the advancement
	 * @param description The description of the advancement
	 */
	private void addAdvancement(String id, String name, String description) {
		String prefix = "advancement.forcecraft.";
		add(prefix + id + ".title", name);
		add(prefix + id + ".desc", description);
	}

	/**
	 * Add the translation for a config entry
	 *
	 * @param path        The path of the config entry
	 * @param name        The name of the config entry
	 * @param description The description of the config entry (optional in case of targeting "title" or similar entries that have no tooltip)
	 */
	private void addConfig(String path, String name, @Nullable String description) {
		this.add(Reference.MOD_ID + ".configuration." + path, name);
		if (description != null && !description.isEmpty())
			this.add(Reference.MOD_ID + ".configuration." + path + ".tooltip", description);
	}
}
