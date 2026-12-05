package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartySetSpectatorSpawnStep implements ClickSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartySetSpectatorSpawnStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the spectators");
        defaultUser.sendMessage("§e  are teleported to.");
    }

    public void a() {
        Player player = this.blockPartySetup.getUser().toPlayer();
        this.blockPartySetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.blockPartySetup.getMap().getPlayZone().a(location)) {
                this.blockPartySetup.getMap().setSpectator(location);
                this.blockPartySetup.a(new BlockPartyAddPlayerSpawnStep(this.blockPartySetup));
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet spectator").build());
    }
}
