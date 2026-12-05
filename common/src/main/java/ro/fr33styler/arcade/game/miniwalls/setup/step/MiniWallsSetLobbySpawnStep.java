package ro.fr33styler.arcade.game.miniwalls.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;

public class MiniWallsSetLobbySpawnStep implements ClickSetupStep {

    private final MiniWallsSetup miniWallsSetup;

    public MiniWallsSetLobbySpawnStep(MiniWallsSetup miniWallsSetup2) {
        this.miniWallsSetup = miniWallsSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.miniWallsSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.miniWallsSetup.getUser().toPlayer();
        this.miniWallsSetup.getHotbar().setSlot(0, () -> {
            this.miniWallsSetup.getMap().setLobby(player.getLocation());
            this.miniWallsSetup.advanceStep(new MiniWallsSetLobbyRemovalRegionStep(this.miniWallsSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
