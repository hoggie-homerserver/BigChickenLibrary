package net.bigchickenlibrary.examples.practice;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.practice.arena.Arena;
import net.bigchickenlibrary.modules.practice.duel.DuelAPI;
import net.bigchickenlibrary.modules.practice.match.MatchAPI;
import net.bigchickenlibrary.modules.practice.queue.QueueAPI;
import net.bigchickenlibrary.modules.practice.timer.TimerAPI;
import net.minecraft.util.math.BlockPos;

import java.util.UUID;

/**
 * Example mod demonstrating the BigChicken Library Practice Framework.
 */
public final class PracticeExampleMod implements ModInitializer {

    @Override
    public void onInitialize() {
        BigChickenLogger.info("Practice Example Mod initialized");

        // Example: Create arenas
        Arena arena = BigChicken.practice.arena().createArena("arena1",
                new BlockPos(-10, 64, -10), new BlockPos(10, 80, 10));

        UUID player1 = UUID.randomUUID();
        UUID player2 = UUID.randomUUID();

        // Example: Queue system
        QueueAPI queue = BigChicken.practice.queue();
        queue.addToQueue(player1, "nodebuff");
        queue.addToQueue(player2, "nodebuff");
        BigChickenLogger.info("Queue size: {}", queue.getQueueSize("nodebuff"));

        // Example: Duel system
        DuelAPI duel = BigChicken.practice.duel();
        duel.createDuel(player1, player2, "arena1");

        // Example: Match system
        MatchAPI match = BigChicken.practice.match();
        match.createMatch("match1", player1, player2, "arena1");
        match.endMatch("match1", player1);

        // Example: Timer system
        TimerAPI timer = BigChicken.practice.timer();
        timer.start(player1);
        timer.stop(player1);

        // Example: Stats
        BigChicken.practice.stats().recordKill(player1);
        BigChicken.practice.stats().recordDeath(player2);
        BigChickenLogger.info("K/D Ratio: {}", BigChicken.practice.stats().getKillDeathRatio(player1));

        // Example: Checkpoints
        BigChicken.practice.checkpoint().saveCheckpoint(player1,
                new net.minecraft.util.math.Vec3d(0, 70, 0), 0, 0);

        BigChicken.notifications.success("Practice Example Mod loaded");
    }
}
