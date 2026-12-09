package com.mrbysco.forcecraft.client.screen;

import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.blockentity.infuser.InfuserBlockEntity;
import com.mrbysco.forcecraft.client.screen.guide.GuideEntry;
import com.mrbysco.forcecraft.client.screen.widgets.ProgressBar;
import com.mrbysco.forcecraft.client.util.RenderHelper;
import com.mrbysco.forcecraft.menu.InfuserMenu;
import com.mrbysco.forcecraft.registry.ForceComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.ScaledWidgetSprites;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.List;

public class InfuserScreen extends AbstractContainerScreen<InfuserMenu> {
	private static final int ENTRIES_PER_PAGE = 8;

	private Inventory inventory;
	private ProgressBar infuserProgress;
	private final Identifier INFO = Reference.modLoc("textures/gui/container/info.png");
	private final Identifier ENERGY = Reference.modLoc("textures/gui/container/energy.png");
	private final Identifier TEXTURE = Reference.modLoc("textures/gui/container/forceinfuser.png");
	private static final Identifier UNKNOWN_BLOCK = Reference.modLoc("infuser/unknown_block");

	private static final ScaledWidgetSprites GUIDE = new ScaledWidgetSprites(
			new WidgetSprites(
					Reference.modLoc("infuser/guide"),
					Reference.modLoc("infuser/guide_highlight")
			), 13, 13
	);
	private static final ScaledWidgetSprites CLOSE_GUIDE = new ScaledWidgetSprites(
			new WidgetSprites(
					Reference.modLoc("infuser/close_guide"),
					Reference.modLoc("infuser/close_guide_highlight")
			), 13, 13
	);
	private static final ScaledWidgetSprites ARROW_RIGHT = new ScaledWidgetSprites(
			new WidgetSprites(
					Reference.modLoc("infuser/arrow_right"),
					Reference.modLoc("infuser/arrow_right_highlight")
			), 13, 13
	);
	private static final ScaledWidgetSprites ARROW_LEFT = new ScaledWidgetSprites(
			new WidgetSprites(
					Reference.modLoc("infuser/arrow_left"),
					Reference.modLoc("infuser/arrow_left_highlight")
			), 13, 13
	);

	private Button buttonInfuse;
	private Button buttonGuide;

	private Button buttonGuideLeft;
	private Button buttonGuideRight;
	private Button buttonGuideClose;

	private boolean guideShown = false;
	private int guidePage = 0;
	private int guideMaxPage = 0;
	private int selectedEntry = -1;
	private List<GuideEntry> guideEntries = new ArrayList<>();

	public InfuserScreen(InfuserMenu screenContainer, Inventory inv, Component titleIn) {
		super(screenContainer, inv, titleIn, 176, 208);

		this.inventory = inv;
	}

	@Override
	protected void init() {
		super.init();

		this.infuserProgress = new ProgressBar(TEXTURE, ProgressBar.ProgressBarDirection.DOWN_TO_UP, 2, 20,
				leftPos + 134, topPos + 93,
				176, 0);

		int btnSize = 13;

		int x = 123;
		int y = 16;

		buttonGuide = this.addRenderableWidget(new ImageButton(leftPos + x, topPos + y, btnSize, btnSize,
				GUIDE.sprites(), (button) -> {
			refreshGuideEntries();
			guidePage = 0;
			selectedEntry = -1;
			setGuideShown(true);
		}, Component.translatable("gui.forcecraft.infuser.button.guide")));

		x = 39;
		y = 101;

		buttonInfuse = this.addRenderableWidget(new ImageButton(leftPos + x, topPos + y, btnSize, btnSize,
				ARROW_RIGHT.sprites(), (button) -> {
			ItemStack bookStack = menu.getBlockEntity().getBookInSlot();
			if (bookStack.isEmpty()) {
				this.inventory.player.sendSystemMessage(Component.translatable("gui.forcecraft.infuser.nobook"));
			} else {
				assert this.minecraft.gameMode != null;
				this.minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0);
			}
		}, Component.empty()));

