package dev.emi.emi.jemi.impl;

import java.util.List;
import java.util.Map;

import com.google.common.collect.Lists;

import dev.emi.emi.jemi.JemiUtil;
import mezz.jei.api.gui.IGuiIngredient;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.gui.ingredients.GuiIngredient;
import shim.mezz.jei.api.recipe.RecipeIngredientRole;

public class JemiRecipeLayoutSlots {

	public static List<JemiRecipeSlotBuilder> create(IRecipeLayoutDrawable layout) {
		List<JemiRecipeSlotBuilder> slots = Lists.newArrayList();
		addSlots(slots, layout, VanillaTypes.ITEM);
		addSlots(slots, layout, JemiUtil.getFluidType());
		return slots;
	}

	private static <T> void addSlots(List<JemiRecipeSlotBuilder> slots, IRecipeLayoutDrawable layout, IIngredientType<T> type) {
		IGuiIngredientGroup<T> group = layout.getIngredientsGroup(type);
		for (Map.Entry<Integer, ? extends IGuiIngredient<T>> entry : group.getGuiIngredients().entrySet()) {
			if (!(entry.getValue() instanceof GuiIngredient<?> ingredient)) {
				continue;
			}
			RecipeIngredientRole role = ingredient.isInput() ? RecipeIngredientRole.INPUT : RecipeIngredientRole.OUTPUT;
			JemiRecipeSlotBuilder builder = new JemiRecipeSlotBuilder(role, ingredient.getRect().x, ingredient.getRect().y);
			builder.slotIndex = entry.getKey();
			builder.ingredientType = type;
			slots.add(builder);
		}
	}
}
