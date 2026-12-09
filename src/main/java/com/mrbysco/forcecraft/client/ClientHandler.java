package com.mrbysco.forcecraft.client;

import com.mojang.serialization.MapCodec;
import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.client.extension.ForceArmorItemExtension;
import com.mrbysco.forcecraft.client.model.BombModel;
import com.mrbysco.forcecraft.client.model.CreeperTotModel;
import com.mrbysco.forcecraft.client.model.EnderTotModel;
import com.mrbysco.forcecraft.client.model.EngineModel;
import com.mrbysco.forcecraft.client.renderer.BombRenderer;
import com.mrbysco.forcecraft.client.renderer.CreeperTotRenderer;
import com.mrbysco.forcecraft.client.renderer.EnderTotRenderer;
import com.mrbysco.forcecraft.client.renderer.EngineBER;
import com.mrbysco.forcecraft.client.renderer.IceArrowRenderer;
import com.mrbysco.forcecraft.client.renderer.cold.ColdChickenRenderer;
import com.mrbysco.forcecraft.client.renderer.cold.ColdCowRenderer;
import com.mrbysco.forcecraft.client.renderer.cold.ColdPigRenderer;
import com.mrbysco.forcecraft.client.screen.ForceEngineScreen;
import com.mrbysco.forcecraft.client.screen.ForceFurnaceScreen;
import com.mrbysco.forcecraft.client.screen.ForceScreen;
import com.mrbysco.forcecraft.client.screen.InfuserScreen;
import com.mrbysco.forcecraft.client.screen.belt.ForceBeltScreen;
import com.mrbysco.forcecraft.client.screen.pack.ForcePackScreen;
import com.mrbysco.forcecraft.client.tint.RodColor;
import com.mrbysco.forcecraft.registry.ForceEntities;
import com.mrbysco.forcecraft.registry.ForceFluids;
import com.mrbysco.forcecraft.registry.ForceMenus;
import com.mrbysco.forcecraft.registry.ForceRegistry;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.entity.EndermanRenderer;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.ItemRenderPipelineVariant;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.pipeline.PipelineModifier;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(Dist.CLIENT)
public class ClientHandler {
	public static final ModelLayerLocation ENGINE_LAYER = new ModelLayerLocation(Reference.modLoc("engine"), "main");
	public static final ModelLayerLocation BOMB_LAYER = new ModelLayerLocation(Reference.modLoc("bomb"), "main");
	public static final ModelLayerLocation CREEPER_TOT_LAYER = new ModelLayerLocation(Reference.modLoc("creeper_tot"), "main");
	public static final ModelLayerLocation CREEPER_TOT_ARMOR_LAYER = new ModelLayerLocation(Reference.modLoc("creeper_tot"), "armor");
	public static final ModelLayerLocation ENDERTOT_LAYER = new ModelLayerLocation(Reference.modLoc("endertot"), "main");
	public static final ModelLayerLocation FAIRY_LAYER = new ModelLayerLocation(Reference.modLoc("fairy"), "main");

	public static final DeferredRegister<PipelineModifier> PIPELINE_MODIFIERS = DeferredRegister.create(NeoForgeClientRegistries.Keys.RENDER_PIPELINE_MODIFIER, Reference.MOD_ID);

	public static final DeferredHolder<PipelineModifier, PipelineModifier> SILHOUTTE = PIPELINE_MODIFIERS.register("silhouette", () -> (pipeline, name) -> {
		Identifier loc = pipeline.getLocation();
		if (loc.equals(RenderPipelines.item(new RenderPipelines.ItemParameters(ItemRenderPipelineVariant.CUTOUT, null)).getLocation()) ||
				loc.equals(RenderPipelines.item(new RenderPipelines.ItemParameters(ItemRenderPipelineVariant.TRANSLUCENT, null)).getLocation())) {
			return pipeline.toBuilder()
					.withLocation(name)
					.withFragmentShader(Reference.modLoc("core/silhouette"))
					.build();
		}
		return pipeline;
	});

