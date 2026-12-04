package net.bigchickenlibrary.core;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.command.BigChickenClientCommandRegistry;
import net.bigchickenlibrary.core.keybind.BigChickenKeybindManager;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.gui.GuiScreenRegistry;
import net.bigchickenlibrary.modules.gui.command.GuiCommand;
import net.bigchickenlibrary.modules.modtoggle.ModToggleScreen;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public final class BigChickenLibraryClient implements ClientModInitializer {

    private static BigChickenLibraryClient instance;
    private BigChickenKeybindManager keybindManager;

    public static BigChickenLibraryClient getInstance() {
        return instance;
    }

    @Override
    public void onInitializeClient() {
        instance = this;
        BigChickenLogger.info("Initializing BigChicken Library client");

        this.keybindManager = BigChickenKeybindManager.getOrCreate();
        this.keybindManager.registerDefaults();

        BigChickenClientCommandRegistry.registerCommands();
        GuiCommand.register();

        GuiScreenRegistry.register(Identifier.of("bigchickenlibrary", "bigchicken_gui_modtoggle"), ModToggleScreen::new);

        this.keybindManager.register("key.bigchickenlibrary.modtoggle", -1,
                Identifier.of("bigchickenlibrary", "general"),
                () -> GuiScreenRegistry.open(Identifier.of("bigchickenlibrary", "bigchicken_gui_modtoggle")));

        BigChicken.modToggle.applyConfig();

        BigChickenLogger.info("BigChicken Library client initialized");
    }

    public BigChickenKeybindManager getKeybindManager() {
        return keybindManager;
    }
}
