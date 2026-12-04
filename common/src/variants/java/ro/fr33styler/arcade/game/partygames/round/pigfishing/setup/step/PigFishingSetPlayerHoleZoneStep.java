package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class PigFishingSetPlayerHoleZoneStep implements ClickSetupStep {

    private final PigFishingLane a;

    private final PigFishingSetup b;

    public PigFishingSetPlayerHoleZoneStep(PigFishingLane var1, PigFishingSetup var2) {
        this.a = var1;
        this.b = var2;
    }

    public void c() {
        DefaultUser var1 = this.b.a();
        var1.sendMessage("§e  Make a selection using the selection tool, then");
        var1.sendMessage("§e  click the lime dye to set the player hole zone.");
        var1.sendMessage("§e  Make sure to include the player pistons too!");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser var1 = this.b.a();
        this.b.b().a(0, () -> {
        }, VariantItems.newDiamondSword().a("§a§lSelection Tool").a());
        this.b.b().a(1, () -> {
            Block var2 = var1.k();
            Block var3 = var1.l();
            if (var2 != null && var3 != null && var2.getWorld() == var3.getWorld()) {
                Cuboid var4 = new Cuboid(var2, var3);
                if (!this.b.i().c().a(var4)) {
                    var1.sendMessage("§cMust be inside the Play Zone!");
                } else {
                    var1.a((org.bukkit.block.Block) null);
                    var1.b((org.bukkit.block.Block) null);
                    this.a.a(var4);
                    if (this.b.m().getMaximumPlayers() == this.b.i().e().size()) {
                        this.b.a((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                    } else {
                        this.b.a(new PigFishingAddLaneStep(this.b));
                    }
                }
            } else {
                var1.sendMessage("§cMust make a selection!");
            }
        }, VariantItems.newLimeDye().a("§a§lSet hole zone").a());
    }
}
