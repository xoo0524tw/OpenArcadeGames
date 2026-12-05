package ro.fr33styler.arcade.game.quake.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.quake.setup.QuakeSetup;

public class QuakeAddPlayerSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final QuakeSetup quakeSetup;

    public QuakeAddPlayerSpawnStep(QuakeSetup quakeSetup2) {
        this.quakeSetup = quakeSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.quakeSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void b() {
        this.quakeSetup.getMap37().getSpawns().clear();
    }

    public void a() {
        Player player = this.quakeSetup.getUser().toPlayer();
        this.quakeSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.quakeSetup.getMap37().getPlayZone().a(location)) {
                this.quakeSetup.getMap37().getSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.quakeSetup.getMap37().getSpawns().size() + "§8)");
                if (this.quakeSetup.getMap37().getSpawns().size() == 1) {
                    this.e();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.quakeSetup.getHotbar().a(1, () -> {
            this.quakeSetup.getMap37().getSpawns().clear();
            player.sendMessage("§eSpawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset spawns").build());
    }

    private void e() {
        this.quakeSetup.getHotbar().a(2, () -> this.quakeSetup.a((ro.fr33styler.arcade.engine.setup.SetupStep) null), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lFinish Setup").build());
    }
}
