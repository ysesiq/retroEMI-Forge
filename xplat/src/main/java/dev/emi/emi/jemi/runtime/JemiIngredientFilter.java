package dev.emi.emi.jemi.runtime;

import java.util.Objects;

import com.google.common.collect.ImmutableList;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.jemi.JemiUtil;
import dev.emi.emi.screen.EmiScreenManager;
import dev.emi.emi.screen.EmiScreenManager.SidebarPanel;
import mezz.jei.api.IIngredientFilter;
import shim.mezz.jei.api.ingredients.ITypedIngredient;

public class JemiIngredientFilter implements IIngredientFilter {

	@Override
	public void setFilterText(String filterText) {
		EmiApi.setSearchText(filterText);
	}

	@Override
	public String getFilterText() {
		return EmiApi.getSearchText();
	}

	@Override
	public ImmutableList<Object> getFilteredIngredients() {
		SidebarPanel search = EmiScreenManager.getSearchPanel();
		if (search == null || search.space == null) {
			return ImmutableList.of();
		}
		return search.space.getStacks().stream()
			.map(i -> JemiUtil.getTyped(i.getEmiStacks().get(0))
			.map(ITypedIngredient::ingredient).orElse(null))
			.filter(Objects::nonNull)
			.collect(ImmutableList.toImmutableList());
	}
}
