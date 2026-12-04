package ro.fr33styler.arcade.game.quake.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;
import ro.fr33styler.arcade.platform.config.VariantSettings;
import ro.fr33styler.arcade.support.text.Strings;

public class QuakeGamer extends BaseGamer {

    private int b;

    private int c;

    private int d;

    private int e;

    private final QuakeGame f;

    public QuakeGamer(QuakeGame var1, DefaultUser var2) {
        super(var2);
        this.f = var1;
    }

    public QuakeGame getGame() {
        return this.f;
    }

    public int m() {
        return this.b;
    }

    public void c(int var1) {
        this.b = var1;
    }

    public int n() {
        return this.c;
    }

    public void d(int var1) {
        this.c = var1;
    }

    public int o() {
        return this.d;
    }

    public void e(int var1) {
        this.d = var1;
    }

    public int q() {
        return this.e;
    }

    public void f(int var1) {
        this.e = var1;
    }

    private void s() {
        QuakeStatistics var1 = this.f.getManager().getData(this.getUUID());
        if (var1.a()) {
            var1.a(var1.getWins() + this.getWins());
            if (this.getWins() > 0) {
                var1.d(var1.getCurrentWinStreak() + 1);
                if (var1.getWinStreak() < var1.getCurrentWinStreak()) {
                    var1.c(var1.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                var1.d(0);
            }
            var1.b(var1.getLoses() + this.getLoses());
            var1.e(var1.d() + this.b);
            var1.f(var1.e() + this.c);
            this.b(var1.b());
            this.f.getManager().BAsBombLobbersStorage().e().b(var1);
            this.f.getManager().BAsBombLobbersStorage().e().a(this);
        }
    }

    @Override
    public String getVariable(String var1) {
        return switch(var1) {
            case "kills" ->
                String.valueOf(this.b);
            case "shot_cooldown_bar" ->
                Strings.a('■', 10, (double) this.d / VariantSettings.getQuakeShotCooldown(this.f.AAsBlockPartySettings()));
            case "shot_remaining" ->
                Strings.a(this.d / 20.0F, 1);
            case "dash_remaining" ->
                Strings.a(this.e / 20.0F, 1);
            default ->
                super.getVariable(var1);
        };
    }

    @Override
    public Boolean getCondition(String var1) {
        if (var1.equals("IN_TOP")) {
            QuakeGamer[] var2 = this.f.u();
            if (var2 == null) {
                return null;
            }
            if (var2.length <= 3) {
                return true;
            }
            for (int var3 = 0; var3 < 3; var3++) {
                if (var2[var3] == this) {
                    return true;
                }
            }
            return false;
        } else {
            return var1.equals("HAS_DASH") ? this.e > 0 : super.getCondition(var1);
        }
    }

    public void r() {
        if (!this.f()) {
            double var1 = 0.0;
            Location var3 = null;
            Location var4 = this.a.getLocation();
            for (QuakeGamer var6 : this.f.getGamers()) {
                if (var6 != this && var6.toPlayer().getWorld() == this.a.getWorld()) {
                    Location var7 = var6.toPlayer().getLocation();
                    double var8 = var7.distanceSquared(var4);
                    if (var3 == null || var1 > var8) {
                        var1 = var8;
                        var3 = var7;
                    }
                }
            }
            if (var3 != null) {
                this.a.setCompassTarget(var3);
            }
        }
    }

    @Override
    public void leave() {
        this.s();
        this.f.getGamers().b(this);
        if (this.f.getPhase() == this.f.getPhaseLifecycle().getPlaying() && this.f.getGamers().a() == 1) {
            for (QuakeGamer var2 : this.f.getGamers()) {
                if (!var2.f()) {
                    var2.c(VariantSettings.getQuakeKillsToWin(this.f.AAsBlockPartySettings()));
                }
            }
            this.f.w();
        }
        super.leave();
    }
}
