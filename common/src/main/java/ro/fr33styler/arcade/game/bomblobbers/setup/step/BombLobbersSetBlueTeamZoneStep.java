package ro.fr33styler.arcade.game.bomblobbers.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersSetBlueTeamZoneStep implements ClickSetupStep {

    private final BombLobbersSetup bombLobbersSetup;

    public BombLobbersSetBlueTeamZoneStep(BombLobbersSetup bombLobbersSetup2) {
        this.bombLobbersSetup = bombLobbersSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the blue team play zone.");
        defaultUser.sendMessage("§e  If you can't click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        this.bombLobbersSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.bombLobbersSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (this.bombLobbersSetup.getMap16().getPlayZone().a(cuboid)) {
                    if (this.bombLobbersSetup.getMap16().getRedTeam().getPlayZone().b(cuboid)) {
                        defaultUser.sendMessage("§cThe selection is overlapping the red team Play Zone!");
                    } else {
                        defaultUser.a((org.bukkit.block.Block) null);
                        defaultUser.b((org.bukkit.block.Block) null);
                        this.bombLobbersSetup.getMap16().getBlueTeam().setPlayZone(cuboid);
                        this.bombLobbersSetup.a(new BombLobbersAddBlueTeamSpawnStep(this.bombLobbersSetup));
                    }
                } else {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet blue play zone").build());
    }
}
