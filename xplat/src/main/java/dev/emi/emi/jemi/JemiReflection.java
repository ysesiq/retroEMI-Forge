package dev.emi.emi.jemi;

import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.ISubtypeRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

import java.lang.reflect.Field;

/*
 * Using reflection to resolve the differences between HadEnoughItems and JustEnoughItems
 */
public class JemiReflection {

	static boolean hasFluidSubtype(ISubtypeRegistry subtypeRegistry, FluidStack stack) {
		try {
			return (Boolean) ObfuscationReflectionHelper.findMethod(subtypeRegistry.getClass(), "hasSubtypeInterpreter", boolean.class, FluidStack.class).invoke(subtypeRegistry, stack);
		} catch (Exception ignored) {
		}
		return false;
	}

	static String getFluidSubtype(ISubtypeRegistry subtypeRegistry, FluidStack stack) {
		try {
			return (String) ObfuscationReflectionHelper.findMethod(subtypeRegistry.getClass(), "getSubtypeInfo", String.class, FluidStack.class).invoke(subtypeRegistry, stack);
		} catch (Exception ignored) {
		}
		return null;
	}

	public static Object getConfigButtonRaw(IJeiRuntime runtime) {
		try {
			Field field = ObfuscationReflectionHelper.findField(runtime.getIngredientListOverlay().getClass(), "configButton");
			field.setAccessible(true);
			return field.get(runtime.getIngredientListOverlay());
		} catch (Throwable ignored) {
			return null;
		}
	}
}
