package ro.fr33styler.arcade.game.tnttag.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.tnttag.setup.TNTTagSetup;

public class TNTTagSetSpectatorSpawnStep implements ClickSetupStep {

    private final TNTTagSetup tNTTagSetup;

    public TNTTagSetSpectatorSpawnStep(TNTTagSetup tNTTagSetup2) {
        this.tNTTagSetup = tNTTagSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.tNTTagSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void configureHotbar() {
        Player player = this.tNTTagSetup.getUser().toPlayer();
        this.tNTTagSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.tNTTagSetup.getMap().getPlayZone().contains(location)) {
                this.tNTTagSetup.getMap().setSpectator(location);
                this.tNTTagSetup.advanceStep(new TNTTagSetPlayerSpawnStep(this.tNTTagSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
