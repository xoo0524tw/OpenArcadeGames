package ro.fr33styler.arcade.game.partygames.round.avalanche.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.avalanche.setup.AvalancheSetup;

public class AvalancheSetPlayerSpawnStep implements ClickSetupStep {

    private final AvalancheSetup avalancheSetup;

    public AvalancheSetPlayerSpawnStep(AvalancheSetup avalancheSetup2) {
        this.avalancheSetup = avalancheSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.avalancheSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void a() {
        Player player = this.avalancheSetup.getUser().toPlayer();
        this.avalancheSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.avalancheSetup.i().getPlayZone().a(location)) {
                this.avalancheSetup.i().setSpawn(location);
                this.avalancheSetup.a(new AvalancheSetFloorZoneStep(this.avalancheSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
