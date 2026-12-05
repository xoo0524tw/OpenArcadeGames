package ro.fr33styler.arcade.game.prophunt.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntSetLobbyRemovalRegionStep implements ClickSetupStep {

    private final PropHuntSetup propHuntSetup;

    public PropHuntSetLobbyRemovalRegionStep(PropHuntSetup propHuntSetup2) {
        this.propHuntSetup = propHuntSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the lobby for removal");
        defaultUser.sendMessage("§e  or skip step using the yellow dye. If you can't");
        defaultUser.sendMessage("§e  click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        this.propHuntSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.propHuntSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                this.propHuntSetup.getMap35().setLobbyZone(new Cuboid(block, block2));
                defaultUser.a((org.bukkit.block.Block) null);
                defaultUser.b((org.bukkit.block.Block) null);
                this.propHuntSetup.a(new PropHuntSetPlayZoneStep(this.propHuntSetup));
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby zone").build());
        this.propHuntSetup.getHotbar().a(2, () -> {
            this.propHuntSetup.getMap35().setLobbyZone((ro.fr33styler.arcade.engine.world.region.Cuboid) null);
            this.propHuntSetup.a(new PropHuntSetPlayZoneStep(this.propHuntSetup));
        }, new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lSkip step").build());
    }
}
