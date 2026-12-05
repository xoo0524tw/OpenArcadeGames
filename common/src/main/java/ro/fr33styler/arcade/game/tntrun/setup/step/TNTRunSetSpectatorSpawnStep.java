package ro.fr33styler.arcade.game.tntrun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.tntrun.setup.TNTRunSetup;

public class TNTRunSetSpectatorSpawnStep implements ClickSetupStep {

    private final TNTRunSetup tNTRunSetup;

    public TNTRunSetSpectatorSpawnStep(TNTRunSetup tNTRunSetup2) {
        this.tNTRunSetup = tNTRunSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.tNTRunSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.tNTRunSetup.getUser().toPlayer();
        this.tNTRunSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.tNTRunSetup.getMap40().getPlayZone().a(location)) {
                this.tNTRunSetup.getMap40().setSpectator(location);
                this.tNTRunSetup.a(new TNTRunSetPlayerSpawnStep(this.tNTRunSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
