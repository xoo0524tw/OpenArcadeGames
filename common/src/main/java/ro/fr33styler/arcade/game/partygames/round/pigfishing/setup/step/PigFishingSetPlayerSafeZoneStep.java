package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;

public class PigFishingSetPlayerSafeZoneStep implements ClickSetupStep {

    private final PigFishingLane pigFishingLane;

    private final PigFishingSetup pigFishingSetup;

    public PigFishingSetPlayerSafeZoneStep(PigFishingLane pigFishingLane2, PigFishingSetup pigFishingSetup2) {
        this.pigFishingLane = pigFishingLane2;
        this.pigFishingSetup = pigFishingSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.pigFishingSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the player safe zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.pigFishingSetup.getUser();
        this.pigFishingSetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.pigFishingSetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.pigFishingSetup.i().getPlayZone().a(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else {
                    defaultUser.a((org.bukkit.block.Block) null);
                    defaultUser.b((org.bukkit.block.Block) null);
                    this.pigFishingLane.setSafeZone(cuboid);
                    this.pigFishingSetup.a(new PigFishingSetPlayerSpawnStep(this.pigFishingLane, this.pigFishingSetup));
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet safe zone").build());
    }
}
