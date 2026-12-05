package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;

public class MinecartRacingSetBreakZoneStep implements ClickSetupStep {

    private final MinecartRacingSetup minecartRacingSetup;

    public MinecartRacingSetBreakZoneStep(MinecartRacingSetup minecartRacingSetup2) {
        this.minecartRacingSetup = minecartRacingSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.minecartRacingSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the break zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.minecartRacingSetup.getUser();
        this.minecartRacingSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.minecartRacingSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.minecartRacingSetup.i().getPlayZone().a(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else {
                    defaultUser.a((org.bukkit.block.Block) null);
                    defaultUser.b((org.bukkit.block.Block) null);
                    this.minecartRacingSetup.i().setBreakZone(cuboid);
                    this.minecartRacingSetup.a(new MinecartRacingSetFinishZoneStep(this.minecartRacingSetup));
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet break zone").build());
    }
}
