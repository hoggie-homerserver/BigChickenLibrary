package net.bigchickenlibrary.modules.modtoggle;

import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.modules.gui.ContainerScreen;
import net.bigchickenlibrary.modules.gui.VanillaBackground;
import net.bigchickenlibrary.modules.gui.components.Button;
import net.bigchickenlibrary.modules.gui.components.Label;
import net.bigchickenlibrary.modules.gui.components.ScrollPanel;
import net.bigchickenlibrary.modules.gui.components.Toggle;
import net.minecraft.text.Text;

import java.util.List;

public class ModToggleScreen extends ContainerScreen {

    public ModToggleScreen() {
        super(Text.literal("Mod Toggle"), VanillaBackground.GENERIC_54_W, VanillaBackground.GENERIC_54_H);
        setBgSize(Math.max(VanillaBackground.GENERIC_54_W, 260), Math.max(VanillaBackground.GENERIC_54_H, 230));
    }

    @Override
    public void init() {
        super.init();
        children.clear();

        List<ModToggleAPI.ModEntry> entries = BigChicken.modToggle.getAllToggles();

        int configDisabled = BigChicken.modToggle.getConfig().getDisabledMods().size();
        Label header = new Label(containerX + 8, containerY + 18,
                "§lMods (" + entries.size() + " found)  §7|  " + configDisabled + " disabled via config");
        header.setTextColor(0xFF88CCFF);
        add(header);

        int panelX = containerX + 7;
        int panelY = containerY + 30;
        int panelW = bgWidth - 14;
        int panelH = bgHeight - 68;

        ScrollPanel scroll = new ScrollPanel(panelX, panelY, panelW, panelH);
        scroll.setBackgroundColor(0x00000000);

        int sy = panelY + 4;
        for (ModToggleAPI.ModEntry mod : entries) {
            String label = mod.displayName();
            if (!mod.displayName().equals(mod.modId())) {
                label = mod.displayName() + " §7(" + mod.modId() + ")";
            }

            String status = mod.enabled() ? "§aON" : "§cOFF";
            Label statusLabel = new Label(panelX + panelW - 50, sy, status);
            statusLabel.setTextColor(mod.enabled() ? 0xFF40AA40 : 0xFFAA4040);
            scroll.add(statusLabel);

            Toggle toggle = new Toggle(panelX + 8, sy, label, mod.enabled(), val -> {
                BigChicken.modToggle.setEnabled(mod.modId(), val);
            });
            toggle.setLabelColor(0xFFE0E0E0);
            toggle.setTrackOnColor(0xFF40AA40);
            scroll.add(toggle);

            sy += 24;
        }

        if (entries.isEmpty()) {
            scroll.add(new Label(panelX + 8, panelY + 8, "§7No mods found in mods folder"));
        }

        scroll.recalcContentHeight();
        add(scroll);

        int btnW = 90;
        int gap = 8;
        int totalW = btnW * 2 + gap;
        int btnX = containerX + (bgWidth - totalW) / 2;
        int btnY = containerY + bgHeight - 22;

        add(new Button(btnX, btnY, btnW, 18, "Reload Config", b -> {
            BigChicken.modToggle.reloadFromConfig();
            init();
        }));
        add(new Button(btnX + btnW + gap, btnY, btnW, 18, "Close", b -> close()));
    }
}
