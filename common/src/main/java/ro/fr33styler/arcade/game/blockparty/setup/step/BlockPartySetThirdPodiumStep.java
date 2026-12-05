package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetThirdPodiumStep implements ClickSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartySetThirdPodiumStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the npc");
        defaultUser.sendMessage("§e  of the top third player spawns at.");
    }

    public void configureHotbar() {
        Player player = this.blockPartySetup.getUser().toPlayer();
        this.blockPartySetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            this.blockPartySetup.getMap().setTopThird(location);
            this.blockPartySetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet top third").build());
    }
}
