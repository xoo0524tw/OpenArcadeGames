package ro.fr33styler.arcade.game.templerun.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.templerun.setup.TempleRunSetup;

public class TempleRunAddCoinSpawnStep implements ClickSetupStep {

    private final TempleRunSetup templeRunSetup;

    public TempleRunAddCoinSpawnStep(TempleRunSetup templeRunSetup2) {
        this.templeRunSetup = templeRunSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.templeRunSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the coins");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void a() {
        Player player = this.templeRunSetup.getUser().toPlayer();
        this.templeRunSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.templeRunSetup.getMap39().getPlayZone().a(location)) {
                this.templeRunSetup.getMap39().getCoinLocations().add(location);
                player.sendMessage("§eDrop location added. §8(§b" + this.templeRunSetup.getMap39().getCoinLocations().size() + "§8)");
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd coin").build());
        this.templeRunSetup.getHotbar().a(1, () -> {
            this.templeRunSetup.getMap39().getCoinLocations().clear();
            player.sendMessage("§eCoin spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset coin spawns").build());
        this.templeRunSetup.getHotbar().a(2, () -> this.templeRunSetup.a(new TempleRunSetFinishZoneStep(this.templeRunSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§e§lGo to the next step").build());
    }
}
