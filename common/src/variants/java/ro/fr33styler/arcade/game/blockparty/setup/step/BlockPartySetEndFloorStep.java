package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartySetEndFloorStep implements ClickSetupStep {

    private final BlockPartySetup a;

    public BlockPartySetEndFloorStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Make a selection using the selection tool, then");
        var1.sendMessage("§e  click the lime dye to set the end floor.");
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
                if (this.a.i().h().d() == var4.d() && this.a.i().h().f() == var4.f()) {
                    BlockPartyFloorPattern var5 = BlockPartyFloorPattern.a(var4);
                    if (var5 == null) {
                        var1.sendMessage("§cFloor couldn't be added! Make sure the floor is made of colored Terracotta!");
                    } else {
                        var1.a((org.bukkit.block.Block) null);
                        var1.b((org.bukkit.block.Block) null);
                        this.a.i().a(var5);
                        this.a.a(new BlockPartySetEndingSpawnStep(this.a));
                    }
                } else {
                    var1.sendMessage("§cThe length and width of the floor must be the same as the floor zone!");
                }
            }
        }, VariantItems.newLimeDye().a("§a§lSet end floor").a());
    }
}
