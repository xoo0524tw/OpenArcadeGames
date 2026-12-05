package ro.fr33styler.arcade.game.partygames.round.animalslaughter.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.setup.AnimalSlaughterSetup;

public class AnimalSlaughterSetPlayerSpawnStep implements ClickSetupStep {

    private final AnimalSlaughterSetup animalSlaughterSetup;

    public AnimalSlaughterSetPlayerSpawnStep(AnimalSlaughterSetup animalSlaughterSetup2) {
        this.animalSlaughterSetup = animalSlaughterSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.animalSlaughterSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void configureHotbar() {
        Player player = this.animalSlaughterSetup.getUser().toPlayer();
        this.animalSlaughterSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.animalSlaughterSetup.getRoundMap().getPlayZone().contains(location)) {
                this.animalSlaughterSetup.getRoundMap().setSpawn(location);
                this.animalSlaughterSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
