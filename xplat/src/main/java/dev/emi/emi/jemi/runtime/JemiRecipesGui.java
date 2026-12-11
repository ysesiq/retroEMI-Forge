package dev.emi.emi.jemi.runtime;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.jemi.JemiPlugin;
import dev.emi.emi.jemi.JemiUtil;
import dev.emi.emi.screen.RecipeScreen;
import mezz.jei.api.IRecipesGui;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import shim.mezz.jei.api.ingredients.ITypedIngredient;

public class JemiRecipesGui implements IRecipesGui {

	@Override
	public <V> void show(IFocus<V> focus) {
		EmiStack stack = JemiUtil.getStack(focus.getValue());
		if (!stack.isEmpty()) {
			if (focus.getMode() == IFocus.Mode.OUTPUT) {
				EmiApi.displayRecipes(stack);
			} else {
				EmiApi.displayUses(stack);
			}
		}
	}

	@Override
	public void showCategories(List<String> recipeTypes) {
		for (Map.Entry<EmiRecipeCategory, IRecipeCategory<?>> entry : JemiPlugin.CATEGORY_MAP.entrySet()) {
			if (recipeTypes.contains(entry.getValue().getUid())) {
				EmiApi.displayRecipeCategory(entry.getKey());
			}
		}
	}

//	@Override
//	public <T> void showRecipes(IRecipeCategory<T> recipeCategory, List<T> recipes, List<IFocus<?>> focuses) {
//		showTypes(List.of(recipeCategory.getRecipeType()));
//	}

	@Override
	public Object getIngredientUnderMouse() {
		if (Minecraft.getMinecraft().currentScreen instanceof RecipeScreen screen) {
			EmiIngredient stack = screen.getHoveredStack();
			if (!stack.isEmpty()) {
				return JemiUtil.getTyped(stack.getEmiStacks().get(0)).map(ITypedIngredient::ingredient).orElse(null);
			}
		}
		return null;
	}

	//@Override
	public Optional<GuiScreen> getParentScreen() {
		return Optional.empty();
	}
}
