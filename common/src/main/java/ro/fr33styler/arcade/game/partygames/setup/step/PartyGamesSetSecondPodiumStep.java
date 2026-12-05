package ro.fr33styler.arcade.game.partygames.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

public class PartyGamesSetSecondPodiumStep implements ClickSetupStep {

    private final PartyGamesSetup partyGamesSetup;

    public PartyGamesSetSecondPodiumStep(PartyGamesSetup partyGamesSetup2) {
        this.partyGamesSetup = partyGamesSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.partyGamesSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the npc");
        defaultUser.sendMessage("§e  of the top second player spawns at.");
    }

    public void configureHotbar() {
        this.partyGamesSetup.getHotbar().setSlot(0, () -> {
            Location location = this.partyGamesSetup.getUser().toPlayer().getLocation();
            this.partyGamesSetup.getMap().setTopSecond(location);
            this.partyGamesSetup.advanceStep(new PartyGamesSetThirdPodiumStep(this.partyGamesSetup));
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet top second").build());
    }
}
