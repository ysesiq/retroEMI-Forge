package dev.emi.emi.jemi.runtime;

import dev.emi.emi.api.stack.EmiStackInteraction;
import dev.emi.emi.config.SidebarType;
import dev.emi.emi.jemi.JemiUtil;
import dev.emi.emi.screen.EmiScreenManager;
import mezz.jei.api.IBookmarkOverlay;
import shim.mezz.jei.api.ingredients.ITypedIngredient;

public class JemiBookmarkOverlay implements IBookmarkOverlay {

	@Override
	public Object getIngredientUnderMouse() {
		EmiStackInteraction stack = EmiScreenManager.getHoveredStack(EmiScreenManager.lastMouseX, EmiScreenManager.lastMouseY, false);
		if (stack instanceof EmiScreenManager.SidebarEmiStackInteraction sesi && sesi.getType() == SidebarType.FAVORITES && sesi.getStack().getEmiStacks().size() == 1) {
			return JemiUtil.getTyped(stack.getStack().getEmiStacks().get(0)).map(ITypedIngredient::ingredient).orElse(null);
		}
		return null;
	}

//	@Override
//	public <T> @Nullable T getIngredientUnderMouse(IIngredientType<T> ingredientType) {
//		Optional<ITypedIngredient<?>> opt = getIngredientUnderMouse();
//		if (opt.isPresent()) {
//			return opt.get().getIngredient(ingredientType).orElseGet(() -> null);
//		}
//		return null;
//	}
}
