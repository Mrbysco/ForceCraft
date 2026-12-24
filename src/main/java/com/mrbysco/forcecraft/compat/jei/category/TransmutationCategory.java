package com.mrbysco.forcecraft.compat.jei.category;

import com.mrbysco.forcecraft.recipe.TransmutationRecipe;
import com.mrbysco.forcecraft.registry.ForceRegistry;
import mezz.jei.api.recipe.category.extensions.vanilla.crafting.ICraftingCategoryExtension;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplay;

import java.util.List;

public class TransmutationCategory implements ICraftingCategoryExtension<TransmutationRecipe> {

	@Override
	public List<SlotDisplay> getIngredients(RecipeHolder<TransmutationRecipe> recipeHolder) {
		ItemStack rod = new ItemStack(ForceRegistry.FORCE_ROD.asItem());

		return recipeHolder.value().getIngredients().stream()
				.map(ingredient -> ingredient.test(rod)
						? new SlotDisplay.ItemStackSlotDisplay(new ItemStackTemplate(ForceRegistry.FORCE_ROD.asItem(), 1))
						: ingredient.display())
				.toList();
	}
}
