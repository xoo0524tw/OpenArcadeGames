package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartyAddPlayerSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final BlockPartySetup a;

    public BlockPartyAddPlayerSpawnStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the players");
        var1.sendMessage("§e  spawn at. If you made a mistake click the");
        var1.sendMessage("§e  red dye to reset. Once you're happy click the");
        var1.sendMessage("§e  yellow dye to continue.");
    }

    public void b() {
        this.a.i().e().clear();
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().g().a(var2)) {
                this.a.i().e().add(var2);
                var1.sendMessage("§eSpawn location added. §8(§b" + this.a.i().e().size() + "§8)");
                if (this.a.i().e().size() == 1) {
                    this.e();
                }
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd spawn").a());
        this.a.b().a(1, () -> {
            this.a.b().a(2, null, null);
            this.a.i().e().clear();
            var1.sendMessage("§eSpawns have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset spawns").a());
    }

    private void e() {
        this.a.b().a(2, () -> this.a.a(new BlockPartySetFloorZoneStep(this.a)), VariantItems.newYellowDye().a("§e§lGo to the next step").a());
    }
}
