package ro.fr33styler.arcade.game.prophunt.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PropHuntSetSeekerSpawnStep implements ClickSetupStep {

    private final PropHuntSetup a;

    public PropHuntSetSeekerSpawnStep(PropHuntSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the seekers");
        var1.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            if (this.a.i().f().a(var2)) {
                this.a.i().c(var2);
                this.a.a(new PropHuntSetSeekerGraceSpawnStep(this.a));
            } else {
                var1.sendMessage("§cMust be inside the Play Zone!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet seeker spawn").a());
    }
}