		// Guide buttons
		x = 140;
		y = 25;
		buttonGuideLeft = this.addWidget(new ImageButton(leftPos + x, topPos + y, btnSize, btnSize,
				ARROW_LEFT.sprites(), (button) -> {
			if (guidePage > 0) {
				guidePage--;
				selectedEntry = -1;
			}
		}, Component.empty()));
		buttonGuideLeft.setTooltip(Tooltip.create(Component.translatable("gui.forcecraft.infuser.button.left")));
		buttonGuideLeft.active = false;
		buttonGuideLeft.setVisible(false);

		x = 155;
		buttonGuideRight = this.addWidget(new ImageButton(leftPos + x, topPos + y, btnSize, btnSize,
				ARROW_RIGHT.sprites(), (button) -> {
			if (guidePage < guideMaxPage) {
				guidePage++;
				selectedEntry = -1;
			}
		}, Component.empty()));
		buttonGuideRight.setTooltip(Tooltip.create(Component.translatable("gui.forcecraft.infuser.button.right")));
		buttonGuideRight.active = false;
		buttonGuideRight.setVisible(false);

		x = 170;
		buttonGuideClose = this.addWidget(new ImageButton(leftPos + x, topPos + y, btnSize, btnSize,
				CLOSE_GUIDE.sprites(), (button) -> {
			setGuideShown(false);
		}, Component.empty()));
		buttonGuideClose.setTooltip(Tooltip.create(Component.translatable("gui.forcecraft.infuser.button.close_guide")));
		buttonGuideClose.active = false;
		buttonGuideClose.setVisible(false);

