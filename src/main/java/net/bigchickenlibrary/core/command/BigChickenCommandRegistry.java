package net.bigchickenlibrary.core.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.bigchickenlibrary.core.BigChickenLibraryMod;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.minecraft.server.command.ServerCommandSource;

import java.util.ArrayList;
import java.util.List;

import static net.minecraft.server.command.CommandManager.literal;

/**
 * Registry for BigChicken Library built-in commands.
 *
 * <p>Commands are registered with the Brigadier command dispatcher
 * using Fabric's command registration callback.
 */
public final class BigChickenCommandRegistry {

    private static final List<BigChickenCommand> commands = new ArrayList<>();
    private static boolean registered = false;

    private BigChickenCommandRegistry() {
    }

    /**
     * Registers all built-in commands.
     */
    public static void registerCommands() {
        if (registered) return;

        // Register built-in commands
        registerBuiltInCommands();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            for (BigChickenCommand command : commands) {
                command.register(dispatcher);
            }
            BigChickenLogger.debug("Registered {} BigChicken commands", commands.size());
        });

        registered = true;
    }

    /**
     * Registers a custom command.
     *
     * @param command the command to register
     */
    public static void register(BigChickenCommand command) {
        commands.add(command);
    }

    /**
     * Registers all built-in commands.
     */
    private static void registerBuiltInCommands() {
        register(new CommandBigChicken());
    }

    /**
     * Interface for BigChicken commands.
     */
    public interface BigChickenCommand {
        /**
         * Registers this command with the dispatcher.
         *
         * @param dispatcher the command dispatcher
         */
        void register(CommandDispatcher<ServerCommandSource> dispatcher);
    }
}
