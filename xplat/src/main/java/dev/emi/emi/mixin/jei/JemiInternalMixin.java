package dev.emi.emi.mixin.jei;

import dev.emi.emi.config.EmiConfig;
import dev.emi.emi.config.JemiMode;
import mezz.jei.Internal;
import mezz.jei.gui.GuiEventHandler;
import mezz.jei.input.InputHandler;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Internal.class, remap = false)
public class JemiInternalMixin {

	@Inject(method = "setGuiEventHandler", at = @At("TAIL"))
	private static void unregisterGuiEventHandler(GuiEventHandler guiEventHandler, CallbackInfo ci) {
		if (EmiConfig.jemiMode == JemiMode.OVERRIDE) {
			MinecraftForge.EVENT_BUS.unregister(guiEventHandler);
		}
	}

	@Inject(method = "setInputHandler", at = @At("TAIL"))
	private static void unregisterInputHandler(InputHandler inputHandler, CallbackInfo ci) {
		if (EmiConfig.jemiMode == JemiMode.OVERRIDE) {
			MinecraftForge.EVENT_BUS.unregister(inputHandler);
		}
	}
}
