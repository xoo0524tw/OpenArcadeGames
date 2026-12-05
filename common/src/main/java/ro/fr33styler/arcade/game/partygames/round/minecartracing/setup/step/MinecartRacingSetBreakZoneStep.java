package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;

public class MinecartRacingSetBreakZoneStep implements ClickSetupStep {

    private final MinecartRacingSetup minecartRacingSetup;

    public MinecartRacingSetBreakZoneStep(MinecartRacingSetup minecartRacingSetup2) {
        this.minecartRacingSetup = minecartRacingSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.minecartRacingSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to set the break zone. If you");
        defaultUser.sendMessage("§e  can't click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.minecartRacingSetup.getUser();
        this.minecartRacingSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.minecartRacingSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                Cuboid cuboid = new Cuboid(block, block2);
                if (!this.minecartRacingSetup.getRoundMap().getPlayZone().contains(cuboid)) {
                    defaultUser.sendMessage("§cMust be inside the Play Zone!");
                } else {
                    defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                    defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                    this.minecartRacingSetup.getRoundMap().setBreakZone(cuboid);
                    this.minecartRacingSetup.advanceStep(new MinecartRacingSetFinishZoneStep(this.minecartRacingSetup));
                }
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet break zone").build());
    }
}
