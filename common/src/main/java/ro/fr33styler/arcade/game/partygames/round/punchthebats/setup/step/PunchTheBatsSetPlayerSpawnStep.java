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

    public void c() {
        DefaultUser defaultUser = this.punchTheBatsSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void a() {
        Player player = this.punchTheBatsSetup.getUser().toPlayer();
        this.punchTheBatsSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.punchTheBatsSetup.i().getPlayZone().a(location)) {
                this.punchTheBatsSetup.i().setSpawn(location);
                this.punchTheBatsSetup.a(new PunchTheBatsSetBatZoneStep(this.punchTheBatsSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spawn").build());
    }
}
