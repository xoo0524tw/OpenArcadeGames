package ro.fr33styler.arcade.game.templerun.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup;
import ro.fr33styler.arcade.game.templerun.statistics.TempleRunStatistics;
import ro.fr33styler.arcade.support.text.Strings;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import ro.fr33styler.arcade.platform.audio.VariantSounds;

public class TempleRunGamer extends BaseGamer {

    private int b;

    private int c;

    private int d;

    private int e = 1;

    private TempleRunPowerup f;

    private boolean g;

    private Location h;

    private double i;

    private final Set<UUID> j = new HashSet<>();

    private final Set<UUID> k = new HashSet<>();

    private final TempleRunGame l;

    public TempleRunGamer(TempleRunGame var1, DefaultUser var2) {
        super(var2);
        this.l = var1;
    }

    public TempleRunGame getGame() {
        return this.l;
    }

    public int m() {
        return this.e;
    }

    public void c(int var1) {
        this.e = var1;
    }

    public int n() {
        return this.b;
    }

    public void d(int var1) {
        this.b = var1;
    }

    public int o() {
        return this.c;
    }

    public void e(int var1) {
        this.c = var1;
    }

    public int q() {
        return this.d;
    }

    public void f(int var1) {
        this.d = var1;
    }

    public Location r() {
        return this.h;
    }

    public void b(Location var1) {
        this.h = var1;
    }

    public boolean s() {
        return this.g;
    }

    public void c(boolean var1) {
        this.g = var1;
    }

    public TempleRunPowerup t() {
        return this.f;
    }

    public void a(TempleRunPowerup var1) {
        this.f = var1;
        if (var1 != null) {
            this.a(VariantSounds.cueEntityPlayerLevelup(), 1.0F, 1.0F);
            this.a(this.l.e().ak());
        }
    }

    public Set<UUID> u() {
        return this.j;
    }

    public Set<UUID> v() {
        return this.k;
    }

    public double w() {
        return this.i;
    }

    public void a(double var1) {
        this.i = var1;
    }

    public String x() {
        return this.g ? String.valueOf(this.e) : Strings.a(this.w(), 1) + "%";
    }

    private void y() {
        TempleRunStatistics var1 = this.l.getManager().getData(this.getUUID());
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
            var1.e(var1.d() + this.d);
            var1.f(var1.e() + this.b);
            this.b(var1.b());
            this.l.getManager().BAsBombLobbersStorage().e().b(var1);
            this.l.getManager().BAsBombLobbersStorage().e().a(this);
        }
    }

    @Override
    public String getVariable(String var1) {
        return switch(var1) {
            case "coins_collected" ->
                String.valueOf(this.b);
            case "attempts" ->
                String.valueOf(this.d);
            case "power_up" ->
                this.f == null ? null : this.f.a(this.l.e());
            case "position" ->
                this.x();
            case "power_up_percentage_bar" ->
                this.f == null ? null : Strings.a('▊', 10, this.f.a());
            default ->
                super.getVariable(var1);
        };
    }

    @Override
    public Boolean getCondition(String var1) {
        if (var1.equals("IN_TOP")) {
            TempleRunGamer[] var2 = this.l.v();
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
            return var1.equals("POWER_UP") ? this.f != null : super.getCondition(var1);
        }
    }

    @Override
    public void leave() {
        this.y();
        this.l.getGamers().b(this);
        if (this.l.getPhase() == this.l.getPhaseLifecycle().getPlaying()) {
            this.l.y();
        }
        super.leave();
    }
}
