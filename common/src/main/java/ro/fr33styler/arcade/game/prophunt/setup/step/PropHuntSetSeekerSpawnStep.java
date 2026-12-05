package ro.fr33styler.arcade.game.prophunt.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

public class PropHuntSetSeekerSpawnStep implements ClickSetupStep {

    private final PropHuntSetup propHuntSetup;

    public PropHuntSetSeekerSpawnStep(PropHuntSetup propHuntSetup2) {
        this.propHuntSetup = propHuntSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.propHuntSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the seekers");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.propHuntSetup.getUser().toPlayer();
        this.propHuntSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.propHuntSetup.getMap35().getPlayZone().a(location)) {
                this.propHuntSetup.getMap35().setSeekerSpawn(location);
                this.propHuntSetup.a(new PropHuntSetSeekerGraceSpawnStep(this.propHuntSetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet seeker spawn").build());
    }
}
