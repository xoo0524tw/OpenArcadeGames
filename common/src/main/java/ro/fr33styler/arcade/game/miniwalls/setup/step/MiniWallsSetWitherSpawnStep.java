package ro.fr33styler.arcade.game.miniwalls.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;

public class MiniWallsSetWitherSpawnStep implements ClickSetupStep {

    private final int teamIndex;

    private final MiniWallsSetup miniWallsSetup;

    public MiniWallsSetWitherSpawnStep(int index, MiniWallsSetup miniWallsSetup2) {
        this.teamIndex = index;
        this.miniWallsSetup = miniWallsSetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.miniWallsSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the wither");
        defaultUser.sendMessage("§e  spawns at for team " + MiniWallsTeamColor.values()[this.teamIndex].name() + ".");
    }

    public void configureHotbar() {
        Player player = this.miniWallsSetup.getUser().toPlayer();
        this.miniWallsSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.miniWallsSetup.getMap().getPlayZone().contains(location)) {
                this.miniWallsSetup.getMap().getTeamSettings(MiniWallsTeamColor.values()[this.teamIndex]).setWitherSpawn(location);
                if (this.teamIndex == 3) {
                    this.miniWallsSetup.advanceStep((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    this.miniWallsSetup.advanceStep(new MiniWallsSetTeamSpawnStep(this.teamIndex + 1, this.miniWallsSetup));
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet wither spawn").build());
    }
}
