package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;

public class PigFishingSetPlayerSpawnStep implements ClickSetupStep {

    private final PigFishingLane pigFishingLane;

    private final PigFishingSetup pigFishingSetup;

    public PigFishingSetPlayerSpawnStep(PigFishingLane pigFishingLane2, PigFishingSetup pigFishingSetup2) {
        this.pigFishingLane = pigFishingLane2;
        this.pigFishingSetup = pigFishingSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.pigFishingSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the player");
        defaultUser.sendMessage("§e  is teleported to on game start.");
    }

    public void configureHotbar() {
        Player player = this.pigFishingSetup.getUser().toPlayer();
        this.pigFishingSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.pigFishingLane.getSafeZone().contains(location)) {
                this.pigFishingLane.setSpawn(location);
                this.pigFishingSetup.advanceStep(new PigFishingSetPlayerHoleZoneStep(this.pigFishingLane, this.pigFishingSetup));
            } else {
                player.sendMessage("§cMust be inside the Safe Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
