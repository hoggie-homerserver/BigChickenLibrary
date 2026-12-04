package net.bigchickenlibrary.examples.bedwars;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.bedwars.generator.GeneratorAPI;
import net.bigchickenlibrary.modules.bedwars.shop.ShopAPI;
import net.bigchickenlibrary.modules.bedwars.team.BedwarsTeam;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;

/**
 * Example mod demonstrating the BigChicken Library Bedwars Framework.
 */
public final class BedwarsExampleMod implements ModInitializer {

    @Override
    public void onInitialize() {
        BigChickenLogger.info("Bedwars Example Mod initialized");

        // Example: Create teams
        BedwarsTeam red = BigChicken.bedwars.team().createTeam("red", "§c", new BlockPos(0, 64, 0));
        BedwarsTeam blue = BigChicken.bedwars.team().createTeam("blue", "§9", new BlockPos(100, 64, 100));
        BigChickenLogger.info("Teams created: {} and {}", red.getName(), blue.getName());

        // Example: Register beds
        BigChicken.bedwars.bed().registerBed("red", new BlockPos(0, 65, 0), new BlockPos(0, 65, 1));
        BigChicken.bedwars.bed().registerBed("blue", new BlockPos(100, 65, 100), new BlockPos(100, 65, 101));
        BigChickenLogger.info("Beds alive: {}", BigChicken.bedwars.bed().getAliveBedCount());

        // Example: Generators
        GeneratorAPI gen = BigChicken.bedwars.generator();
        gen.createGenerator("red_iron", new BlockPos(0, 64, 3), "iron", 20);
        gen.createGenerator("blue_iron", new BlockPos(100, 64, 103), "iron", 20);
        gen.createGenerator("diamond", new BlockPos(50, 64, 50), "diamond", 80);

        // Example: Shop items
        ShopAPI shop = BigChicken.bedwars.shop();
        shop.createCategory("blocks");
        shop.addItem("blocks", new ShopAPI.ShopItem(Items.WHITE_WOOL, 4, "iron", "Wool", 16));
        shop.addItem("blocks", new ShopAPI.ShopItem(Items.OBSIDIAN, 4, "emerald", "Obsidian", 4));

        shop.createCategory("weapons");
        shop.addItem("weapons", new ShopAPI.ShopItem(Items.STONE_SWORD, 10, "iron", "Stone Sword", 1));
        shop.addItem("weapons", new ShopAPI.ShopItem(Items.DIAMOND_SWORD, 3, "gold", "Diamond Sword", 1));

        // Example: Upgrades
        BigChicken.bedwars.upgrade().applyUpgrade("red", "sharpness", 1);
        BigChicken.bedwars.upgrade().applyUpgrade("red", "protection", 2);
        BigChickenLogger.info("Red upgrades: {}", BigChicken.bedwars.upgrade().getTeamUpgrades("red"));

        // Example: Create match
        var match = BigChicken.bedwars.match().createMatch("bedwars_1");
        BigChicken.bedwars.match().startMatch("bedwars_1");

        // Simulate bed destruction
        BigChicken.bedwars.bed().destroyBed("blue");
        BigChickenLogger.info("Blue bed destroyed! Alive beds: {}", BigChicken.bedwars.bed().getAliveBedCount());

        // End match
        BigChicken.bedwars.match().endMatch("bedwars_1", "red");
        BigChickenLogger.info("Match ended. Winner: {}", match.getWinner());

        BigChicken.notifications.success("Bedwars Example Mod loaded");
    }
}
