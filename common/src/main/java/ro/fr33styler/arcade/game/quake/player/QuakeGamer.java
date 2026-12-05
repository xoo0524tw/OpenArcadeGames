package ro.fr33styler.arcade.game.quake.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;
import ro.fr33styler.arcade.support.text.Strings;

public class QuakeGamer extends BaseGamer {

    private int b;

    private int c;

    private int d;

    private int e;

    private final QuakeGame game;

    public QuakeGamer(QuakeGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public QuakeGame getGame() {
        return this.game;
    }

    public int m() {
        return this.b;
    }

    public void c(int index) {
        this.b = index;
    }

    public int n() {
        return this.c;
    }

    public void d(int index) {
        this.c = index;
    }

    public int o() {
        return this.d;
    }

    public void e(int index) {
        this.d = index;
    }

    public int q() {
        return this.e;
    }

    public void f(int index) {
        this.e = index;
    }

    private void s() {
        QuakeStatistics quakeStatistics = this.game.getManager().getData(this.getUUID());
        if (quakeStatistics.a()) {
            quakeStatistics.a(quakeStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                quakeStatistics.d(quakeStatistics.getCurrentWinStreak() + 1);
                if (quakeStatistics.getWinStreak() < quakeStatistics.getCurrentWinStreak()) {
                    quakeStatistics.c(quakeStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                quakeStatistics.d(0);
            }
            quakeStatistics.b(quakeStatistics.getLoses() + this.getLoses());
            quakeStatistics.e(quakeStatistics.d() + this.b);
            quakeStatistics.f(quakeStatistics.e() + this.c);
            this.b(quakeStatistics.getMap());
            this.game.getManager().getStorage().e().b(quakeStatistics);
            this.game.getManager().getStorage().e().a(this);
        }
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "kills" ->
                String.valueOf(this.b);
            case "shot_cooldown_bar" ->
                Strings.a('■', 10, (double) this.d / this.game.getSettings().getShotCooldown());
            case "shot_remaining" ->
                Strings.a(this.d / 20.0F, 1);
            case "dash_remaining" ->
                Strings.a(this.e / 20.0F, 1);
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            QuakeGamer[] quakeGamers = this.game.getGamers8();
            if (quakeGamers == null) {
                return null;
            }
            if (quakeGamers.length <= 3) {
                return true;
            }
            for (int index = 0; index < 3; index++) {
                if (quakeGamers[index] == this) {
                    return true;
                }
            }
            return false;
        } else {
            return text.equals("HAS_DASH") ? this.e > 0 : super.getCondition(text);
        }
    }

    public void r() {
        if (!this.f()) {
            double doubleVal = 0.0;
            Location location = null;
            Location location2 = this.player.getLocation();
            for (QuakeGamer quakeGamer : this.game.getGamers()) {
                if (quakeGamer != this && quakeGamer.toPlayer().getWorld() == this.player.getWorld()) {
                    Location location3 = quakeGamer.toPlayer().getLocation();
                    double doubleVal2 = location3.distanceSquared(location2);
                    if (location == null || doubleVal > doubleVal2) {
                        doubleVal = doubleVal2;
                        location = location3;
                    }
                }
            }
            if (location != null) {
                this.player.setCompassTarget(location);
            }
        }
    }

    @Override
    public void leave() {
        this.s();
        this.game.getGamers().b(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying() && this.game.getGamers().a() == 1) {
            for (QuakeGamer quakeGamer : this.game.getGamers()) {
                if (!quakeGamer.f()) {
                    quakeGamer.c(this.game.getSettings().getKillsToWin());
                }
            }
            this.game.w();
        }
        super.leave();
    }
}
