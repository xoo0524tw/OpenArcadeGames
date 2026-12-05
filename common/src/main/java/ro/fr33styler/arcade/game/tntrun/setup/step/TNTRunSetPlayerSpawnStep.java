package ro.fr33styler.arcade.game.tntrun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetPlayerSpawnStep implements ClickSetupStep {

    private final TNTRunSetup tNTRunSetup;

    public TNTRunSetPlayerSpawnStep(TNTRunSetup tNTRunSetup2) {
        this.tNTRunSetup = tNTRunSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  spawn at.");
    }

    public void configureHotbar() {
        Player player = this.tNTRunSetup.getUser().toPlayer();
        this.tNTRunSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.tNTRunSetup.getMap().getPlayZone().contains(location)) {
                this.tNTRunSetup.getMap().setSpawn(location);
                this.tNTRunSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
