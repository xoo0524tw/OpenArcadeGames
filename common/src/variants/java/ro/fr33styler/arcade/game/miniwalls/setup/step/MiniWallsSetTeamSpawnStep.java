package ro.fr33styler.arcade.game.miniwalls.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class MiniWallsSetTeamSpawnStep implements ClickSetupStep {

    private final int a;

    private final MiniWallsSetup b;

    public MiniWallsSetTeamSpawnStep(int var1, MiniWallsSetup var2) {
        this.a = var1;
        this.b = var2;
    }

    public void c() {
        DefaultUser var1 = this.b.a();
        var1.sendMessage("§e  Click the green dye to set where the " + MiniWallsTeamColor.values()[this.a].name() + " team");
        var1.sendMessage("§e  players spawns at.");
    }

    public void a() {
        Player var1 = this.b.a().toPlayer();
        this.b.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.b.i().e().a(var2)) {
                this.b.i().a(MiniWallsTeamColor.values()[this.a]).a(var2);
                this.b.a(new MiniWallsSetWitherSpawnStep(this.a, this.b));
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet spawn").a());
    }
}
