package com.soldier.client;

import com.soldier.client.gui.ClickGuiScreen;
import com.soldier.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SoldierClient implements ClientModInitializer {
    public static SoldierClient INSTANCE;
    public ModuleManager moduleManager;
    private KeyBinding guiKey;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;
        moduleManager = new ModuleManager();

        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.soldierclient.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.soldierclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            moduleManager.onTick();

            while (guiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });
    }
}
