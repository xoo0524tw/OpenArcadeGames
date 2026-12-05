package ro.fr33styler.arcade.game.splegg.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetPlayZoneStep implements ClickSetupStep {

    private final SpleggSetup spleggSetup;

    public SpleggSetPlayZoneStep(SpleggSetup spleggSetup2) {
        this.spleggSetup = spleggSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the play zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        this.spleggSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.spleggSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                this.spleggSetup.getMap().setPlayZone(new Cuboid(block, block2));
                this.spleggSetup.advanceStep(new SpleggSetSpectatorSpawnStep(this.spleggSetup));
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet play zone").build());
    }
}
