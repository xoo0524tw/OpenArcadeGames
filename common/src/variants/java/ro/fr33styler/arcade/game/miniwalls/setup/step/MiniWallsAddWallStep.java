package ro.fr33styler.arcade.game.miniwalls.setup.step;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class MiniWallsAddWallStep implements ClickSetupStep {

    private final MiniWallsSetup a;

    public MiniWallsAddWallStep(MiniWallsSetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Make a selection using the selection tool, then");
        var1.sendMessage("§e  click the lime dye to add a wall. If you can't");
        var1.sendMessage("§e  click a block, your feet will be used.");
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
            if (var2 != null && var3 != null && var2.getWorld() == var3.getWorld()) {
                var1.a((org.bukkit.block.Block) null);
                var1.b((org.bukkit.block.Block) null);
                this.a.i().g().add(new Cuboid(var2, var3));
                var1.sendMessage("§eWall added! §8(§b" + this.a.i().g().size() + "§8)");
            } else {
                var1.sendMessage("§cMust make a selection!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd Wall").a());
        this.a.b().a(2, () -> {
            this.a.i().g().clear();
            var1.sendMessage("§eWalls reset!");
        }, VariantItems.newRedDye().a("§c§lReset Walls").a());
        this.a.b().a(3, () -> this.a.a(new MiniWallsSetTeamSpawnStep(0, this.a)), VariantItems.newYellowDye().a("§e§lGo to the next step").a());
    }
}
