package dev.emi.emi.mixin.jei.accessor;

import mezz.jei.Internal;
import mezz.jei.input.InputHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Internal.class, remap = false)
public interface InternalAccessor {

	@Accessor("inputHandler")
	static InputHandler getInputHandler() {
		throw new AssertionError();
	}
}
