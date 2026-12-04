package ro.fr33styler.arcade.game.blockparty.setup.step;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class BlockPartyAddFloorStep implements ClickSetupStep, RepeatableSetupStep {

    private final BlockPartySetup a;

    public BlockPartyAddFloorStep(BlockPartySetup var1) {
        this.a = var1;
    }

    public void c() {
        DefaultUser var1 = this.a.a();
        var1.sendMessage("§e  Make a selection using the selection tool, then");
        var1.sendMessage("§e  click the lime dye to add the floors. You can ");
        var1.sendMessage("§e  select a cube of floors to add them at once. ");
        var1.sendMessage("§e  If you made a mistake click the red dye to reset!");
        var1.sendMessage("§c  You need at least 25 floors but you can use images");
        var1.sendMessage("§c  and skip this step. You can add multiple floors at");
        var1.sendMessage("§c  once by stacking and selecting the whole cuboid");
    }

    public void b() {
        this.a.i().i().clear();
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
                Cuboid var4 = new Cuboid(var2, var3);
                if (this.a.i().h().d() == var4.d() && this.a.i().h().f() == var4.f()) {
                    for (int var5 = 0; var5 < var4.e(); var5++) {
                        Block var6 = var2.getWorld().getBlockAt(var2.getX(), var4.b().getBlockY() + var5, var2.getZ());
                        Block var7 = var3.getWorld().getBlockAt(var3.getX(), var4.b().getBlockY() + var5, var3.getZ());
                        BlockPartyFloorPattern var8 = BlockPartyFloorPattern.a(new Cuboid(var6, var7));
                        if (var8 == null) {
                            var1.sendMessage("§cFloor at " + var5 + " couldn't be added! Make sure the floor is made of colored Terracotta!");
                        } else {
                            this.a.i().i().add(var8);
                        }
                    }
                    var1.a((org.bukkit.block.Block) null);
                    var1.b((org.bukkit.block.Block) null);
                    var1.sendMessage("§eFloors added. §8(§b" + this.a.i().i().size() + "§8)");
                } else {
                    var1.sendMessage("§cThe length and width of the floor must be the same as the floor zone!");
                }
            } else {
                var1.sendMessage("§cMust make a selection!");
            }
        }, VariantItems.newLimeDye().a("§a§lAdd floors").a());
        this.a.b().a(2, () -> {
            this.a.i().i().clear();
            var1.sendMessage("§eFloors have been reset!");
        }, VariantItems.newRedDye().a("§c§lReset floors").a());
        this.a.b().a(3, () -> this.a.a(new BlockPartySetEndFloorStep(this.a)), VariantItems.newYellowDye().a("§e§lGo to the next step").a());
    }
}
