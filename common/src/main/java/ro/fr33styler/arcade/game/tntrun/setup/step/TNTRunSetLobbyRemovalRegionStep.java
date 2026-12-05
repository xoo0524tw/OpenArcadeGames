package ro.fr33styler.arcade.game.tntrun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetLobbyRemovalRegionStep implements ClickSetupStep {

    private final TNTRunSetup tNTRunSetup;

    public TNTRunSetLobbyRemovalRegionStep(TNTRunSetup tNTRunSetup2) {
        this.tNTRunSetup = tNTRunSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the lobby for removal");
        defaultUser.sendMessage("§e  or skip step using the yellow dye. If you can't");
        defaultUser.sendMessage("§e  click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        this.tNTRunSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.tNTRunSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                this.tNTRunSetup.getMap().setLobbyZone(new Cuboid(block, block2));
                defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                this.tNTRunSetup.advanceStep(new TNTRunSetPlayZoneStep(this.tNTRunSetup));
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby zone").build());
        this.tNTRunSetup.getHotbar().setSlot(2, () -> {
            this.tNTRunSetup.getMap().setLobbyZone((ro.fr33styler.arcade.engine.world.region.Cuboid) null);
            this.tNTRunSetup.advanceStep(new TNTRunSetPlayZoneStep(this.tNTRunSetup));
        }, new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lSkip step").build());
    }
}
