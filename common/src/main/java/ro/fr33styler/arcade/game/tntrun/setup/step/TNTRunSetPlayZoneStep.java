package ro.fr33styler.arcade.game.tntrun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetPlayZoneStep implements ClickSetupStep {

    private final TNTRunSetup tNTRunSetup;

    public TNTRunSetPlayZoneStep(TNTRunSetup tNTRunSetup2) {
        this.tNTRunSetup = tNTRunSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the play zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        this.tNTRunSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.tNTRunSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                defaultUser.a((org.bukkit.block.Block) null);
                defaultUser.b((org.bukkit.block.Block) null);
                this.tNTRunSetup.getMap40().setPlayZone(new Cuboid(block, block2));
                this.tNTRunSetup.a(new TNTRunSetSpectatorSpawnStep(this.tNTRunSetup));
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet play zone").build());
    }
}
