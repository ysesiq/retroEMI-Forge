package dev.emi.emi.mixin.jei.accessor;

import mezz.jei.input.IShowsRecipeFocuses;
import mezz.jei.input.InputHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(value = InputHandler.class, remap = false)
public interface InputHandlerAccessor {

	@Accessor("showsRecipeFocuses")
	List<IShowsRecipeFocuses> getShowsRecipeFocuses();
}
