package ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.PunchTheBatsSetup;

public class PunchTheBatsSetPlayerSpawnStep implements ClickSetupStep {

    private final PunchTheBatsSetup punchTheBatsSetup;

    public PunchTheBatsSetPlayerSpawnStep(PunchTheBatsSetup punchTheBatsSetup2) {
        this.punchTheBatsSetup = punchTheBatsSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.punchTheBatsSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void configureHotbar() {
        Player player = this.punchTheBatsSetup.getUser().toPlayer();
        this.punchTheBatsSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.punchTheBatsSetup.getRoundMap().getPlayZone().contains(location)) {
                this.punchTheBatsSetup.getRoundMap().setSpawn(location);
                this.punchTheBatsSetup.advanceStep(new PunchTheBatsSetBatZoneStep(this.punchTheBatsSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
