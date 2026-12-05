package ro.fr33styler.arcade.game.bomblobbers.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersSetSpectatorSpawnStep implements ClickSetupStep {

    private final BombLobbersSetup bombLobbersSetup;

    public BombLobbersSetSpectatorSpawnStep(BombLobbersSetup bombLobbersSetup2) {
        this.bombLobbersSetup = bombLobbersSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.bombLobbersSetup.getUser().toPlayer();
        this.bombLobbersSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.bombLobbersSetup.getMap16().getPlayZone().a(location)) {
                this.bombLobbersSetup.getMap16().setSpectator(location);
                this.bombLobbersSetup.a(new BombLobbersSetRedTeamZoneStep(this.bombLobbersSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
