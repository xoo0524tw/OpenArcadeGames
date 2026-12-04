package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PigFishingSetPigSpawnStep implements ClickSetupStep {

    private final PigFishingSetup a;

    public PigFishingSetPigSpawnStep(PigFishingSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the pig");
        var1.sendMessage("§e  spawns during the game!");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().c().a(var2)) {
                this.a.i().b(var2);
                this.a.a(new PigFishingAddLaneStep(this.a));
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet pig spawn").a());
    }
}
