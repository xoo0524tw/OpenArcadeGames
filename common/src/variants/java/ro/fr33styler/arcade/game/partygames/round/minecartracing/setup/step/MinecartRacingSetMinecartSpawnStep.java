package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class MinecartRacingSetMinecartSpawnStep implements ClickSetupStep {

    private final MinecartRacingLane a;

    private final MinecartRacingSetup b;

    public MinecartRacingSetMinecartSpawnStep(MinecartRacingLane var1, MinecartRacingSetup var2) {
        this.a = var1;
        this.b = var2;
    }

    public void c() {
        DefaultUser var1 = this.b.a();
        var1.sendMessage("§e  Click the green dye to set where the minecart");
        var1.sendMessage("§e  spawns.");
    }

    public void a() {
        Player var1 = this.b.a().toPlayer();
        this.b.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.b.i().c().a(var2)) {
                this.a.b(var2);
                if (this.b.m().getMaximumPlayers() == this.b.i().f().size()) {
                    this.b.a((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    this.b.a(new MinecartRacingAddLaneStep(this.b));
                }
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet minecart").a());
    }
}
