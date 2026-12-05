package ro.fr33styler.arcade.game.tntrun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetLobbySpawnStep implements ClickSetupStep {

    private final TNTRunSetup tNTRunSetup;

    public TNTRunSetLobbySpawnStep(TNTRunSetup tNTRunSetup2) {
        this.tNTRunSetup = tNTRunSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.tNTRunSetup.getUser().toPlayer();
        this.tNTRunSetup.getHotbar().setSlot(0, () -> {
            this.tNTRunSetup.getMap().setLobby(player.getLocation());
            this.tNTRunSetup.advanceStep(new TNTRunSetLobbyRemovalRegionStep(this.tNTRunSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
