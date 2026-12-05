package ro.fr33styler.arcade.game.prophunt.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntAddToolPropSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final PropHuntSetup propHuntSetup;

    public PropHuntAddToolPropSpawnStep(PropHuntSetup propHuntSetup2) {
        this.propHuntSetup = propHuntSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the tool props");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void onUndo() {
        this.propHuntSetup.getMap().getToolSpawns().clear();
    }

    public void configureHotbar() {
        Player player = this.propHuntSetup.getUser().toPlayer();
        this.propHuntSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.propHuntSetup.getMap().getPlayZone().contains(location)) {
                this.propHuntSetup.getMap().getToolSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.propHuntSetup.getMap().getToolSpawns().size() + "§8)");
                if (this.propHuntSetup.getMap().getToolSpawns().size() == this.propHuntSetup.getMap().getMaximumPlayers()) {
                    this.addNextStepButton();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.propHuntSetup.getHotbar().setSlot(1, () -> {
            this.onUndo();
            player.sendMessage("§eTool spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset tool spawns").build());
    }

    private void addNextStepButton() {
        this.propHuntSetup.getHotbar().setSlot(2, () -> this.propHuntSetup.advanceStep(new PropHuntAddBlockPropSpawnStep(this.propHuntSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lNext Step").build());
    }
}