		setGuideShown(guideShown);
	}

	private void setGuideShown(boolean shown) {
		this.guideShown = shown;
		this.buttonGuideLeft.active = shown;
		this.buttonGuideLeft.setVisible(shown);
		this.buttonGuideRight.active = shown;
		this.buttonGuideRight.setVisible(shown);
		this.buttonGuideClose.active = shown;
		this.buttonGuideClose.setVisible(shown);
	}

	@Override
	protected void containerTick() {
		super.containerTick();

		boolean flag = getMenu().isValidRecipe();
		if (buttonInfuse.isVisible() != flag) {
			buttonInfuse.setVisible(flag);
		}

		boolean flag2 = !menu.getBlockEntity().getBookInSlot().isEmpty();
		if (buttonGuide.isVisible() != flag2) {
			buttonGuide.setVisible(flag2);
		}
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		if (guideShown) {
			graphics.blit(GuiPipeline.TEXTURED, INFO, this.leftPos - 20, this.topPos + 20, 0, 0, 207, 167, 256, 256);

			buttonGuideLeft.extractRenderState(graphics);
			buttonGuideRight.extractRenderState(graphics);
			buttonGuideClose.extractRenderState(graphics);

			for (int i = 0; i < ENTRIES_PER_PAGE; i++) {
				int offset = i * 23;
				graphics.blit(GuiPipeline.TEXTURED, INFO, this.leftPos - 7 + offset, this.topPos + 154, i == selectedEntry ? 45 : 13, 173, 22, 22, 256, 256);

				int index = guidePage * ENTRIES_PER_PAGE + i;
				if (index >= guideEntries.size()) continue;

				GuideEntry entry = guideEntries.get(index);
				if (entry.discovered()) {
					graphics.fakeItem(entry.stack(), this.leftPos - 4 + offset, this.topPos + 157);
				} else {
					extractSilhouette(graphics, entry.stack(), this.leftPos - 4 + offset, this.topPos + 157);
				}

				if (i == selectedEntry) {
					Component text = entry.discovered() ? entry.realText() : entry.vagueHint();
					graphics.textWithWordWrap(font, text, this.leftPos + 2, this.topPos + 48, 166, -1, false);
				}
			}

			Component header = Component.translatable("forcecraft.gui.infuser.guide.unknown");
			int selectedIndex = guidePage * ENTRIES_PER_PAGE + selectedEntry;
			if (selectedEntry >= 0 && selectedIndex < guideEntries.size() && guideEntries.get(selectedIndex).discovered()) {
				header = guideEntries.get(selectedIndex).header();
			}
			graphics.text(minecraft.font, header, this.leftPos, this.topPos + 28, ARGB.opaque(5592405), false);
		}
	}

	@Override
	protected void extractSlots(GuiGraphicsExtractor graphics) {
		if (guideShown) {
			graphics.extractWithoutMouse(() -> super.extractSlots(graphics));
		} else {
			super.extractSlots(graphics);
		}
		for (Slot slot : this.menu.slots) {
			if (slot instanceof InfuserMenu.UnlockableSlot unlockableSlot && unlockableSlot.isLocked()) {
				graphics.fill(this.leftPos + slot.x, this.topPos + slot.y, this.leftPos + slot.x + 16, this.topPos + slot.y + 16, ARGB.color(100, 0, 0, 0));
			}
		}
	}

	private void extractSilhouette(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y) {
		ItemStack copy = stack.copy();
		copy.set(ForceComponents.SILHOUETTE, true);
		graphics.fakeItem(copy, x, y);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		for (Button button : new Button[]{buttonGuide, buttonInfuse, buttonGuideLeft, buttonGuideRight, buttonGuideClose}) {
			if (button.isVisible() && button.active && button.isMouseOver(event.x(), event.y())
					&& button.mouseClicked(event, doubleClick)) {
				return true;
			}
		}

		if (guideShown) {
			for (int i = 0; i < ENTRIES_PER_PAGE; i++) {
				int offset = i * 23;
				int index = guidePage * ENTRIES_PER_PAGE + i;
				if (index < guideEntries.size()
						&& event.x() >= this.leftPos - 5 + offset && event.x() <= this.leftPos - 5 + offset + 16
						&& event.y() >= this.topPos + 157 && event.y() <= this.topPos + 157 + 16) {
					selectedEntry = i;
				}
			}
		}
		return super.mouseClicked(event, doubleClick);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		graphics.blit(GuiPipeline.TEXTURED, TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);

		this.extractFluidBar(graphics);
		this.extractEnergyBar(graphics);
		this.extractProgressBar(graphics);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor graphics) {
		int mouseX = graphics.mouseX();
		int mouseY = graphics.mouseY();
		InfuserBlockEntity blockEntity = menu.getBlockEntity();

		if (guideShown) {
			for (int i = 0; i < ENTRIES_PER_PAGE; i++) {
				int offset = i * 23;
				int index = guidePage * ENTRIES_PER_PAGE + i;
				if (index >= guideEntries.size()) continue;
				GuideEntry entry = guideEntries.get(index);
				if (mouseX >= this.leftPos - 5 + offset &&
						mouseX <= this.leftPos - 5 + offset + 16 &&
						mouseY >= this.topPos + 157 &&
						mouseY <= this.topPos + 157 + 16) {
					if (entry.discovered()) {
						graphics.setTooltipForNextFrame(font, entry.stack(), mouseX, mouseY);
					} else {
						graphics.setTooltipForNextFrame(font,
								Component.literal("????").withStyle(ChatFormatting.YELLOW), mouseX, mouseY);
					}
				}
			}
		} else {
			if (isHovering(123, 16, 12, 12, mouseX, mouseY)
					&& blockEntity.getItemHandler(null).getResource(InfuserBlockEntity.SLOT_GEM).isEmpty()) {
				List<Component> text = new ArrayList<>();
				text.add(Component.translatable("gui.forcecraft.infuser.help.tooltip")
						.withStyle(ChatFormatting.GRAY));
				graphics.setComponentTooltipForNextFrame(font, text, mouseX, mouseY);
			}

			if (isHovering(39, 101, 12, 12, mouseX, mouseY)) {
				List<Component> text = new ArrayList<>();
				if (getMenu().isWorkAllowed()) {
					if (!getMenu().isValidRecipe()) {
						text.add(Component.translatable("gui.forcecraft.infuser.missing.recipe")
								.withStyle(ChatFormatting.RED));
					} else {
						text.add(Component.translatable("gui.forcecraft.infuser.start.tooltip")
								.withStyle(ChatFormatting.GRAY));
					}
				} else {
					boolean modifiersEmpty = blockEntity.areAllModifiersEmpty();
					if (!modifiersEmpty && menu.getEnergyStored() < blockEntity.getEnergyCostPer()) {
						text.add(Component.translatable("gui.forcecraft.infuser.missing.rf.tooltip")
								.withStyle(ChatFormatting.RED));
					} else {
						text.add(Component.translatable("gui.forcecraft.infuser.missing.tooltip")
								.withStyle(ChatFormatting.RED));
					}
				}
				graphics.setComponentTooltipForNextFrame(font, text, mouseX, mouseY);
			}

			if (isHovering(156, 8, 12, 112, mouseX, mouseY)) {
				List<Component> text = new ArrayList<>();
				MutableComponent tt = Component.literal(menu.getEnergyStored() + " RF")
						.withStyle(ChatFormatting.GOLD);
				text.add(tt);
				graphics.setComponentTooltipForNextFrame(font, text, mouseX, mouseY);
			}

			if (isHovering(10, 41, 15, 82, mouseX, mouseY)) {
				List<Component> text = new ArrayList<>();
				if (blockEntity.getFluidResource().isEmpty()) {
					text.add(Component.translatable("gui.forcecraft.infuser.empty.tooltip"));
				} else {
					text.add(Component.translatable("fluid.forcecraft.fluid_force_source"));

					text.add(Component.literal(blockEntity.getFluidAmount() + " mb")
							.withStyle(ChatFormatting.YELLOW));
				}

				graphics.setComponentTooltipForNextFrame(font, text, mouseX, mouseY);
			}
		}
	}

	private void extractFluidBar(GuiGraphicsExtractor graphics) {
		InfuserBlockEntity be = menu.getBlockEntity();
		if (be == null || be.getFluidAmount() <= 0 || be.getFluidResource().isEmpty()) {
			return;
		}
		FluidStack fluidStack = be.getFluidResource().toStack(be.getFluidAmount());
		float tankPercentage = RenderHelper.getTankPercentage(be.getFluidAmount(), 50000);
		RenderHelper.extractFluidTankInGUI(graphics, fluidStack, leftPos + 8, topPos + 41, tankPercentage, 82);

		graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos + 8, topPos + 41, 188, 26, 16, 82, 256, 256);
	}

	private void extractEnergyBar(GuiGraphicsExtractor guiGraphics) {
		if (menu.getBlockEntity() == null || menu.getBlockEntity().getEnergyCapacity() <= 0) {
			return;
		}

		float energy = getMenu().getBlockEntity().getEnergyStored();
		float capacity = menu.getBlockEntity().getEnergyCapacity();
		float pct = Math.min(energy / capacity, 1.0F);

		final int height = 107;
		int width = 12;
		int filled = (int) (height * pct);
		int offset = height - filled;

		if (filled > 0) {
			guiGraphics.blit(GuiPipeline.TEXTURED, ENERGY, leftPos + 156, topPos + 13 + offset,
					0, offset,
					width, filled,
					width, filled, 256, 256);
		}
	}

	private void extractProgressBar(GuiGraphicsExtractor guiGraphics) {
		InfuserBlockEntity tile = menu.getBlockEntity();
		if (tile.canWork) {
			this.infuserProgress.setMin(tile.processTime).setMax(tile.maxProcessTime);
			this.infuserProgress.draw(guiGraphics);
		}
	}

	private void refreshGuideEntries() {
		guideEntries.clear();
		guideEntries.addAll(GuideEntry.buildEntries(menu.getBlockEntity().getBook(),
				SlotDisplayContext.fromLevel(minecraft.level)));
		guideMaxPage = Math.max(0, (int) Math.ceil((double) guideEntries.size() / ENTRIES_PER_PAGE) - 1);
		guidePage = Math.min(guidePage, guideMaxPage);
		selectedEntry = -1;
	}
}
