package dev.emi.emi.mixin;

import java.util.List;
import java.util.stream.Collectors;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.client.config.GuiUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.rewindmc.retroemi.client.DeferredTooltipRenderer;
import shim.net.minecraft.client.gui.tooltip.TextTooltipComponent;
import shim.net.minecraft.client.gui.tooltip.TooltipComponent;

@Mixin(value = GuiUtils.class, remap = false)
public class GuiUtilsMixin {

	@Inject(method = "drawHoveringText(Lnet/minecraft/item/ItemStack;Ljava/util/List;IIIIILnet/minecraft/client/gui/FontRenderer;)V", at = @At("HEAD"), cancellable = true)
	private static void deferTooltip(ItemStack stack, List<String> textLines, int mouseX, int mouseY, int screenWidth, int screenHeight, int maxTextWidth, FontRenderer font, CallbackInfo ci) {
		if (textLines.isEmpty()) {
			return;
		}
		List<TooltipComponent> components = textLines.stream().map(TextTooltipComponent::new).collect(Collectors.toList());
		DeferredTooltipRenderer.draw(font, components, mouseX, mouseY);
		ci.cancel();
	}
}
