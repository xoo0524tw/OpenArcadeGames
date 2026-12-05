package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.HoeHoeHoeSetup;

public class HoeHoeHoeSetFloorZoneStep implements ClickSetupStep {

    private final HoeHoeHoeSetup hoeHoeHoeSetup;

    public HoeHoeHoeSetFloorZoneStep(HoeHoeHoeSetup hoeHoeHoeSetup2) {
        this.hoeHoeHoeSetup = hoeHoeHoeSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.hoeHoeHoeSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the floor zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.hoeHoeHoeSetup.getUser();
        this.hoeHoeHoeSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.hoeHoeHoeSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.hoeHoeHoeSetup.getRoundMap().getPlayZone().contains(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else if (block.getY() != block2.getY()) {
                    defaultUser.sendMessage("§cThe floor must be 1 block thick!");
                } else {
                    defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                    defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                    this.hoeHoeHoeSetup.getRoundMap().setFloorZone(cuboid);
                    this.hoeHoeHoeSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet floor zone").build());
    }
}
