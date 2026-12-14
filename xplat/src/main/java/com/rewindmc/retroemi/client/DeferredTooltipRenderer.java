package com.rewindmc.retroemi.client;

import java.util.List;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderHelper;
import shim.com.mojang.blaze3d.systems.RenderSystem;
import shim.net.minecraft.client.gui.DrawContext;
import shim.net.minecraft.client.gui.tooltip.HoveredTooltipPositioner;
import shim.net.minecraft.client.gui.tooltip.TooltipComponent;

public class DeferredTooltipRenderer {
	private static FontRenderer font;
	private static List<TooltipComponent> components;
	private static int x, y;

	public static void draw(FontRenderer textRenderer, List<TooltipComponent> tooltip, int mouseX, int mouseY) {
		font = textRenderer;
		components = tooltip;
		x = mouseX;
		y = mouseY;
	}

	public static void render() {
		if (components == null) {
			return;
		}
		FontRenderer textRenderer = font;
		List<TooltipComponent> tooltip = components;
		int mouseX = x;
		int mouseY = y;
		font = null;
		components = null;
		RenderHelper.disableStandardItemLighting();
		RenderSystem.disableLighting();
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
		DrawContext.INSTANCE.drawTooltip(textRenderer, tooltip, mouseX, mouseY, HoveredTooltipPositioner.INSTANCE);
	}
}
