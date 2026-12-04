package ro.fr33styler.arcade.game.partygames.setup.step;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PartyGamesSetSecondPodiumStep implements ClickSetupStep {

    private final PartyGamesSetup a;

    public PartyGamesSetSecondPodiumStep(PartyGamesSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the npc");
        var1.sendMessage("§e  of the top second player spawns at.");
    }

    public void a() {
        this.a.b().a(0, () -> {
            Location var1 = this.a.a().toPlayer().getLocation();
            this.a.i().d(var1);
            this.a.a(new PartyGamesSetThirdPodiumStep(this.a));
        }, VariantItems.newLimeDye().a("§a§lSet top second").a());
    }
}
