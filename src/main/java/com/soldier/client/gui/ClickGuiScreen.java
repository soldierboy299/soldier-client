package com.soldier.client.gui;

import com.soldier.client.SoldierClient;
import com.soldier.client.module.Category;
import com.soldier.client.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.List;

public class ClickGuiScreen extends Screen {
    private Category selectedCategory = Category.VISUALS;

    public ClickGuiScreen() {
        super(Text.literal("Client GUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int panelW = 460;
        int panelH = 280;
        int x = (this.width - panelW) / 2;
        int y = (this.height - panelH) / 2;

        context.fill(x, y, x + panelW, y + panelH, 0xCC111318);
        context.fill(x, y, x + 115, y + panelH, 0xEE0B0D11);
        context.drawTextWithShadow(this.textRenderer, "SOLDIER CLIENT", x + 14, y + 14, 0xFF7AA2F7);

        int catY = y + 42;
        for (Category cat : Category.values()) {
            boolean active = (cat == selectedCategory);
            if (active) {
                context.fill(x + 8, catY - 4, x + 107, catY + 14, 0x337AA2F7);
            }
            context.drawTextWithShadow(this.textRenderer, cat.name, x + 16, catY, active ? 0xFFFFFFFF : 0xFF8892A4);
            catY += 24;
        }

        List<Module> mods = SoldierClient.INSTANCE.moduleManager.getModulesByCategory(selectedCategory);
        int modX = x + 130;
        int modY = y + 20;
        for (Module mod : mods) {
            int cardW = 150;
            int cardH = 44;
            int borderColor = mod.isEnabled() ? 0xFF7AA2F7 : 0xFF252A36;

            context.fill(modX, modY, modX + cardW, modY + cardH, 0xCC181B23);
            context.drawBorder(modX, modY, cardW, cardH, borderColor);
            context.drawTextWithShadow(this.textRenderer, mod.getName(), modX + 8, modY + 8, 0xFFFFFFFF);
            context.drawTextWithShadow(this.textRenderer, mod.isEnabled() ? "ON" : "OFF", modX + 8, modY + 24,
                    mod.isEnabled() ? 0xFF73DACA : 0xFF6B7280);

            modX += cardW + 12;
            if (modX + cardW > x + panelW - 10) {
                modX = x + 130;
                modY += cardH + 12;
            }
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelW = 460;
        int panelH = 280;
        int x = (this.width - panelW) / 2;
        int y = (this.height - panelH) / 2;

        int catY = y + 42;
        for (Category cat : Category.values()) {
            if (mouseX >= x + 8 && mouseX <= x + 107 && mouseY >= catY - 4 && mouseY <= catY + 14) {
                selectedCategory = cat;
                return true;
            }
            catY += 24;
        }

        List<Module> mods = SoldierClient.INSTANCE.moduleManager.getModulesByCategory(selectedCategory);
        int modX = x + 130;
        int modY = y + 20;
        for (Module mod : mods) {
            int cardW = 150;
            int cardH = 44;
            if (mouseX >= modX && mouseX <= modX + cardW && mouseY >= modY && mouseY <= modY + cardH) {
                mod.toggle();
                return true;
            }
            modX += cardW + 12;
            if (modX + cardW > x + panelW - 10) {
                modX = x + 130;
                modY += cardH + 12;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