	public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Reference.MOD_ID);

	public static final DeferredHolder<?, ?> FORCE_ENGINE = MENU_SCREENS.registerScreen(ForceMenus.FORCE_ENGINE, ForceEngineScreen::new);
	public static final DeferredHolder<?, ?> INFUSER = MENU_SCREENS.registerScreen(ForceMenus.INFUSER, InfuserScreen::new);
	public static final DeferredHolder<?, ?> FORCE_FURNACE = MENU_SCREENS.registerScreen(ForceMenus.FORCE_FURNACE, ForceFurnaceScreen::new);
	public static final DeferredHolder<?, ?> FORCE_BELT = MENU_SCREENS.registerScreen(ForceMenus.FORCE_BELT, ForceBeltScreen::new);
	public static final DeferredHolder<?, ?> FORCE_PACK = MENU_SCREENS.registerScreen(ForceMenus.FORCE_PACK, ForcePackScreen::new);
	public static final DeferredHolder<?, ?> FORCE = MENU_SCREENS.registerScreen(ForceMenus.FORCE, ForceScreen::new);

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ENGINE_LAYER, EngineModel::createBodyLayer);
		event.registerLayerDefinition(BOMB_LAYER, BombModel::createBodyLayer);
		event.registerLayerDefinition(CREEPER_TOT_LAYER, () -> CreeperTotModel.createBodyLayer(CubeDeformation.NONE));
		event.registerLayerDefinition(CREEPER_TOT_ARMOR_LAYER, () -> CreeperTotModel.createBodyLayer(new CubeDeformation(2.0F)));
		event.registerLayerDefinition(ENDERTOT_LAYER, EnderTotModel::createBodyLayer);
//		event.registerLayerDefinition(FAIRY, FairyModel::createBodyLayer);
	}

	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Reference.MOD_ID);

	public static DeferredHolder<?, ?> BOMB = ENTITY_RENDERS.registerRenderer(ForceEntities.BOMB, BombRenderer::new);
	public static DeferredHolder<?, ?> FORCE_ARROW = ENTITY_RENDERS.registerRenderer(ForceEntities.FORCE_ARROW, IceArrowRenderer::new);

	public static DeferredHolder<?, ?> COLD_CHICKEN = ENTITY_RENDERS.registerRenderer(ForceEntities.COLD_CHICKEN, ColdChickenRenderer::new);
	public static DeferredHolder<?, ?> COLD_COW = ENTITY_RENDERS.registerRenderer(ForceEntities.COLD_COW, ColdCowRenderer::new);
	public static DeferredHolder<?, ?> COLD_PIG = ENTITY_RENDERS.registerRenderer(ForceEntities.COLD_PIG, ColdPigRenderer::new);
	public static DeferredHolder<?, ?> CREEPER_TOT = ENTITY_RENDERS.registerRenderer(ForceEntities.CREEPER_TOT, CreeperTotRenderer::new);
	public static DeferredHolder<?, ?> ENDER_TOT = ENTITY_RENDERS.registerRenderer(ForceEntities.ENDER_TOT, EnderTotRenderer::new);
	public static DeferredHolder<?, ?> ANGRY_ENDERMAN = ENTITY_RENDERS.registerRenderer(ForceEntities.ANGRY_ENDERMAN, EndermanRenderer::new);


	public static final DependentDeferredRegister.BlockEntityRenderers BLOCKENTITY_RENDERS = DependentDeferredRegister.createBlockEntityRenderers(Reference.MOD_ID);

	public static final DeferredHolder<?, ?> FORCE_ENGINE_BLOCK_ENTITY = BLOCKENTITY_RENDERS.registerRenderer(ForceRegistry.FORCE_ENGINE_BLOCK_ENTITY, EngineBER::new);


	public static final DeferredRegister<MapCodec<? extends ItemTintSource>> ITEM_TINT_SOURCES = DeferredRegister.create(ClientRegistries.ITEM_TINT_SOURCE_TYPE, Reference.MOD_ID);

	public static final DeferredHolder<?, ?> ROD_COLOR = ITEM_TINT_SOURCES.register("rod_color", () -> RodColor.MAP_CODEC);

	private static final Identifier FORCE_FLUID_SOURCE = Reference.modLoc("block/force_fluid_source");
	private static final Identifier FORCE_FLUID_FLOWING = Reference.modLoc("block/force_fluid_flowing");

	@SubscribeEvent
	public static void registerFluidModels(final RegisterFluidModelsEvent event) {
		event.register(ForceFluids.FORCE_FLUID.get(), new FluidModel.Unbaked(
				new Material(FORCE_FLUID_SOURCE),
				new Material(FORCE_FLUID_FLOWING),
				null,
				null)
		);
	}

	@SubscribeEvent
	public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
		event.registerItem(new ForceArmorItemExtension(),
				ForceRegistry.FORCE_BOOTS, ForceRegistry.FORCE_LEGS,
				ForceRegistry.FORCE_CHEST, ForceRegistry.FORCE_HELMET
		);
//		event.registerMobEffect(new MagnetEffectExtension(), ForceEffects.MAGNET);
	}
}
