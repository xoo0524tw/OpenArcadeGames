package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartySetSecondPodiumStep implements ClickSetupStep {

    private final BlockPartySetup a;

    public BlockPartySetSecondPodiumStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Click the green dye to set where the npc");
        var1.sendMessage("§e  of the top second player spawns at.");
    }

    public void a() {
        Player var1 = this.a.a().toPlayer();
        this.a.b().a(0, () -> {
            Location var2 = var1.getLocation();
            this.a.i().e(var2);
            this.a.a(new BlockPartySetThirdPodiumStep(this.a));
        }, VariantItems.newLimeDye().a("§a§lSet top second").a());
    }
}
