package ro.fr33styler.arcade.game.templerun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetLobbySpawnStep implements ClickSetupStep {

    private final TempleRunSetup templeRunSetup;

    public TempleRunSetLobbySpawnStep(TempleRunSetup templeRunSetup2) {
        this.templeRunSetup = templeRunSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.templeRunSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.templeRunSetup.getUser().toPlayer();
        this.templeRunSetup.getHotbar().setSlot(0, () -> {
            this.templeRunSetup.getMap().setLobby(player.getLocation());
            this.templeRunSetup.advanceStep(new TempleRunSetLobbyRemovalRegionStep(this.templeRunSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
