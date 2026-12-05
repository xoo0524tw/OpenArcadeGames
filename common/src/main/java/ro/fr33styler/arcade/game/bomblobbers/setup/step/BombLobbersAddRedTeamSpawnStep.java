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

    public void sendInstructions() {
        DefaultUser defaultUser = this.bombLobbersSetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the red");
        defaultUser.sendMessage("§e  team players spawn at. If you made a mistake");
        defaultUser.sendMessage("§e  click the red dye to reset. Once you're happy");
        defaultUser.sendMessage("§e  click the yellow dye to continue.");
    }

    public void onUndo() {
        this.bombLobbersSetup.getMap().getRedTeam().getSpawns().clear();
    }

    public void configureHotbar() {
        Player player = this.bombLobbersSetup.getUser().toPlayer();
        this.bombLobbersSetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.bombLobbersSetup.getMap().getRedTeam().getPlayZone().contains(location)) {
                this.bombLobbersSetup.getMap().getRedTeam().getSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.bombLobbersSetup.getMap().getRedTeam().getSpawns().size() + "§8)");
                if (this.bombLobbersSetup.getMap().getRedTeam().getSpawns().size() == 1) {
                    this.addNextStepButton();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.bombLobbersSetup.getHotbar().setSlot(1, () -> {
            this.onUndo();
            player.sendMessage("§eRed team spawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset red team spawns").build());
    }

    private void addNextStepButton() {
        this.bombLobbersSetup.getHotbar().setSlot(2, () -> this.bombLobbersSetup.advanceStep(new BombLobbersSetBlueTeamZoneStep(this.bombLobbersSetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§a§lNext Step").build());
    }
}
