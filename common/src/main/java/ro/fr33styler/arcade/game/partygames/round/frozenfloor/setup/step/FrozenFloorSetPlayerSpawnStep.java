package ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.FrozenFloorSetup;

public class FrozenFloorSetPlayerSpawnStep implements ClickSetupStep {

    private final FrozenFloorSetup frozenFloorSetup;

    public FrozenFloorSetPlayerSpawnStep(FrozenFloorSetup frozenFloorSetup2) {
        this.frozenFloorSetup = frozenFloorSetup2;
    }

    public void c() {
        DefaultUser defaultUser = this.frozenFloorSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  are teleported to on game start.");
    }

    public void a() {
        Player player = this.frozenFloorSetup.getUser().toPlayer();
        this.frozenFloorSetup.getHotbar().a(0, () -> {
            Location location = player.getLocation();
            if (this.frozenFloorSetup.i().getPlayZone().a(location)) {
                this.frozenFloorSetup.i().getSpawns().add(location);
                player.sendMessage("§eSpawn added! §8(§b" + this.frozenFloorSetup.i().getSpawns().size() + "§8)");
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.frozenFloorSetup.getHotbar().a(1, () -> {
            this.frozenFloorSetup.i().getSpawns().clear();
            player.sendMessage("§eSpawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset spawns").build());
        this.frozenFloorSetup.getHotbar().a(2, () -> this.frozenFloorSetup.a(new FrozenFloorSetFloorZoneStep(this.frozenFloorSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§e§lGo to the next step").build());
    }
}
