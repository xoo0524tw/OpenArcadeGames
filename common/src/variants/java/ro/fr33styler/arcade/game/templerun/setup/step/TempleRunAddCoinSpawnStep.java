package ro.fr33styler.arcade.game.templerun.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class TempleRunAddCoinSpawnStep implements ClickSetupStep {

    private final TempleRunSetup a;

    public TempleRunAddCoinSpawnStep(TempleRunSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the coins");
        var1.sendMessage("§e  spawn at. If you made a mistake click the");
        var1.sendMessage("§e  red dye to reset. Once you're happy click the");
        var1.sendMessage("§e  yellow dye to continue.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().g().a(var2)) {
                this.a.i().i().add(var2);
                var1.sendMessage("§eDrop location added. §8(§b" + this.a.i().i().size() + "§8)");
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd coin").a());
        this.a.b().a(1, () -> {
            this.a.i().i().clear();
            var1.sendMessage("§eCoin spawns have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset coin spawns").a());
        this.a.b().a(2, () -> this.a.a(new TempleRunSetFinishZoneStep(this.a)), VariantItems.newYellowDye().a("§e§lGo to the next step").a());
    }
}
