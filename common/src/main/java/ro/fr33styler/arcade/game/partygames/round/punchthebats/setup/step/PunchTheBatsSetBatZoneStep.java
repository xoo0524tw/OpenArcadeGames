package ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.PunchTheBatsSetup;

public class PunchTheBatsSetBatZoneStep implements ClickSetupStep {

    private final PunchTheBatsSetup punchTheBatsSetup;

    public PunchTheBatsSetBatZoneStep(PunchTheBatsSetup punchTheBatsSetup2) {
        this.punchTheBatsSetup = punchTheBatsSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.punchTheBatsSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the bat zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.punchTheBatsSetup.getUser();
        this.punchTheBatsSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.punchTheBatsSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.punchTheBatsSetup.getRoundMap().getPlayZone().contains(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else {
                    defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                    defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                    this.punchTheBatsSetup.getRoundMap().setBatZone(cuboid);
                    this.punchTheBatsSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet bat zone").build());
    }
}
