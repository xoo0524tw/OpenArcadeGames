package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetFloorZoneStep implements ClickSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartySetFloorZoneStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the floor zone.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        this.blockPartySetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.blockPartySetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block == null || block2 == null || block.getWorld() != block2.getWorld()) {
                defaultUser.sendMessage("§cMust make a selection!");
            } else if (block.getY() != block2.getY()) {
                defaultUser.sendMessage("§cThe height must be 1");
            } else {
                Cuboid cuboid = new Cuboid(block, block2);
                if (this.blockPartySetup.getMap().getPlayZone().contains(cuboid)) {
                    defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                    defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                    this.blockPartySetup.getMap().setFloorZone(cuboid);
                    this.blockPartySetup.advanceStep(new BlockPartyAddFloorStep(this.blockPartySetup));
                } else {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                }
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet floor zone").build());
    }
}
