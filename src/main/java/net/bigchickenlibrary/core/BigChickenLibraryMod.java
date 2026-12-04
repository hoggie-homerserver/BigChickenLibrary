package net.bigchickenlibrary.core;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.core.command.BigChickenCommandRegistry;
import net.bigchickenlibrary.core.config.BigChickenConfig;
import net.bigchickenlibrary.core.event.BigChickenEventBus;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.core.scheduler.BigChickenScheduler;
import net.bigchickenlibrary.api.BigChicken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BigChickenLibraryMod implements ModInitializer {

    private static final String MOD_ID = "bigchickenlibrary";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static BigChickenLibraryMod instance;
    private BigChickenConfig config;
    private BigChickenScheduler scheduler;
    private BigChickenEventBus eventBus;
    private boolean initialized;

    public static BigChickenLibraryMod getInstance() {
        return instance;
    }

    public static String getModId() {
        return MOD_ID;
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    @Override
    public void onInitialize() {
        instance = this;
        BigChickenLogger.info("Initializing BigChicken Library v{}", getClass().getPackage().getImplementationVersion());

        this.eventBus = new BigChickenEventBus();
        this.config = new BigChickenConfig();
        this.scheduler = new BigChickenScheduler();

        BigChicken.initialize(this);

        BigChickenCommandRegistry.registerCommands();

        Runtime.getRuntime().addShutdownHook(new Thread(this::shutdown));

        this.initialized = true;
        BigChickenLogger.info("BigChicken Library initialized successfully");
    }

    public void shutdown() {
        if (!initialized) return;
        BigChickenLogger.info("Shutting down BigChicken Library");
        this.scheduler.shutdown();
        this.config.save();
        this.initialized = false;
    }

    public BigChickenConfig getConfig() {
        return config;
    }

    public BigChickenScheduler getScheduler() {
        return scheduler;
    }

    public BigChickenEventBus getEventBus() {
        return eventBus;
    }

    public boolean isInitialized() {
        return initialized;
    }
}
