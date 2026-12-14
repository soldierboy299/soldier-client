package com.soldier.client.module.impl;

import com.soldier.client.module.Category;
import com.soldier.client.module.Module;

public class FullbrightModule extends Module {
    private double oldGamma = 1.0;

    public FullbrightModule() {
        super("Fullbright", "Increases brightness to maximum", Category.VISUALS);
    }

    @Override
    public void onEnable() {
        if (mc.options != null) {
            oldGamma = mc.options.getGamma().getValue();
            mc.options.getGamma().setValue(16.0);
        }
    }

    @Override
    public void onDisable() {
        if (mc.options != null) {
            mc.options.getGamma().setValue(oldGamma);
        }
    }
}
