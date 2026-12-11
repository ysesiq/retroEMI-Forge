package dev.emi.emi.mixin.jei;

import java.awt.Rectangle;
import java.util.Set;

import dev.emi.emi.config.EmiConfig;
import dev.emi.emi.config.JemiMode;
import dev.emi.emi.mixin.jei.accessor.GuiIconToggleButtonAccessor;
import dev.emi.emi.screen.EmiScreenManager;
import dev.emi.emi.screen.RecipeScreen;
import mezz.jei.gui.elements.GuiIconButton;
import mezz.jei.gui.elements.GuiIconToggleButton;
import mezz.jei.gui.overlay.bookmarks.BookmarkOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BookmarkOverlay.class, remap = false)
public class BookmarkOverlayMixin {
	@Shadow @Final private GuiIconToggleButton bookmarkButton;

	@Inject(method = "updateBounds(Ljava/util/Set;)Z", at = @At("TAIL"))
	private void repositionBookmarkButton(Set<Rectangle> guiExclusionAreas, CallbackInfoReturnable<Boolean> cir) {
		GuiIconButton button = ((GuiIconToggleButtonAccessor) this.bookmarkButton).getInternalButton();
		if (EmiConfig.enabled && EmiConfig.jemiMode == JemiMode.COEXIST) {
			button.width = 0;
			button.height = 0;
			return;
		}
		GuiScreen current = Minecraft.getMinecraft().currentScreen;
		if (!(current instanceof GuiContainer) && !(current instanceof RecipeScreen)) return;
		if (!EmiScreenManager.emi.visible) return;
		button.x = EmiScreenManager.emi.x + button.width + 2;
		button.y = EmiScreenManager.emi.y;
	}
}
