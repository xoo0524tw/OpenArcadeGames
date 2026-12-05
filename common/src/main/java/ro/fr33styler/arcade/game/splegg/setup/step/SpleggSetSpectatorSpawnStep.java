package ro.fr33styler.arcade.game.splegg.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggSetSpectatorSpawnStep implements ClickSetupStep {

    private final SpleggSetup spleggSetup;

    public SpleggSetSpectatorSpawnStep(SpleggSetup spleggSetup2) {
        this.spleggSetup = spleggSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void configureHotbar() {
        Player player = this.spleggSetup.getUser().toPlayer();
        this.spleggSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.spleggSetup.getMap().getPlayZone().contains(location)) {
                this.spleggSetup.getMap().setSpectator(location);
                this.spleggSetup.advanceStep(new SpleggAddPlayerSpawnStep(this.spleggSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
