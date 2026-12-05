package ro.fr33styler.arcade.game.tnttag.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.tnttag.setup.TNTTagSetup;

public class TNTTagSetLobbySpawnStep implements ClickSetupStep {

    private final TNTTagSetup tNTTagSetup;

    public TNTTagSetLobbySpawnStep(TNTTagSetup tNTTagSetup2) {
        this.tNTTagSetup = tNTTagSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.tNTTagSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        Player player = this.tNTTagSetup.getUser().toPlayer();
        this.tNTTagSetup.getHotbar().setSlot(0, () -> {
            this.tNTTagSetup.getMap().setLobby(player.getLocation());
            this.tNTTagSetup.advanceStep(new TNTTagSetLobbyRemovalRegionStep(this.tNTTagSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
