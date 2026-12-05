package ro.fr33styler.arcade.game.bomblobbers.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.bomblobbers.setup.BombLobbersSetup;

public class BombLobbersAddRedTeamSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final BombLobbersSetup bombLobbersSetup;

    public BombLobbersAddRedTeamSpawnStep(BombLobbersSetup bombLobbersSetup2) {
        this.bombLobbersSetup = bombLobbersSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the red");
        defaultUser.sendMessage("§e  team players spawn at. If you made a mistake");
        defaultUser.sendMessage("§e  click the red dye to reset. Once you're happy");
        defaultUser.sendMessage("§e  click the yellow dye to continue.");
    }

    public void b() {
        this.bombLobbersSetup.getMap16().getRedTeam().getSpawns().clear();
    }

    public void a() {
        Player player = this.bombLobbersSetup.getUser().toPlayer();
        this.bombLobbersSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.bombLobbersSetup.getMap16().getRedTeam().getPlayZone().a(location)) {
                this.bombLobbersSetup.getMap16().getRedTeam().getSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.bombLobbersSetup.getMap16().getRedTeam().getSpawns().size() + "§8)");
                if (this.bombLobbersSetup.getMap16().getRedTeam().getSpawns().size() == 1) {
                    this.e();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.bombLobbersSetup.getHotbar().a(1, () -> {
            this.b();
            player.sendMessage("§eRed team spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset red team spawns").build());
    }

    private void e() {
        this.bombLobbersSetup.getHotbar().a(2, () -> this.bombLobbersSetup.a(new BombLobbersSetBlueTeamZoneStep(this.bombLobbersSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lNext Step").build());
    }
}
