package ro.fr33styler.arcade.game.miniwalls.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import org.bukkit.Material;

import org.bukkit.block.Block;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;

public class MiniWallsAddWallStep implements ClickSetupStep {

    private final MiniWallsSetup miniWallsSetup;

    public MiniWallsAddWallStep(MiniWallsSetup miniWallsSetup2) {
        this.miniWallsSetup = miniWallsSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.miniWallsSetup.getUser();
        defaultUser.sendMessage("§e  Make a selection using the selection tool, then");
        defaultUser.sendMessage("§e  click the lime dye to add a wall. If you can't");
        defaultUser.sendMessage("§e  click a block, your feet will be used.");
    }

    public boolean usesSelectionTool() {
        return true;
    }

    public void configureHotbar() {
        DefaultUser defaultUser = this.miniWallsSetup.getUser();
        this.miniWallsSetup.getHotbar().setSlot(0, () -> {
        }, new ItemBuilder(Material.DIAMOND_SWORD).setDisplayName("§a§lSelection Tool").build());
        this.miniWallsSetup.getHotbar().setSlot(1, () -> {
            Block block = defaultUser.getSelectionPos1();
            Block block2 = defaultUser.getSelectionPos2();
            if (block != null && block2 != null && block.getWorld() == block2.getWorld()) {
                defaultUser.setSelectionPos1((org.bukkit.block.Block) null);
                defaultUser.setSelectionPos2((org.bukkit.block.Block) null);
                this.miniWallsSetup.getMap().getWalls().add(new Cuboid(block, block2));
                defaultUser.sendMessage("§eWall added! §8(§b" + this.miniWallsSetup.getMap().getWalls().size() + "§8)");
            } else {
                defaultUser.sendMessage("§cMust make a selection!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd Wall").build());
        this.miniWallsSetup.getHotbar().setSlot(2, () -> {
            this.miniWallsSetup.getMap().getWalls().clear();
            defaultUser.sendMessage("§eWalls reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset Walls").build());
        this.miniWallsSetup.getHotbar().setSlot(3, () -> this.miniWallsSetup.advanceStep(new MiniWallsSetTeamSpawnStep(0, this.miniWallsSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§e§lGo to the next step").build());
    }
}
