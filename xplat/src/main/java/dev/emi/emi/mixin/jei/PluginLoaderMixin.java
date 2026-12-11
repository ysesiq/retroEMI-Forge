package dev.emi.emi.mixin.jei;

import dev.emi.emi.config.EmiConfig;
import dev.emi.emi.config.JemiMode;
import dev.emi.emi.jemi.runtime.JemiRuntime;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.load.PluginLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = PluginLoader.class, remap = false)
public class PluginLoaderMixin {

	@ModifyVariable(method = "sendRuntime", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private static IJeiRuntime wrapRuntime(IJeiRuntime runtime) {
		if (EmiConfig.jemiMode == JemiMode.OVERRIDE) {
			return new JemiRuntime(runtime);
		}
		return runtime;
	}
}
