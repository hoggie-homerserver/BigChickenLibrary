package net.bigchickenlibrary.examples.pvp;

import net.fabricmc.api.ModInitializer;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.pvp.combat.CombatUtils;
import net.bigchickenlibrary.modules.pvp.rotation.RotationManager;
import net.bigchickenlibrary.modules.pvp.target.TargetManager;
import net.bigchickenlibrary.modules.pvp.cps.CpsTracker;
import net.bigchickenlibrary.modules.pvp.weapon.WeaponUtilities;
import net.minecraft.entity.player.PlayerEntity;

/**
 * Example mod demonstrating the BigChicken Library PvP Framework.
 */
public final class PvPExampleMod implements ModInitializer {

    @Override
    public void onInitialize() {
        BigChickenLogger.info("PvP Example Mod initialized");

        // Example: Using combat utilities
        CombatUtils combat = BigChicken.pvp.combat();
        BigChickenLogger.info("Attack speed: {}", combat.getAttackSpeed());

        // Example: Using weapon utilities
        WeaponUtilities weapon = BigChicken.pvp.weapon();
        int bestSword = weapon.getBestSword();
        if (bestSword != -1) {
            BigChickenLogger.info("Best sword in slot {}", bestSword);
        }

        // Example: Using target manager
        TargetManager target = BigChicken.pvp.target();
        target.setPriority(net.bigchickenlibrary.modules.pvp.target.TargetPriority.DISTANCE);

        // Example: Using rotation manager
        RotationManager rotation = BigChicken.pvp.rotation();

        // Example: Using CPS tracker
        CpsTracker cps = BigChicken.pvp.cps();
        cps.recordLeftClick();
        cps.recordLeftClick();
        BigChickenLogger.info("Current CPS: {}", cps.getLeftCps());

        // Example: Reach calculations
        double reach = BigChicken.pvp.reach().getMaxReach();
        BigChickenLogger.info("Max reach: {}", reach);

        // Example: Damage calculations
        double baseDmg = BigChicken.pvp.damage().getBaseAttackDamage();
        BigChickenLogger.info("Base damage: {}", baseDmg);

        BigChicken.notifications.success("PvP Example Mod loaded");
    }
}
