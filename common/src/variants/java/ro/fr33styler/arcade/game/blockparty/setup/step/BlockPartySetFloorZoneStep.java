package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartySetFloorZoneStep implements ClickSetupStep {

    private final BlockPartySetup a;

    public BlockPartySetFloorZoneStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Make a selection using the selection tool, then");
        var1.sendMessage("§e  click the lime dye to set the floor zone.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser var1 = this.a.a();
        this.a.b().a(0, () -> {
        }, VariantItems.newDiamondSword().a("§a§lSelection Tool").a());
        this.a.b().a(1, () -> {
            Block var2 = var1.k();
            Block var3 = var1.l();
            if (var2 == null || var3 == null || var2.getWorld() != var3.getWorld()) {
                var1.sendMessage("§cMust make a selection!");
            } else if (var2.getY() != var3.getY()) {
                var1.sendMessage("§cThe height must be 1");
            } else {
                Cuboid var4 = new Cuboid(var2, var3);
                if (this.a.i().g().a(var4)) {
                    var1.a((org.bukkit.block.Block) null);
                    var1.b((org.bukkit.block.Block) null);
                    this.a.i().c(var4);
                    this.a.a(new BlockPartyAddFloorStep(this.a));
                } else {
                    var1.sendMessage("§cMust be inside the Play Zone!");
                }
            }
        }, VariantItems.newLimeDye().a("§a§lSet floor zone").a());
    }
}
