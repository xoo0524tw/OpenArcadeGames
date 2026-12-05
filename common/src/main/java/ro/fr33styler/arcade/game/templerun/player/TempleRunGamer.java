package ro.fr33styler.arcade.game.templerun.player;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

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

public class TempleRunGamer extends BaseGamer {

    private int b;

    private int c;

    private int d;

    private int e = 1;

    private TempleRunPowerup templeRunPowerup;

    private boolean g;

    private Location location;

    private double i;

    private final Set<UUID> j = new HashSet<>();

    private final Set<UUID> k = new HashSet<>();

    private final TempleRunGame game;

    public TempleRunGamer(TempleRunGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public TempleRunGame getGame() {
        return this.game;
    }

    public int m() {
        return this.e;
    }

    public void c(int index) {
        this.e = index;
    }

    public int n() {
        return this.b;
    }

    public void d(int index) {
        this.b = index;
    }

    public int o() {
        return this.c;
    }

    public void e(int index) {
        this.c = index;
    }

    public int q() {
        return this.d;
    }

    public void f(int index) {
        this.d = index;
    }

    public Location getLocation7() {
        return this.location;
    }

    public void setLocation7(Location location2) {
        this.location = location2;
    }

    public boolean s() {
        return this.g;
    }

    public void c(boolean flag) {
        this.g = flag;
    }

    public TempleRunPowerup getTempleRunPowerup() {
        return this.templeRunPowerup;
    }

    public void a(TempleRunPowerup templeRunPowerup2) {
        this.templeRunPowerup = templeRunPowerup2;
        if (templeRunPowerup2 != null) {
            this.playSound(ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
            this.a(this.game.getMessages().getPowerUpActivated());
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

    public void a(double doubleVal) {
        this.i = doubleVal;
    }

    public String x() {
        return this.g ? String.valueOf(this.e) : Strings.a(this.w(), 1) + "%";
    }

    private void y() {
        TempleRunStatistics templeRunStatistics = this.game.getManager().getData(this.getUUID());
        if (templeRunStatistics.a()) {
            templeRunStatistics.a(templeRunStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                templeRunStatistics.d(templeRunStatistics.getCurrentWinStreak() + 1);
                if (templeRunStatistics.getWinStreak() < templeRunStatistics.getCurrentWinStreak()) {
                    templeRunStatistics.c(templeRunStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                templeRunStatistics.d(0);
            }
            templeRunStatistics.b(templeRunStatistics.getLoses() + this.getLoses());
            templeRunStatistics.e(templeRunStatistics.d() + this.d);
            templeRunStatistics.f(templeRunStatistics.e() + this.b);
            this.b(templeRunStatistics.getMap());
            this.game.getManager().getStorage().e().b(templeRunStatistics);
            this.game.getManager().getStorage().e().a(this);
        }
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "coins_collected" ->
                String.valueOf(this.b);
            case "attempts" ->
                String.valueOf(this.d);
            case "power_up" ->
                this.templeRunPowerup == null ? null : this.templeRunPowerup.a(this.game.getMessages());
            case "position" ->
                this.x();
            case "power_up_percentage_bar" ->
                this.templeRunPowerup == null ? null : Strings.a('▊', 10, this.templeRunPowerup.a());
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            TempleRunGamer[] templeRunGamers = this.game.getGamers12();
            if (templeRunGamers == null) {
                return null;
            }
            if (templeRunGamers.length <= 3) {
                return true;
            }
            for (int index = 0; index < 3; index++) {
                if (templeRunGamers[index] == this) {
                    return true;
                }
            }
            return false;
        } else {
            return text.equals("POWER_UP") ? this.templeRunPowerup != null : super.getCondition(text);
        }
    }

    @Override
    public void leave() {
        this.y();
        this.game.getGamers().b(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.y();
        }
        super.leave();
    }
}
