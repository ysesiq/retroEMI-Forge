package dev.emi.emi.config;

import dev.emi.emi.EmiPort;
import shim.net.minecraft.text.Text;

public enum JemiMode implements ConfigEnum {
	OVERRIDE("override"),
	COEXIST("coexist")
	;

	private final String name;

	JemiMode(String name) {
		this.name = name;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public Text getText() {
		return EmiPort.translatable("emi.jemi_mode." + name);
	}
}
