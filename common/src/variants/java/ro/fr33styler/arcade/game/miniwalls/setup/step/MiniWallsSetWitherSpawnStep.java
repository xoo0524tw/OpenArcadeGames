package ro.fr33styler.arcade.game.miniwalls.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class MiniWallsSetWitherSpawnStep implements ClickSetupStep {

    private final int a;

    private final MiniWallsSetup b;

    public MiniWallsSetWitherSpawnStep(int var1, MiniWallsSetup var2) {
        this.a = var1;
        this.b = var2;
    }

    public void c() {
        DefaultUser var1 = this.b.a();
        var1.sendMessage("§e  Click the green dye to set where the wither");
        var1.sendMessage("§e  spawns at for team " + MiniWallsTeamColor.values()[this.a].name() + ".");
    }

    public void a() {
        Player var1 = this.b.a().toPlayer();
        this.b.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.b.i().e().a(var2)) {
                this.b.i().a(MiniWallsTeamColor.values()[this.a]).b(var2);
                if (this.a == 3) {
                    this.b.a((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    this.b.a(new MiniWallsSetTeamSpawnStep(this.a + 1, this.b));
                }
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet wither spawn").a());
    }
}
