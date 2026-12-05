package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.HoeHoeHoeSetup;

public class HoeHoeHoeSetPlayerSpawnStep implements ClickSetupStep {

    private final HoeHoeHoeSetup hoeHoeHoeSetup;

    public HoeHoeHoeSetPlayerSpawnStep(HoeHoeHoeSetup hoeHoeHoeSetup2) {
        this.hoeHoeHoeSetup = hoeHoeHoeSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.hoeHoeHoeSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void configureHotbar() {
        Player player = this.hoeHoeHoeSetup.getUser().toPlayer();
        this.hoeHoeHoeSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.hoeHoeHoeSetup.getRoundMap().getPlayZone().contains(location)) {
                this.hoeHoeHoeSetup.getRoundMap().setSpawn(location);
                this.hoeHoeHoeSetup.advanceStep(new HoeHoeHoeSetFloorZoneStep(this.hoeHoeHoeSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
