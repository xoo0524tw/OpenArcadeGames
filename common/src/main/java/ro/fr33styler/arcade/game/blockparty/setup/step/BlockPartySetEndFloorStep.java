package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetEndFloorStep implements ClickSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartySetEndFloorStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the end floor.");
    }

    public boolean d() {
        return true;
    }

    public void a() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        this.blockPartySetup.getHotbar().a(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.blockPartySetup.getHotbar().a(1, () -> {
            Block block = defaultUser.k();
            Block block2 = defaultUser.l();
            if (block == null || block2 == null || block.getWorld() != block2.getWorld()) {
                defaultUser.sendMessage("§cMust make a selection!");
            } else if (block.getY() != block2.getY()) {
                defaultUser.sendMessage("§cThe height must be 1");
            } else {
                Cuboid cuboid = new Cuboid(block, block2);
                if (this.blockPartySetup.getMap().getFloorZone().d() == cuboid.d() && this.blockPartySetup.getMap().getFloorZone().f() == cuboid.f()) {
                    BlockPartyFloorPattern blockPartyFloorPattern = BlockPartyFloorPattern.a(cuboid);
                    if (blockPartyFloorPattern == null) {
                        defaultUser.sendMessage("§cFloor couldn't be added! Make sure the floor is made of colored Terracotta!");
                    } else {
                        defaultUser.a((org.bukkit.block.Block) null);
                        defaultUser.b((org.bukkit.block.Block) null);
                        this.blockPartySetup.getMap().setEndFloor(blockPartyFloorPattern);
                        this.blockPartySetup.a(new BlockPartySetEndingSpawnStep(this.blockPartySetup));
                    }
                } else {
                    defaultUser.sendMessage("§cThe length and width of the floor must be the same as the floor zone!");
                }
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet end floor").build());
    }
}
