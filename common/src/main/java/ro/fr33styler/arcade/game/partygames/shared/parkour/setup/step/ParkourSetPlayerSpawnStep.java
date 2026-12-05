package ro.fr33styler.arcade.game.partygames.shared.parkour.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.shared.parkour.setup.ParkourSetup;

public class ParkourSetPlayerSpawnStep implements ClickSetupStep {

    private final ParkourSetup parkourSetup;

    public ParkourSetPlayerSpawnStep(ParkourSetup parkourSetup2) {
        this.parkourSetup = parkourSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.parkourSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void configureHotbar() {
        Player player = this.parkourSetup.getUser().toPlayer();
        this.parkourSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.parkourSetup.getRoundMap().getPlayZone().contains(location)) {
                this.parkourSetup.getRoundMap().setSpawn(location);
                this.parkourSetup.advanceStep(new ParkourSetBarrierZoneStep(this.parkourSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
