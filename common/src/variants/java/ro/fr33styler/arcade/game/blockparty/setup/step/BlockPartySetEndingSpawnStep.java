package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartySetEndingSpawnStep implements ClickSetupStep {

    private final BlockPartySetup a;

    public BlockPartySetEndingSpawnStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the players");
        var1.sendMessage("§e  are teleported to at the end of the game.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            this.a.i().c(var2);
            this.a.a(new BlockPartySetFirstPodiumStep(this.a));
        }, VariantItems.newLimeDye().a("§a§lSet top lobby").a());
    }
}
