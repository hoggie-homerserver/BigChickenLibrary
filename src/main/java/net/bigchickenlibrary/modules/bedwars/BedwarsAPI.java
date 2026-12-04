package net.bigchickenlibrary.modules.bedwars;

import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.bedwars.team.TeamAPI;
import net.bigchickenlibrary.modules.bedwars.bed.BedAPI;
import net.bigchickenlibrary.modules.bedwars.generator.GeneratorAPI;
import net.bigchickenlibrary.modules.bedwars.shop.ShopAPI;
import net.bigchickenlibrary.modules.bedwars.upgrade.UpgradeAPI;
import net.bigchickenlibrary.modules.bedwars.match.MatchAPI;

/**
 * Bedwars Framework API.
 *
 * <p>Provides a complete Bedwars game framework including team
 * management, bed destruction, resource generators, shop/upgrade
 * systems, and match management.
 */
public final class BedwarsAPI {

    private final TeamAPI team = new TeamAPI();
    private final BedAPI bed = new BedAPI();
    private final GeneratorAPI generator = new GeneratorAPI();
    private final ShopAPI shop = new ShopAPI();
    private final UpgradeAPI upgrade = new UpgradeAPI();
    private final MatchAPI match = new MatchAPI();

    public BedwarsAPI() {
        BigChickenLogger.debug("Bedwars Framework initialized");
    }

    public TeamAPI team() { return team; }
    public BedAPI bed() { return bed; }
    public GeneratorAPI generator() { return generator; }
    public ShopAPI shop() { return shop; }
    public UpgradeAPI upgrade() { return upgrade; }
    public MatchAPI match() { return match; }
}
