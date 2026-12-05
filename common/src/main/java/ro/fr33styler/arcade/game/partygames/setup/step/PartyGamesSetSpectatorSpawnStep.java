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

    public void sendInstructions() {
        DefaultUser defaultUser = this.partyRoundSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void configureHotbar() {
        Player player = this.partyRoundSetup.getUser().toPlayer();
        this.partyRoundSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.partyRoundSetup.getRoundMap().getPlayZone().contains(location)) {
                this.partyRoundSetup.getRoundMap().setSpectator(location);
                this.partyRoundSetup.advanceStep(this.partyRoundSetup.createInitialStep());
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
