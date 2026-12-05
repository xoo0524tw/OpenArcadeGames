package ro.fr33styler.arcade.game.prophunt.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntSetLobbySpawnStep implements ClickSetupStep {

    private final PropHuntSetup propHuntSetup;

    public PropHuntSetLobbySpawnStep(PropHuntSetup propHuntSetup2) {
        this.propHuntSetup = propHuntSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.propHuntSetup.getUser().toPlayer();
        this.propHuntSetup.getHotbar().setSlot(0, () -> {
            this.propHuntSetup.getMap().setLobby(player.getLocation());
            this.propHuntSetup.advanceStep(new PropHuntSetLobbyRemovalRegionStep(this.propHuntSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
