package ro.fr33styler.arcade.game.prophunt.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntAddBlockPropSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final PropHuntSetup propHuntSetup;

    public PropHuntAddBlockPropSpawnStep(PropHuntSetup propHuntSetup2) {
        this.propHuntSetup = propHuntSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the block props");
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
                this.propHuntSetup.getMap().getBlockSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.propHuntSetup.getMap().getBlockSpawns().size() + "§8)");
                if (this.propHuntSetup.getMap().getBlockSpawns().size() == this.propHuntSetup.getMap().getMaximumPlayers()) {
                    this.addFinishButton();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.propHuntSetup.getHotbar().setSlot(1, () -> {
            this.onUndo();
            player.sendMessage("§eBlock spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset block spawns").build());
    }

    private void addFinishButton() {
        this.propHuntSetup.getHotbar().setSlot(2, () -> this.propHuntSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lFinish setup").build());
    }
}
