package dev.emi.emi.jemi.runtime;

import mezz.jei.api.IBookmarkOverlay;
import mezz.jei.api.IItemListOverlay;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.api.IIngredientListOverlay;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.IRecipesGui;

public class JemiRuntime implements IJeiRuntime {
	private final IJeiRuntime delegate;

	public JemiRuntime(IJeiRuntime delegate) {
		this.delegate = delegate;
	}

	@Override
	public IRecipeRegistry getRecipeRegistry() {
		return delegate.getRecipeRegistry();
	}

	@Override
	public IRecipesGui getRecipesGui() {
		return new JemiRecipesGui();
	}

	@Override
	public IIngredientFilter getIngredientFilter() {
		return new JemiIngredientFilter();
	}

	@Override
	public IIngredientListOverlay getIngredientListOverlay() {
		return new JemiIngredientListOverlay();
	}

	@Override
	public IBookmarkOverlay getBookmarkOverlay() {
		return new JemiBookmarkOverlay();
	}

	@Override
	public IItemListOverlay getItemListOverlay() {
		return delegate.getItemListOverlay();
	}
}
