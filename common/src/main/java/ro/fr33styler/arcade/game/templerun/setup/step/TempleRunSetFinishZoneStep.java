package ro.fr33styler.arcade.game.templerun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetFinishZoneStep implements ClickSetupStep {

    private final TempleRunSetup templeRunSetup;

    public TempleRunSetFinishZoneStep(TempleRunSetup templeRunSetup2) {
        this.templeRunSetup = templeRunSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.templeRunSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the finish zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.templeRunSetup.getUser();
        this.templeRunSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.templeRunSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                Cuboid cuboid = new Cuboid(block, block2);
                if (this.templeRunSetup.getMap().getPlayZone().contains(cuboid)) {
                    this.templeRunSetup.getMap().setFinishZone(cuboid);
                    this.templeRunSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet finish zone").build());
    }
}
