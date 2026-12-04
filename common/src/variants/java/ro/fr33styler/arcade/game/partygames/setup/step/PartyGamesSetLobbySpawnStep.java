package ro.fr33styler.arcade.game.partygames.setup.step;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PartyGamesSetLobbySpawnStep implements ClickSetupStep {

    private final PartyGamesSetup a;

    public PartyGamesSetLobbySpawnStep(PartyGamesSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Please click the green dye to set where the");
        var1.sendMessage("§e  players spawn in the lobby.");
    }

    public void a() {
        this.a.b().a(0, () -> {
            this.a.i().a(this.a.a().toPlayer().getLocation());
            this.a.a(new PartyGamesSetLobbyRemovalRegionStep(this.a));
        }, VariantItems.newLimeDye().a("§a§lSet lobby").a());
    }
}
