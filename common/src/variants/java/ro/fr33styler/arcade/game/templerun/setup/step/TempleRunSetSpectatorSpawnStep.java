package ro.fr33styler.arcade.game.templerun.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class TempleRunSetSpectatorSpawnStep implements ClickSetupStep {

    private final TempleRunSetup a;

    public TempleRunSetSpectatorSpawnStep(TempleRunSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the spectators");
        var1.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().g().a(var2)) {
                this.a.i().c(var2);
                this.a.a(new TempleRunSetPlayerSpawnStep(this.a));
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet spectator").a());
    }
}
