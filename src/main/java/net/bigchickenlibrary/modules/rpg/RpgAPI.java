package net.bigchickenlibrary.modules.rpg;

import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.rpg.npc.NpcAPI;
import net.bigchickenlibrary.modules.rpg.dialogue.DialogueAPI;
import net.bigchickenlibrary.modules.rpg.quest.QuestAPI;
import net.bigchickenlibrary.modules.rpg.skilltree.SkillTreeAPI;
import net.bigchickenlibrary.modules.rpg.achievement.AchievementAPI;
import net.bigchickenlibrary.modules.rpg.stats.RpgStatsAPI;
import net.bigchickenlibrary.modules.rpg.economy.EconomyAPI;
import net.bigchickenlibrary.modules.rpg.classes.ClassAPI;
import net.bigchickenlibrary.modules.rpg.perk.PerkAPI;

/**
 * RPG Framework API for creating RPG-style game modes.
 *
 * <p>Provides NPC management, dialogue systems, quests, skill trees,
 * achievements, stats, economy, class systems, and perks.
 */
public final class RpgAPI {

    private final NpcAPI npc = new NpcAPI();
    private final DialogueAPI dialogue = new DialogueAPI();
    private final QuestAPI quest = new QuestAPI();
    private final SkillTreeAPI skillTree = new SkillTreeAPI();
    private final AchievementAPI achievement = new AchievementAPI();
    private final RpgStatsAPI stats = new RpgStatsAPI();
    private final EconomyAPI economy = new EconomyAPI();
    private final ClassAPI classSystem = new ClassAPI();
    private final PerkAPI perk = new PerkAPI();

    public RpgAPI() {
        BigChickenLogger.debug("RPG Framework initialized");
    }

    public NpcAPI npc() { return npc; }
    public DialogueAPI dialogue() { return dialogue; }
    public QuestAPI quest() { return quest; }
    public SkillTreeAPI skillTree() { return skillTree; }
    public AchievementAPI achievement() { return achievement; }
    public RpgStatsAPI stats() { return stats; }
    public EconomyAPI economy() { return economy; }
    public ClassAPI classSystem() { return classSystem; }
    public PerkAPI perk() { return perk; }
}
