package ro.fr33styler.arcade.engine.display;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.npc.NpcDisplay;
import ro.fr33styler.arcade.engine.display.npc.config.NpcDisplaySettings;
import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.sign.CommandSign;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.world.location.Locations;

public class DisplayManager implements Runnable {

    private final DefaultEngine engine;

    private final ViewerManager viewers = new DefaultViewerManager();

    private int tickCounter;

    private final List<NpcDisplay> npcDisplays = new ArrayList<>();

    private final Map<Block, CommandSign> commandSigns = new HashMap<>();

    private final Map<String, LeaderboardGroup> leaderboardGroups = new HashMap<>();

    private final List<LeaderboardToggle> leaderboardToggles = new ArrayList<>();

    public DisplayManager(DefaultEngine engine2) {
        this.engine = engine2;
    }

    public ViewerManager getViewers() {
        return this.viewers;
    }

    public Map<String, LeaderboardGroup> getLeaderboardGroups() {
        return this.leaderboardGroups;
    }

    public List<LeaderboardToggle> getLeaderboardToggles() {
        return this.leaderboardToggles;
    }

    public void registerLeaderboardSource(LeaderboardSource leaderboardSource) {
        LeaderboardGroup leaderboardGroup = this.leaderboardGroups.get(leaderboardSource.getSettings().getId());
        if (leaderboardGroup != null) {
            leaderboardGroup.getMap().put(leaderboardSource.getSettings().getMode(), leaderboardSource);
            this.updateLeaderboardGroup(leaderboardGroup);
        }
    }

    public void unregisterLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
        LeaderboardGroup leaderboardGroup = this.leaderboardGroups.get(gameLeaderboardSettings.getId());
        if (leaderboardGroup != null) {
            leaderboardGroup.getMap().remove(gameLeaderboardSettings.getMode());
            this.updateLeaderboardGroup(leaderboardGroup);
        }
    }

    public void addLeaderboardGroup(String text, Location location) {
        LeaderboardGroup leaderboardGroup = new LeaderboardGroup(this.engine, text, location);
        this.leaderboardGroups.put(text, leaderboardGroup);
        this.engine.getUsers().addLeaderboardGroup(leaderboardGroup);
    }

    public void clearLeaderboardGroups() {
        this.leaderboardGroups.values().forEach(leaderboardGroup -> this.engine.getUsers().removeLeaderboardGroup(leaderboardGroup));
        this.leaderboardGroups.clear();
    }

    public void refreshLeaderboardGroups() {
        this.leaderboardGroups.values().forEach(LeaderboardGroup::refresh);
    }

    public void addLeaderboardToggle(String text, LeaderboardToggleSettings leaderboardToggleSettings) {
        LeaderboardToggle leaderboardToggle = new LeaderboardToggle(this.engine, text, leaderboardToggleSettings);
        this.leaderboardToggles.add(leaderboardToggle);
        leaderboardToggle.refreshAvailableModes();
        this.engine.getUsers().addLeaderboardToggle(leaderboardToggle);
    }

    public void clearLeaderboardToggles() {
        this.leaderboardToggles.forEach(leaderboardToggle -> this.engine.getUsers().removeLeaderboardToggle(leaderboardToggle));
        this.leaderboardToggles.clear();
    }

    public void refreshLeaderboardToggles() {
        this.leaderboardToggles.forEach(LeaderboardToggle::refreshAvailableModes);
    }

    public void updateLeaderboardGroup(LeaderboardGroup leaderboardGroup) {
        this.refreshLeaderboardToggles();
        this.engine.getUsers().refreshLeaderboardGroup(leaderboardGroup);
    }

    public void addNpcDisplay(NpcDisplaySettings npcDisplaySettings) {
        NpcDisplay npcDisplay = new NpcDisplay(this.engine, npcDisplaySettings);
        this.npcDisplays.add(npcDisplay);
        this.viewers.register(npcDisplay);
    }

    public NpcDisplay getNpcDisplay(Location location) {
        for (NpcDisplay npcDisplay : this.npcDisplays) {
            if (Locations.isNear(npcDisplay.getLocation(), location, 1.8)) {
                return npcDisplay;
            }
        }
        return null;
    }

    public void removeNpcDisplay(Location location) {
        NpcDisplay npcDisplay = this.getNpcDisplay(location);
        if (npcDisplay != null) {
            this.viewers.unregister(npcDisplay);
            this.npcDisplays.remove(npcDisplay);
        }
    }

    public void handleNpcInteract(int index, Player player) {
        for (NpcDisplay npcDisplay : this.npcDisplays) {
            if (npcDisplay.getEntityId() == index) {
                npcDisplay.executeCommand(player);
                break;
            }
        }
    }

    public void addCommandSign(Block block, String text, List<Text> list, Context context) {
        CommandSign commandSign = new CommandSign(block, text, list, context);
        this.commandSigns.put(block, commandSign);
        commandSign.update();
    }

    public CommandSign getCommandSign(Block block) {
        return this.commandSigns.get(block);
    }

    public void removeCommandSign(Block block) {
        this.commandSigns.remove(block);
    }

    @Override
    public void run() {
        this.tickCounter++;
        this.npcDisplays.forEach(NpcDisplay::updateHologram);
        this.commandSigns.values().forEach(CommandSign::update);
        if (this.tickCounter % this.engine.getSettings().getUpdateLeaderboardCacheInSeconds() == 0) {
            this.refreshLeaderboardGroups();
        }
    }
}
