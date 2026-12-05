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

    private final int a;

    private final MiniWallsSetup miniWallsSetup;

    public MiniWallsSetWitherSpawnStep(int index, MiniWallsSetup miniWallsSetup2) {
        this.a = index;
        this.miniWallsSetup = miniWallsSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.miniWallsSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the wither");
        defaultUser.sendMessage("§e  spawns at for team " + MiniWallsTeamColor.values()[this.a].name() + ".");
    }

    public void a() {
        Player player = this.miniWallsSetup.getUser().toPlayer();
        this.miniWallsSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.miniWallsSetup.getMap17().getPlayZone().a(location)) {
                this.miniWallsSetup.getMap17().a(MiniWallsTeamColor.values()[this.a]).setWitherSpawn(location);
                if (this.a == 3) {
                    this.miniWallsSetup.a((ro.fr33styler.arcade.engine.setup.SetupStep) null);
                } else {
                    this.miniWallsSetup.a(new MiniWallsSetTeamSpawnStep(this.a + 1, this.miniWallsSetup));
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lSet wither spawn").build());
    }
}
