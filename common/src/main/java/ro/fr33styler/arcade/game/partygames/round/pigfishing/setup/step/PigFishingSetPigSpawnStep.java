package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;

public class PigFishingSetPigSpawnStep implements ClickSetupStep {

    private final PigFishingSetup pigFishingSetup;

    public PigFishingSetPigSpawnStep(PigFishingSetup pigFishingSetup2) {
        this.pigFishingSetup = pigFishingSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.pigFishingSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the pig");
        defaultUser.sendMessage("§e  spawns during the game!");
    }

    public void configureHotbar() {
        Player player = this.pigFishingSetup.getUser().toPlayer();
        this.pigFishingSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.pigFishingSetup.getRoundMap().getPlayZone().contains(location)) {
                this.pigFishingSetup.getRoundMap().setPigSpawn(location);
                this.pigFishingSetup.advanceStep(new PigFishingAddLaneStep(this.pigFishingSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet pig spawn").build());
    }
}
