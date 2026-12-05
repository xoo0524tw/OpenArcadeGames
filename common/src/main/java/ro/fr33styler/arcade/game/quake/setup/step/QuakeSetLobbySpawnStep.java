package ro.fr33styler.arcade.game.quake.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;

public class QuakeSetLobbySpawnStep implements ClickSetupStep {

    private final QuakeSetup quakeSetup;

    public QuakeSetLobbySpawnStep(QuakeSetup quakeSetup2) {
        this.quakeSetup = quakeSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.quakeSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void a() {
        Player player = this.quakeSetup.getUser().toPlayer();
        this.quakeSetup.getHotbar().a(0, () -> {
            this.quakeSetup.getMap37().setLobby(player.getLocation());
            this.quakeSetup.a(new QuakeSetLobbyRemovalRegionStep(this.quakeSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
