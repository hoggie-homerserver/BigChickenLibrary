package net.bigchickenlibrary.api;

import net.bigchickenlibrary.core.BigChickenLibraryMod;
import net.bigchickenlibrary.core.config.BigChickenConfig;
import net.bigchickenlibrary.core.scheduler.BigChickenScheduler;
import net.bigchickenlibrary.core.event.BigChickenEventBus;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.block.BlockAPI;
import net.bigchickenlibrary.modules.bridge.BridgeAPI;
import net.bigchickenlibrary.modules.combat.CombatAPI;
import net.bigchickenlibrary.modules.gui.GuiAPI;
import net.bigchickenlibrary.modules.hud.HudAPI;
import net.bigchickenlibrary.modules.inventory.InventoryAPI;
import net.bigchickenlibrary.modules.item.ItemAPI;
import net.bigchickenlibrary.modules.notification.NotificationAPI;
import net.bigchickenlibrary.modules.pathfinder.PathfinderAPI;
import net.bigchickenlibrary.modules.player.PlayerAPI;
import net.bigchickenlibrary.modules.render.RenderAPI;
import net.bigchickenlibrary.modules.rotation.RotationAPI;
import net.bigchickenlibrary.modules.world.WorldAPI;
import net.bigchickenlibrary.modules.pvp.PvPAPI;
import net.bigchickenlibrary.modules.practice.PracticeAPI;
import net.bigchickenlibrary.modules.bedwars.BedwarsAPI;
import net.bigchickenlibrary.modules.rpg.RpgAPI;
import net.bigchickenlibrary.modules.bot.BotAPI;
import net.bigchickenlibrary.modules.storage.StorageAPI;
import net.bigchickenlibrary.modules.developer.DeveloperAPI;
import net.bigchickenlibrary.modules.modtoggle.ModToggleAPI;

/**
 * Central API entry point for BigChicken Library.
 *
 * <p>All framework subsystems are accessible through this class,
 * providing a unified, discoverable API surface.
 *
 * <p>Usage example:
 * <pre>{@code
 * BigChicken.gui.open(screen);
 * BigChicken.notifications.info("Enabled");
 * BigChicken.combat.attack(target);
 * BigChicken.inventory.findSword();
 * BigChicken.world.placeBlock(pos);
 * BigChicken.rotation.lookAt(entity);
 * BigChicken.pathfinder.walkTo(pos);
 * BigChicken.config.save();
 * BigChicken.scheduler.runLater(() -> {}, 20);
 * }</pre>
 */
public final class BigChicken {

    private static BigChicken instance;
    private static boolean initialized;

    // API Subsystems
    /** GUI management API */
    public static final GuiAPI gui = new GuiAPI();
    /** Combat-related utilities */
    public static final CombatAPI combat = new CombatAPI();
    /** Inventory management */
    public static final InventoryAPI inventory = new InventoryAPI();
    /** Player-related operations */
    public static final PlayerAPI player = new PlayerAPI();
    /** World interaction utilities */
    public static final WorldAPI world = new WorldAPI();
    /** Block registration and helpers */
    public static final BlockAPI blocks = new BlockAPI();
    /** Item registration and helpers */
    public static final ItemAPI items = new ItemAPI();
    /** Rendering utilities */
    public static final RenderAPI render = new RenderAPI();
    /** Notification display system */
    public static final NotificationAPI notifications = new NotificationAPI();
    /** Entity rotation utilities */
    public static final RotationAPI rotation = new RotationAPI();
    /** Pathfinding and navigation */
    public static final PathfinderAPI pathfinder = new PathfinderAPI();
    /** Bridging utilities */
    public static final BridgeAPI bridge = new BridgeAPI();
    /** PvP framework */
    public static final PvPAPI pvp = new PvPAPI();
    /** HUD rendering framework */
    public static final HudAPI hud = new HudAPI();
    /** Practice/PvP practice framework */
    public static final PracticeAPI practice = new PracticeAPI();
    /** Bedwars game framework */
    public static final BedwarsAPI bedwars = new BedwarsAPI();
    /** RPG game framework */
    public static final RpgAPI rpg = new RpgAPI();
    /** Bot/AI framework */
    public static final BotAPI bot = new BotAPI();
    /** Storage and persistence */
    public static final StorageAPI storage = new StorageAPI();
    /** Developer tools and debugging */
    public static final DeveloperAPI developer = new DeveloperAPI();
    /** Mod toggle management */
    public static final ModToggleAPI modToggle = new ModToggleAPI();
    // Internal core systems (lazy-loaded - see initialize())
    /** Task scheduling */
    public static BigChickenScheduler scheduler;
    /** Configuration management */
    public static BigChickenConfig config;
    /** Event bus for inter-component communication */
    public static BigChickenEventBus events;

    private BigChicken() {
    }

    /**
     * Initializes the BigChicken API.
     *
     * @param mod the mod initializer instance
     */
    public static void initialize(BigChickenLibraryMod mod) {
        if (initialized) {
            BigChickenLogger.warn("BigChicken API already initialized");
            return;
        }
        instance = new BigChicken();
        scheduler = mod.getScheduler();
        config = mod.getConfig();
        events = mod.getEventBus();
        initialized = true;
        BigChickenLogger.debug("BigChicken API initialized");
    }

    /**
     * Returns whether the BigChicken API has been initialized.
     *
     * @return true if initialized
     */
    public static boolean isInitialized() {
        return initialized;
    }

    /**
     * Returns the singleton instance of the BigChicken API.
     *
     * @return the BigChicken instance
     */
    public static BigChicken getInstance() {
        return instance;
    }
}
