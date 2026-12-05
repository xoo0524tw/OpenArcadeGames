package ro.fr33styler.arcade.game.splegg.player;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;

public class SpleggGamer extends BaseGamer {

    private int b;

    private int c;

    private int d = 1;

    private int e;

    private final SpleggGame game;

    public SpleggGamer(SpleggGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public SpleggGame getGame() {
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

    public int q() {
        return this.e;
    }

    public void e(int index) {
        this.e = index;
    }

    private void s() {
        SpleggStatistics spleggStatistics = this.game.getManager().getData(this.getUUID());
        if (spleggStatistics.a()) {
            spleggStatistics.a(spleggStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                spleggStatistics.d(spleggStatistics.getCurrentWinStreak() + 1);
                if (spleggStatistics.getWinStreak() < spleggStatistics.getCurrentWinStreak()) {
                    spleggStatistics.c(spleggStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                spleggStatistics.d(0);
            }
            spleggStatistics.b(spleggStatistics.getLoses() + this.getLoses());
            spleggStatistics.e(spleggStatistics.d() + this.b);
            spleggStatistics.f(spleggStatistics.e() + this.c);
            this.b(spleggStatistics.getMap());
            this.game.getManager().getStorage().e().b(spleggStatistics);
            this.game.getManager().getStorage().e().a(this);
        }
    }

    public void r() {
        this.b(this.getLoses() + 1);
        this.b(true);
        this.game.getSpectatorTeam().addEntry(this.player.getName());
        this.a(this.game.getMap().getSpectator());
        this.playSound(ArcadeSound.LIGHTNING_THUNDER, 100.0F, 1.0F);
        for (SpleggGamer spleggGamer : this.game.getGamers()) {
            spleggGamer.sendMessage(this.game.getMessages().getPlayerEliminated(), this);
            if (!spleggGamer.f()) {
                spleggGamer.d++;
            }
        }
        this.game.w();
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "eggs_fired" ->
                String.valueOf(this.c);
            case "broken_blocks" ->
                String.valueOf(this.b);
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            SpleggGamer[] spleggGamers = this.game.getGamers10();
            if (spleggGamers == null) {
                return null;
            }
            if (spleggGamers.length <= 3) {
                return true;
            }
            for (int index = 0; index < 3; index++) {
                if (spleggGamers[index] == this) {
                    return true;
                }
            }
            return false;
        } else {
            return super.getCondition(text);
        }
    }

    @Override
    public void leave() {
        this.s();
        this.game.getGamers().b(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.w();
        }
        super.leave();
    }
}
