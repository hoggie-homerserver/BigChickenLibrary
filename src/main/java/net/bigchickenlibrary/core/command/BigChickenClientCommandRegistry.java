package net.bigchickenlibrary.core.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.bigchickenlibrary.core.logging.BigChickenLogger;

import java.util.ArrayList;
import java.util.List;

public final class BigChickenClientCommandRegistry {

    private static final List<BigChickenClientCommand> commands = new ArrayList<>();
    private static boolean registered = false;

    private BigChickenClientCommandRegistry() {
    }

    public static void registerCommands() {
        if (registered) return;

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            for (BigChickenClientCommand command : commands) {
                command.register(dispatcher);
            }
            BigChickenLogger.debug("Registered {} BigChicken client commands", commands.size());
        });

        registered = true;
    }

    public static void register(BigChickenClientCommand command) {
        commands.add(command);
    }

    public interface BigChickenClientCommand {
        void register(CommandDispatcher<FabricClientCommandSource> dispatcher);
    }
}
