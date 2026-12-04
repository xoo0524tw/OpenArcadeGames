package ro.fr33styler.arcade.game.splegg.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;
import ro.fr33styler.arcade.platform.audio.VariantSounds;

public class SpleggGamer extends BaseGamer {

    private int b;

    private int c;

    private int d = 1;

    private int e;

    private final SpleggGame f;

    public SpleggGamer(SpleggGame var1, DefaultUser var2) {
        super(var2);
        this.f = var1;
    }

    public SpleggGame getGame() {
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

    public int q() {
        return this.e;
    }

    public void e(int var1) {
        this.e = var1;
    }

    private void s() {
        SpleggStatistics var1 = this.f.getManager().getData(this.getUUID());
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

    public void r() {
        this.b(this.getLoses() + 1);
        this.b(true);
        this.f.i().a(this.a.getName());
        this.a(this.f.getMap().f());
        this.a(VariantSounds.cueEntityLightningBoltThunder(), 100.0F, 1.0F);
        for (SpleggGamer var2 : this.f.getGamers()) {
            var2.a(this.f.e().ak(), this);
            if (!var2.f()) {
                var2.d++;
            }
        }
        this.f.w();
    }

    @Override
    public String getVariable(String var1) {
        return switch(var1) {
            case "eggs_fired" ->
                String.valueOf(this.c);
            case "broken_blocks" ->
                String.valueOf(this.b);
            default ->
                super.getVariable(var1);
        };
    }

    @Override
    public Boolean getCondition(String var1) {
        if (var1.equals("IN_TOP")) {
            SpleggGamer[] var2 = this.f.t();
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
            return super.getCondition(var1);
        }
    }

    @Override
    public void leave() {
        this.s();
        this.f.getGamers().b(this);
        if (this.f.getPhase() == this.f.getPhaseLifecycle().getPlaying()) {
            this.f.w();
        }
        super.leave();
    }
}
