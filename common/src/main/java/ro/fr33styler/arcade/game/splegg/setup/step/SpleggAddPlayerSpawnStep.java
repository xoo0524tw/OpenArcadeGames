package ro.fr33styler.arcade.game.splegg.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.splegg.setup.SpleggSetup;

public class SpleggAddPlayerSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final SpleggSetup spleggSetup;

    public SpleggAddPlayerSpawnStep(SpleggSetup spleggSetup2) {
        this.spleggSetup = spleggSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.spleggSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void b() {
        this.spleggSetup.getMap38().getSpawn().clear();
    }

    public void a() {
        Player player = this.spleggSetup.getUser().toPlayer();
        this.spleggSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.spleggSetup.getMap38().getPlayZone().a(location)) {
                this.spleggSetup.getMap38().getSpawn().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.spleggSetup.getMap38().getSpawn().size() + "§8)");
                if (this.spleggSetup.getMap38().getSpawn().size() == 1) {
                    this.e();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.spleggSetup.getHotbar().a(1, () -> {
            this.spleggSetup.getMap38().getSpawn().clear();
            player.sendMessage("§eSpawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset spawns").build());
    }

    private void e() {
        this.spleggSetup.getHotbar().a(2, () -> this.spleggSetup.a((ro.fr33styler.arcade.engine.setup.SetupStep) null), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lFinish Setup").build());
    }
}
