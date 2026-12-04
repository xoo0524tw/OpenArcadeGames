package ro.fr33styler.arcade.game.bomblobbers.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BombLobbersAddRedTeamSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final BombLobbersSetup a;

    public BombLobbersAddRedTeamSpawnStep(BombLobbersSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the red");
        var1.sendMessage("§e  team players spawn at. If you made a mistake");
        var1.sendMessage("§e  click the red dye to reset. Once you're happy");
        var1.sendMessage("§e  click the yellow dye to continue.");
    }

    public void b() {
        this.a.i().g().b().clear();
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().g().a().a(var2)) {
                this.a.i().g().b().add(var2);
                var1.sendMessage("§eSpawn location added. §8(§b" + this.a.i().g().b().size() + "§8)");
                if (this.a.i().g().b().size() == 1) {
                    this.e();
                }
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd spawn").a());
        this.a.b().a(1, () -> {
            this.b();
            var1.sendMessage("§eRed team spawns have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset red team spawns").a());
    }

    private void e() {
        this.a.b().a(2, () -> this.a.a(new BombLobbersSetBlueTeamZoneStep(this.a)), VariantItems.newYellowDye().a("§a§lNext Step").a());
    }
}
