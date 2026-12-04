package net.bigchickenlibrary.examples.rpg;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.rpg.classes.ClassAPI;
import net.bigchickenlibrary.modules.rpg.economy.EconomyAPI;
import net.bigchickenlibrary.modules.rpg.npc.NpcAPI;
import net.bigchickenlibrary.modules.rpg.perk.PerkAPI;
import net.bigchickenlibrary.modules.rpg.quest.QuestAPI;
import net.bigchickenlibrary.modules.rpg.skilltree.SkillTreeAPI;
import net.minecraft.util.math.BlockPos;

import java.util.UUID;

/**
 * Example mod demonstrating the BigChicken Library RPG Framework.
 */
public final class RpgExampleMod implements ModInitializer {

    @Override
    public void onInitialize() {
        BigChickenLogger.info("RPG Example Mod initialized");

        UUID player = UUID.randomUUID();

        // Example: Create NPCs
        NpcAPI npc = BigChicken.rpg.npc();
        npc.createNpc("blacksmith", "Blacksmith", new BlockPos(100, 64, 100));
        npc.createNpc("quest_giver", "Quest Giver", new BlockPos(102, 64, 100));

        // Example: Create dialogue
        BigChicken.rpg.dialogue().createDialogue("welcome", "quest_giver");
        var dialogue = BigChicken.rpg.dialogue().getDialogue("welcome");
        if (dialogue != null) {
            dialogue.addNode("Welcome, adventurer!");
            dialogue.addNode("I have a quest for you.");
            dialogue.addNode("Defeat 10 monsters and return to me.");
        }

        // Example: Create quests
        QuestAPI quest = BigChicken.rpg.quest();
        var monsterQuest = quest.createQuest("monster_hunt", "Monster Hunt",
                "Defeat 10 monsters in the forest");
        monsterQuest.addObjective("Defeat 5 slimes");
        monsterQuest.addObjective("Defeat 5 skeletons");
        monsterQuest.addReward("experience", 500);
        monsterQuest.addReward("gold", 100);
        quest.assignQuest("monster_hunt", player);

        // Example: Create skills
        SkillTreeAPI skills = BigChicken.rpg.skillTree();
        skills.createSkill("double_strike", "Double Strike",
                "Chance to strike twice", 5, 10);
        skills.createSkill("iron_skin", "Iron Skin",
                "Increase defense", 3, 15);
        skills.addPrerequisite("double_strike", "iron_skin");

        // Example: Create classes
        ClassAPI classes = BigChicken.rpg.classSystem();
        var warrior = classes.registerClass("warrior", "Warrior", "A mighty melee fighter");
        warrior.setBaseHealth(40.0);
        warrior.setBaseDamage(2.0);
        classes.setPlayerClass(player, "warrior");

        // Example: Economy
        EconomyAPI economy = BigChicken.rpg.economy();
        economy.deposit(player, "gold", 1000);
        economy.withdraw(player, "gold", 100);
        BigChickenLogger.info("Gold balance: {}", economy.getBalance(player, "gold"));

        // Example: Perks
        PerkAPI perks = BigChicken.rpg.perk();
        perks.registerPerk("berserker", "Berserker",
                "Deal more damage when low on health");
        perks.addPerk("berserker", player);

        // Example: Stats
        BigChicken.rpg.stats().addExperience(player, 250);
        BigChickenLogger.info("Player level: {}", BigChicken.rpg.stats().getLevel(player));

        // Example: Achievements
        BigChicken.rpg.achievement().createAchievement("first_blood", "First Blood",
                "Kill your first monster");
        BigChicken.rpg.achievement().awardAchievement("first_blood", player);

        BigChicken.notifications.success("RPG Example Mod loaded");
    }
}
