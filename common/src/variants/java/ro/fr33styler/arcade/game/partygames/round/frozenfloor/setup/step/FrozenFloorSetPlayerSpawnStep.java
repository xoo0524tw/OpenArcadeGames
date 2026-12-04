package ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.FrozenFloorSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class FrozenFloorSetPlayerSpawnStep implements ClickSetupStep {

    private final FrozenFloorSetup a;

    public FrozenFloorSetPlayerSpawnStep(FrozenFloorSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the players");
        var1.sendMessage("§e  are teleported to on game start.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().c().a(var2)) {
                this.a.i().d().add(var2);
                var1.sendMessage("§eSpawn added! §8(§b" + this.a.i().d().size() + "§8)");
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd spawn").a());
        this.a.b().a(1, () -> {
            this.a.i().d().clear();
            var1.sendMessage("§eSpawns have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset spawns").a());
        this.a.b().a(2, () -> this.a.a(new FrozenFloorSetFloorZoneStep(this.a)), VariantItems.newYellowDye().a("§e§lGo to the next step").a());
    }
}
