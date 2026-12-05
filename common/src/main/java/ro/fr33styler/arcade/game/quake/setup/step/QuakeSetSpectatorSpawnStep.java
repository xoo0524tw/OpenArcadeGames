package ro.fr33styler.arcade.game.quake.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;

public class QuakeSetSpectatorSpawnStep implements ClickSetupStep {

    private final QuakeSetup quakeSetup;

    public QuakeSetSpectatorSpawnStep(QuakeSetup quakeSetup2) {
        this.quakeSetup = quakeSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.quakeSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.quakeSetup.getUser().toPlayer();
        this.quakeSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.quakeSetup.getMap37().getPlayZone().a(location)) {
                this.quakeSetup.getMap37().setSpectator(location);
                this.quakeSetup.a(new QuakeAddPlayerSpawnStep(this.quakeSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
