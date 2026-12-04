package ro.fr33styler.arcade.game.quake.setup.step;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class QuakeSetLobbySpawnStep implements ClickSetupStep {

    private final QuakeSetup a;

    public QuakeSetLobbySpawnStep(QuakeSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Please click the green dye to set where the");
        var1.sendMessage("§e  players spawn in the lobby.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            this.a.i().a(var1.getLocation());
            this.a.a(new QuakeSetLobbyRemovalRegionStep(this.a));
        }, VariantItems.newLimeDye().a("§a§lSet lobby").a());
    }
}
