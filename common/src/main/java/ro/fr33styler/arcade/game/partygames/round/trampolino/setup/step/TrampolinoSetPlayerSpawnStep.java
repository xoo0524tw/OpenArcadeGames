package ro.fr33styler.arcade.game.partygames.round.trampolino.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.trampolino.setup.TrampolinoSetup;

public class TrampolinoSetPlayerSpawnStep implements ClickSetupStep {

    private final TrampolinoSetup trampolinoSetup;

    public TrampolinoSetPlayerSpawnStep(TrampolinoSetup trampolinoSetup2) {
        this.trampolinoSetup = trampolinoSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.trampolinoSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void a() {
        Player player = this.trampolinoSetup.getUser().toPlayer();
        this.trampolinoSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.trampolinoSetup.i().getPlayZone().a(location)) {
                this.trampolinoSetup.i().setSpawn(location);
                this.trampolinoSetup.a(new TrampolinoSetFloorZoneStep(this.trampolinoSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
