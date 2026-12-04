package ro.fr33styler.arcade.game.prophunt.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PropHuntAddBlockPropSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final PropHuntSetup a;

    public PropHuntAddBlockPropSpawnStep(PropHuntSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the block props");
        var1.sendMessage("§e  spawn at. If you made a mistake click the");
        var1.sendMessage("§e  red dye to reset. Once you're happy click the");
        var1.sendMessage("§e  yellow dye to continue.");
    }

    public void b() {
        this.a.i().i().clear();
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().f().a(var2)) {
                this.a.i().j().add(var2);
                var1.sendMessage("§eSpawn location added. §8(§b" + this.a.i().j().size() + "§8)");
                if (this.a.i().j().size() == this.a.i().getMaximumPlayers()) {
                    this.e();
                }
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd spawn").a());
        this.a.b().a(1, () -> {
            this.b();
            var1.sendMessage("§eBlock spawns have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset block spawns").a());
    }

    private void e() {
        this.a.b().a(2, () -> this.a.a((ro.fr33styler.arcade.engine.setup.SetupStep) null), VariantItems.newYellowDye().a("§a§lFinish setup").a());
    }
}
