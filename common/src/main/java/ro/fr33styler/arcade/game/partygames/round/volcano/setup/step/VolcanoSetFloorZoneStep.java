package ro.fr33styler.arcade.game.partygames.round.volcano.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.volcano.setup.VolcanoSetup;

public class VolcanoSetFloorZoneStep implements ClickSetupStep {

    private final VolcanoSetup volcanoSetup;

    public VolcanoSetFloorZoneStep(VolcanoSetup volcanoSetup2) {
        this.volcanoSetup = volcanoSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.volcanoSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the floor zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.volcanoSetup.getUser();
        this.volcanoSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.volcanoSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.volcanoSetup.i().getPlayZone().a(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else if (block.getY() != block2.getY()) {
                    defaultUser.sendMessage("§cThe floor must be 1 block thick!");
                } else {
                    defaultUser.a((org.bukkit.block.Block) null);
                    defaultUser.b((org.bukkit.block.Block) null);
                    this.volcanoSetup.i().setFloorZone(cuboid);
                    this.volcanoSetup.a((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet floor zone").build());
    }
}
