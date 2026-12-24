package com.mrbysco.forcecraft.item;

import com.mrbysco.forcecraft.Reference;
import com.mrbysco.forcecraft.registry.ForceComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;

import java.util.function.Consumer;

public class ForceBookItem extends Item {
	public ForceBookItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (level.isClientSide()) {
			if (ModList.get().isLoaded("patchouli")) {
				vazkii.patchouli.api.PatchouliAPI.get().openBookGUI(Reference.modLoc("book_of_mudora"));
			} else {
				player.sendSystemMessage(Component.translatable("forcecraft.book_of_mudora.disabled").withStyle(ChatFormatting.RED));
			}
		}
		return super.use(level, player, hand);
	}

	@Override
	public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
		if (!ModList.get().isLoaded("patchouli")) {
			builder.accept(Component.translatable("forcecraft.book_of_mudora.disabled"));
		}
	}
}
