package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;

public class MinecartRacingSetMinecartSpawnStep implements ClickSetupStep {

    private final MinecartRacingLane minecartRacingLane;

    private final MinecartRacingSetup minecartRacingSetup;

    public MinecartRacingSetMinecartSpawnStep(MinecartRacingLane minecartRacingLane2, MinecartRacingSetup minecartRacingSetup2) {
        this.minecartRacingLane = minecartRacingLane2;
        this.minecartRacingSetup = minecartRacingSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.minecartRacingSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the minecart");
        defaultUser.sendMessage("§e  spawns.");
    }

    public void configureHotbar() {
        Player player = this.minecartRacingSetup.getUser().toPlayer();
        this.minecartRacingSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.minecartRacingSetup.getRoundMap().getPlayZone().contains(location)) {
                this.minecartRacingLane.setMinecart(location);
                if (this.minecartRacingSetup.getPartyGamesMap().getMaximumPlayers() == this.minecartRacingSetup.getRoundMap().getColorsData().size()) {
                    this.minecartRacingSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    this.minecartRacingSetup.advanceStep(new MinecartRacingAddLaneStep(this.minecartRacingSetup));
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet minecart").build());
    }
}
