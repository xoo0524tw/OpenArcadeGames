package ro.fr33styler.arcade.engine.leaderboard.display;

import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.lang.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardEntry;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardPeriod;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.config.VariantSettings;
import ro.fr33styler.arcade.support.text.Strings;

public class LeaderboardDisplay implements Context, Viewable {

    private LeaderboardPeriod a;

    private LeaderboardSource b;

    private int c;

    private LeaderboardEntry d;

    private final Player e;

    private final Hologram f;

    private final LeaderboardGroup g;

    public LeaderboardDisplay(Player var1, LeaderboardGroup var2) {
        this.e = var1;
        this.g = var2;
        this.f = new Hologram(var2.b());
        this.a = VariantSettings.getEngineLeaderboardDefaultPosition(var2.c().f());
        this.b = (LeaderboardSource) Iterables.getFirst(var2.d().values(), null);
        this.e();
    }

    public LeaderboardGroup a() {
        return this.g;
    }

    public LeaderboardPeriod b() {
        return this.a;
    }

    public void a(LeaderboardPeriod var1) {
        this.a = var1;
        this.e();
    }

    public void a(String var1) {
        this.b = (LeaderboardSource) this.g.d().get(var1);
        this.e();
    }

    public boolean a(int var1) {
        return this.f.a(var1);
    }

    public Location c() {
        return this.f.c();
    }

    public Set<UUID> d() {
        return this.f.d();
    }

    public void a(Player var1, boolean var2) {
        this.f.a(var1, var2);
    }

    public Boolean getCondition(String var1) {
        return switch(var1) {
            case "LIFETIME" ->
                this.a == LeaderboardPeriod.LIFETIME;
            case "MONTHLY" ->
                this.a == LeaderboardPeriod.MONTHLY;
            case "WEEKLY" ->
                this.a == LeaderboardPeriod.WEEKLY;
            case "IN_TOP" ->
                this.d == null;
            default ->
                null;
        };
    }

    public String getVariable(String var1) {
        if (var1.startsWith("position_")) {
            boolean var5 = var1.endsWith("_score");
            int var6 = NumberUtils.toInt(var1.substring(9, var1.length() - (var5 ? 6 : 0))) - 1;
            LeaderboardEntry[] var4 = this.b.a(this.a);
            if (var6 < 0 || var6 >= var4.length) {
                return null;
            } else {
                return var5 ? Strings.b(var4[var6].score(), 3) : this.b(var4[var6].name());
            }
        } else {
            return switch(var1) {
                case "type" ->
                    this.b.b();
                case "mode" ->
                    this.b.c();
                case "time" ->
                    this.a.a(this.a().c().g());
                case "viewer_rank" ->
                    this.d == null ? null : Strings.b(this.c, 3);
                case "viewer_name" ->
                    this.d == null ? null : this.b(this.d.name());
                case "viewer_score" ->
                    this.d == null ? null : Strings.b(this.d.score(), 3);
                default ->
                    null;
            };
        }
    }

    private String b(String var1) {
        DefaultEngine var2 = this.g.c();
        if (VariantSettings.getEngineLeaderboardWithPapiSupport(var2.f()) && var2.m()) {
            OfflinePlayer var3 = Bukkit.getOfflinePlayer(var1);
            String var4 = var2.g().ad();
            return Strings.d(var2.n().a(var3, var4.replace("%name%", var1)));
        } else {
            return var1;
        }
    }

    public void e() {
        this.c = 0;
        this.d = null;
        if (this.b != null && VariantSettings.getEngineLeaderboardViewerPosition(this.a().c().f())) {
            this.b.a(this.e, this.a, (var1, var2) -> {
                if (var2 > 10) {
                    this.c = var2;
                    this.d = var1;
                }
            });
        }
    }

    public void a(ServerPlatform var1, List<Text> var2) {
        if (this.b == null) {
            this.f.a(var1, new String[] { ChatColor.RED + "No modes found!" });
        } else {
            this.f.a(var1, TextRenderer.a(var2, this));
        }
    }
}
