package net.bigchickenlibrary.modules.gui;

import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class GuiScreenRegistry {

    private static final Map<Identifier, Supplier<BigChickenScreen>> screens = new ConcurrentHashMap<>();

    private GuiScreenRegistry() {
    }

    public static void register(Identifier id, Supplier<BigChickenScreen> factory) {
        screens.put(id, factory);
        BigChickenLogger.debug("Registered GUI screen: {}", id);
    }

    public static void register(String id, Supplier<BigChickenScreen> factory) {
        register(Identifier.of(id), factory);
    }

    public static BigChickenScreen open(Identifier id) {
        Supplier<BigChickenScreen> factory = screens.get(id);
        if (factory == null) {
            BigChickenLogger.warn("No GUI screen registered for: {}", id);
            return null;
        }
        BigChickenScreen screen = factory.get();
        BigChickenScreen.open(screen);
        return screen;
    }

    public static BigChickenScreen open(String id) {
        return open(Identifier.of(id));
    }

    public static boolean isRegistered(Identifier id) {
        return screens.containsKey(id);
    }
}
