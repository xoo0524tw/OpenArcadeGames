package ro.fr33styler.arcade.game.partygames.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

public class PartyGamesSetLobbySpawnStep implements ClickSetupStep {

    private final PartyGamesSetup partyGamesSetup;

    public PartyGamesSetLobbySpawnStep(PartyGamesSetup partyGamesSetup2) {
        this.partyGamesSetup = partyGamesSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.partyGamesSetup.getUser();
        defaultUser.sendMessage("§e  Please click the green dye to set where the");
        defaultUser.sendMessage("§e  players spawn in the lobby.");
    }

    public void configureHotbar() {
        this.partyGamesSetup.getHotbar().setSlot(0, () -> {
            this.partyGamesSetup.getMap().setLobby(this.partyGamesSetup.getUser().toPlayer().getLocation());
            this.partyGamesSetup.advanceStep(new PartyGamesSetLobbyRemovalRegionStep(this.partyGamesSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet lobby").build());
    }
}
