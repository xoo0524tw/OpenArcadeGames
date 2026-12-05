package ro.fr33styler.arcade.game.splegg.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggAddPlayerSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final SpleggSetup spleggSetup;

    public SpleggAddPlayerSpawnStep(SpleggSetup spleggSetup2) {
        this.spleggSetup = spleggSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void onUndo() {
        this.spleggSetup.getMap().getSpawn().clear();
    }

    public void configureHotbar() {
        Player player = this.spleggSetup.getUser().toPlayer();
        this.spleggSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.spleggSetup.getMap().getPlayZone().contains(location)) {
                this.spleggSetup.getMap().getSpawn().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.spleggSetup.getMap().getSpawn().size() + "§8)");
                if (this.spleggSetup.getMap().getSpawn().size() == 1) {
                    this.addFinishButton();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.spleggSetup.getHotbar().setSlot(1, () -> {
            this.spleggSetup.getMap().getSpawn().clear();
            player.sendMessage("§eSpawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset spawns").build());
    }

    private void addFinishButton() {
        this.spleggSetup.getHotbar().setSlot(2, () -> this.spleggSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lFinish Setup").build());
    }
}
