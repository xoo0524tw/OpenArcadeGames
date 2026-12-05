package ro.fr33styler.arcade.game.templerun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunSetSpectatorSpawnStep implements ClickSetupStep {

    private final TempleRunSetup templeRunSetup;

    public TempleRunSetSpectatorSpawnStep(TempleRunSetup templeRunSetup2) {
        this.templeRunSetup = templeRunSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.templeRunSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.templeRunSetup.getUser().toPlayer();
        this.templeRunSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.templeRunSetup.getMap39().getPlayZone().a(location)) {
                this.templeRunSetup.getMap39().setSpectator(location);
                this.templeRunSetup.a(new TempleRunSetPlayerSpawnStep(this.templeRunSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
