package net.bigchickenlibrary.examples.gui;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.animation.AnimationSystem;
import net.bigchickenlibrary.core.animation.Easing;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.core.theme.ThemeManager;

/**
 * Example mod demonstrating the BigChicken Library GUI/HUD/Theme/Animation Framework.
 */
public final class GuiExampleMod implements ModInitializer {

    @Override
    public void onInitialize() {
        BigChickenLogger.info("GUI Example Mod initialized");

        // Example: Theme system
        ThemeManager themes = ThemeManager.getInstance();
        BigChickenLogger.info("Current theme: {}", themes.getCurrentTheme().getDisplayName());

        // Example: Switch theme
        themes.setTheme("light");
        BigChickenLogger.info("Theme switched to: {}", themes.getCurrentTheme().getDisplayName());
        int primaryColor = themes.getColor("primary");
        BigChickenLogger.info("Primary color: {}", primaryColor);

        // Example: Animation system
        AnimationSystem animSystem = new AnimationSystem();
        animSystem.animate("slide", 0.0, 100.0, 20, Easing.EASE_OUT_BOUNCE)
                .onUpdate(value -> BigChickenLogger.debug("Animation value: {}", value))
                .onFinish(() -> BigChickenLogger.info("Animation complete!"));

        // Example: Notifications
        BigChicken.notifications.info("BigChicken GUI Framework active");
        BigChicken.notifications.actionBar("GUI Example Loaded");

        // Example: HUD Elements
        BigChicken.hud.setVisible(true);
        BigChickenLogger.info("HUD elements: {}", BigChicken.hud.getElementCount());

        // Example: Render API
        int width = BigChicken.render.getWindowWidth();
        int height = BigChicken.render.getWindowHeight();
        BigChickenLogger.info("Screen: {}x{}", width, height);

        BigChicken.notifications.success("GUI Example Mod loaded");
    }
}
