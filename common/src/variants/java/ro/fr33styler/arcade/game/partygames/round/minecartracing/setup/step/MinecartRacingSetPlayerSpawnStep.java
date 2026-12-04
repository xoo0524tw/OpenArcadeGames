package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class MinecartRacingSetPlayerSpawnStep implements ClickSetupStep {

    private final MinecartRacingLane a;

    private final MinecartRacingSetup b;

    public MinecartRacingSetPlayerSpawnStep(MinecartRacingLane var1, MinecartRacingSetup var2) {
        this.a = var1;
        this.b = var2;
    }

    public void c() {
        DefaultUser var1 = this.b.a();
        var1.sendMessage("§e  Click the green dye to set where the player");
        var1.sendMessage("§e  is teleported to on game start.");
    }

    public void a() {
        Player var1 = this.b.a().toPlayer();
        this.b.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.b.i().c().a(var2)) {
                this.a.a(var2);
                this.b.a(new MinecartRacingSetMinecartSpawnStep(this.a, this.b));
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet spawn").a());
    }
}
