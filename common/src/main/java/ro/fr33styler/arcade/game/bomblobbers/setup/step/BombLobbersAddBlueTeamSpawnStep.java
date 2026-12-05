package ro.fr33styler.arcade.game.bomblobbers.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.engine.setup.SetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersAddBlueTeamSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final BombLobbersSetup bombLobbersSetup;

    public BombLobbersAddBlueTeamSpawnStep(BombLobbersSetup bombLobbersSetup2) {
        this.bombLobbersSetup = bombLobbersSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the blue");
        defaultUser.sendMessage("§e  team players spawn at. If you made a mistake");
        defaultUser.sendMessage("§e  click the red dye to reset. Once you're happy");
        defaultUser.sendMessage("§e  click the yellow dye to continue.");
    }

    public void b() {
        this.bombLobbersSetup.getMap16().getBlueTeam().getSpawns().clear();
    }

    public void a() {
        Player player = this.bombLobbersSetup.getUser().toPlayer();
        this.bombLobbersSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.bombLobbersSetup.getMap16().getBlueTeam().getPlayZone().a(location)) {
                this.bombLobbersSetup.getMap16().getBlueTeam().getSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.bombLobbersSetup.getMap16().getBlueTeam().getSpawns().size() + "§8)");
                if (this.bombLobbersSetup.getMap16().getBlueTeam().getSpawns().size() == 1) {
                    this.e();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.bombLobbersSetup.getHotbar().a(1, () -> {
            this.b();
            player.sendMessage("§eBlue team spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset blue team spawns").build());
    }

    private void e() {
        this.bombLobbersSetup.getHotbar().a(2, () -> this.bombLobbersSetup.a((ro.fr33styler.arcade.engine.setup.SetupStep) null), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lFinish setup").build());
    }
}
