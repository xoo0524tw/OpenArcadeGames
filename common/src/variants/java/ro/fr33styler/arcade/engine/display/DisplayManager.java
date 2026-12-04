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
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class DisplayManager implements Runnable {

    private final DefaultEngine a;

    private final ViewerManager b = new DefaultViewerManager();

    private int c;

    private final List<NpcDisplay> d = new ArrayList<>();

    private final Map<Block, CommandSign> e = new HashMap<>();

    private final Map<String, LeaderboardGroup> f = new HashMap<>();

    private final List<LeaderboardToggle> g = new ArrayList<>();

    public DisplayManager(DefaultEngine var1) {
        this.a = var1;
    }

    public ViewerManager a() {
        return this.b;
    }

    public Map<String, LeaderboardGroup> b() {
        return this.f;
    }

    public List<LeaderboardToggle> c() {
        return this.g;
    }

    public void a(LeaderboardSource var1) {
        LeaderboardGroup var2 = this.f.get(var1.a().a());
        if (var2 != null) {
            var2.d().put(var1.a().b(), var1);
            this.a(var2);
        }
    }

    public void a(GameLeaderboardSettings var1) {
        LeaderboardGroup var2 = this.f.get(var1.a());
        if (var2 != null) {
            var2.d().remove(var1.b());
            this.a(var2);
        }
    }

    public void a(String var1, Location var2) {
        LeaderboardGroup var3 = new LeaderboardGroup(this.a, var1, var2);
        this.f.put(var1, var3);
        this.a.getUsers().a(var3);
    }

    public void d() {
        this.f.values().forEach(var1 -> this.a.getUsers().b(var1));
        this.f.clear();
    }

    public void e() {
        this.f.values().forEach(LeaderboardGroup::e);
    }

    public void a(String var1, LeaderboardToggleSettings var2) {
        LeaderboardToggle var3 = new LeaderboardToggle(this.a, var1, var2);
        this.g.add(var3);
        var3.f();
        this.a.getUsers().a(var3);
    }

    public void f() {
        this.g.forEach(var1 -> this.a.getUsers().b(var1));
        this.g.clear();
    }

    public void g() {
        this.g.forEach(LeaderboardToggle::f);
    }

    public void a(LeaderboardGroup var1) {
        this.g();
        this.a.getUsers().c(var1);
    }

    public void a(NpcDisplaySettings var1) {
        NpcDisplay var2 = new NpcDisplay(this.a, var1);
        this.d.add(var2);
        this.b.a(var2);
    }

    public NpcDisplay a(Location var1) {
        for (NpcDisplay var3 : this.d) {
            if (Locations.a(var3.c(), var1, 1.8)) {
                return var3;
            }
        }
        return null;
    }

    public void b(Location var1) {
        NpcDisplay var2 = this.a(var1);
        if (var2 != null) {
            this.b.b(var2);
            this.d.remove(var2);
        }
    }

    public void a(int var1, Player var2) {
        for (NpcDisplay var4 : this.d) {
            if (var4.a() == var1) {
                var4.a(var2);
                break;
            }
        }
    }

    public void a(Block var1, String var2, List<Text> var3, Context var4) {
        CommandSign var5 = new CommandSign(var1, var2, var3, var4);
        this.e.put(var1, var5);
        var5.a();
    }

    public CommandSign a(Block var1) {
        return this.e.get(var1);
    }

    public void b(Block var1) {
        this.e.remove(var1);
    }

    @Override
    public void run() {
        this.c++;
        this.d.forEach(NpcDisplay::b);
        this.e.values().forEach(CommandSign::a);
        if (this.c % VariantSettings.getEngineUpdateLeaderboardCacheInSeconds(this.a.f()) == 0) {
            this.e();
        }
    }
}
