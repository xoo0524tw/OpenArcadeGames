package ro.fr33styler.arcade.game.splegg.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetLobbySpawnStep implements ClickSetupStep {

    private final SpleggSetup spleggSetup;

    public SpleggSetLobbySpawnStep(SpleggSetup spleggSetup2) {
        this.spleggSetup = spleggSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.spleggSetup.getUser().toPlayer();
        this.spleggSetup.getHotbar().setSlot(0, () -> {
            this.spleggSetup.getMap().setLobby(player.getLocation());
            this.spleggSetup.advanceStep(new SpleggSetLobbyRemovalRegionStep(this.spleggSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
