package ro.fr33styler.arcade.game.blockparty.setup.step;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ClickSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

public class BlockPartyAddPlayerSpawnStep implements ClickSetupStep, RepeatableSetupStep {

    private final BlockPartySetup blockPartySetup;

    public BlockPartyAddPlayerSpawnStep(BlockPartySetup blockPartySetup2) {
        this.blockPartySetup = blockPartySetup2;
    }

    public void sendInstructions() {
        DefaultUser defaultUser = this.blockPartySetup.getUser();
        defaultUser.sendMessage("§e  Click the green dye to set where the players");
        defaultUser.sendMessage("§e  spawn at. If you made a mistake click the");
        defaultUser.sendMessage("§e  red dye to reset. Once you're happy click the");
        defaultUser.sendMessage("§e  yellow dye to continue.");
    }

    public void onUndo() {
        this.blockPartySetup.getMap().getSpawns().clear();
    }

    public void configureHotbar() {
        Player player = this.blockPartySetup.getUser().toPlayer();
        this.blockPartySetup.getHotbar().setSlot(0, () -> {
            Location location = player.getLocation();
            if (this.blockPartySetup.getMap().getPlayZone().contains(location)) {
                this.blockPartySetup.getMap().getSpawns().add(location);
                player.sendMessage("§eSpawn location added. §8(§b" + this.blockPartySetup.getMap().getSpawns().size() + "§8)");
                if (this.blockPartySetup.getMap().getSpawns().size() == 1) {
                    this.addNextStepButton();
                }
            } else {
                player.sendMessage("§cMust be inside the Play Zone!");
            }
        }, new ItemBuilder(ArcadeMaterial.LIME_DYE).setDisplayName("§a§lAdd spawn").build());
        this.blockPartySetup.getHotbar().setSlot(1, () -> {
            this.blockPartySetup.getHotbar().setSlot(2, null, null);
            this.blockPartySetup.getMap().getSpawns().clear();
            player.sendMessage("§eSpawns have been reset!");
        }, new ItemBuilder(ArcadeMaterial.RED_DYE).setDisplayName("§c§lReset spawns").build());
    }

    private void addNextStepButton() {
        this.blockPartySetup.getHotbar().setSlot(2, () -> this.blockPartySetup.advanceStep(new BlockPartySetFloorZoneStep(this.blockPartySetup)), new ItemBuilder(ArcadeMaterial.YELLOW_DYE).setDisplayName("§e§lGo to the next step").build());
    }
}
