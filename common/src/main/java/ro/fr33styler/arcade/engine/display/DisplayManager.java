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

    private int c;

    private final List<NpcDisplay> d = new ArrayList<>();

    private final Map<Block, CommandSign> e = new HashMap<>();

    private final Map<String, LeaderboardGroup> f = new HashMap<>();

    private final List<LeaderboardToggle> g = new ArrayList<>();

    public DisplayManager(DefaultEngine engine2) {
        this.engine = engine2;
    }

    public ViewerManager getViewers() {
        return this.viewers;
    }

    public Map<String, LeaderboardGroup> b() {
        return this.f;
    }

    public List<LeaderboardToggle> c() {
        return this.g;
    }

    public void a(LeaderboardSource leaderboardSource) {
        LeaderboardGroup leaderboardGroup = this.f.get(leaderboardSource.getSettings().getId());
        if (leaderboardGroup != null) {
            leaderboardGroup.getMap().put(leaderboardSource.getSettings().getMode(), leaderboardSource);
            this.a(leaderboardGroup);
        }
    }

    public void a(GameLeaderboardSettings gameLeaderboardSettings) {
        LeaderboardGroup leaderboardGroup = this.f.get(gameLeaderboardSettings.getId());
        if (leaderboardGroup != null) {
            leaderboardGroup.getMap().remove(gameLeaderboardSettings.getMode());
            this.a(leaderboardGroup);
        }
    }

    public void a(String text, Location location) {
        LeaderboardGroup leaderboardGroup = new LeaderboardGroup(this.engine, text, location);
        this.f.put(text, leaderboardGroup);
        this.engine.getUsers().a(leaderboardGroup);
    }

    public void d() {
        this.f.values().forEach(leaderboardGroup -> this.engine.getUsers().b(leaderboardGroup));
        this.f.clear();
    }

    public void e() {
        this.f.values().forEach(LeaderboardGroup::e);
    }

    public void a(String text, LeaderboardToggleSettings leaderboardToggleSettings) {
        LeaderboardToggle leaderboardToggle = new LeaderboardToggle(this.engine, text, leaderboardToggleSettings);
        this.g.add(leaderboardToggle);
        leaderboardToggle.f();
        this.engine.getUsers().a(leaderboardToggle);
    }

    public void f() {
        this.g.forEach(leaderboardToggle -> this.engine.getUsers().b(leaderboardToggle));
        this.g.clear();
    }

    public void g() {
        this.g.forEach(LeaderboardToggle::f);
    }

    public void a(LeaderboardGroup leaderboardGroup) {
        this.g();
        this.engine.getUsers().c(leaderboardGroup);
    }

    public void a(NpcDisplaySettings npcDisplaySettings) {
        NpcDisplay npcDisplay = new NpcDisplay(this.engine, npcDisplaySettings);
        this.d.add(npcDisplay);
        this.viewers.a(npcDisplay);
    }

    public NpcDisplay a(Location location) {
        for (NpcDisplay npcDisplay : this.d) {
            if (Locations.a(npcDisplay.getLocation(), location, 1.8)) {
                return npcDisplay;
            }
        }
        return null;
    }

    public void b(Location location) {
        NpcDisplay npcDisplay = this.a(location);
        if (npcDisplay != null) {
            this.viewers.b(npcDisplay);
            this.d.remove(npcDisplay);
        }
    }

    public void a(int index, Player player) {
        for (NpcDisplay npcDisplay : this.d) {
            if (npcDisplay.a() == index) {
                npcDisplay.a(player);
                break;
            }
        }
    }

    public void a(Block block, String text, List<Text> list, Context context) {
        CommandSign commandSign = new CommandSign(block, text, list, context);
        this.e.put(block, commandSign);
        commandSign.a();
    }

    public CommandSign a(Block block) {
        return this.e.get(block);
    }

    public void b(Block block) {
        this.e.remove(block);
    }

    @Override
    public void run() {
        this.c++;
        this.d.forEach(NpcDisplay::b);
        this.e.values().forEach(CommandSign::a);
        if (this.c % this.engine.getSettings().getUpdateLeaderboardCacheInSeconds() == 0) {
            this.e();
        }
    }
}
