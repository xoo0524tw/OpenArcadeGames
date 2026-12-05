package ro.fr33styler.arcade.game.partygames.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;

public class PartyGamesSetSpectatorSpawnStep implements ClickSetupStep {

    private final PartyRoundSetup partyRoundSetup;

    public PartyGamesSetSpectatorSpawnStep(PartyRoundSetup partyRoundSetup2) {
        this.partyRoundSetup = partyRoundSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.partyRoundSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.partyRoundSetup.getUser().toPlayer();
        this.partyRoundSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.partyRoundSetup.i().getPlayZone().a(location)) {
                this.partyRoundSetup.i().setSpectator(location);
                this.partyRoundSetup.a(this.partyRoundSetup.j());
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
