package ro.fr33styler.arcade.game.tntrun.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class TNTRunGamer extends BaseGamer {

    private int b;

    private int c;

    private Location d;

    private final TNTRunGame e;

    public TNTRunGamer(TNTRunGame var1, DefaultUser var2) {
        super(var2);
        this.e = var1;
    }

    public TNTRunGame getGame() {
        return this.e;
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

    private void r() {
        TNTRunStatistics var1 = this.e.getManager().getData(this.getUUID());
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
            this.b(var1.b());
            this.e.getManager().BAsBombLobbersStorage().e().b(var1);
            this.e.getManager().BAsBombLobbersStorage().e().a(this);
        }
    }

    public void o() {
        this.b(this.getLoses() + 1);
        this.b(true);
        this.e.i().a(this.a.getName());
        this.a.teleport(this.e.getMap().g());
        this.e.o().remove(this);
        for (TNTRunGamer var2 : this.e.getGamers()) {
            var2.a(this.e.e().af(), this);
            var2.a(this.e.e().ag());
            if (!var2.f()) {
                var2.c(var2.m() + 1);
            }
        }
        this.e.w();
    }

    @Override
    public String getVariable(String var1) {
        if (var1.equals("double_jumps_remaining")) {
            return String.valueOf(this.c);
        } else {
            return var1.equals("double_jumps") ? String.valueOf(VariantSettings.getTNTRunDoubleJumps(this.e.AAsBlockPartySettings())) : super.getVariable(var1);
        }
    }

    @Override
    public void leave() {
        this.r();
        this.e.getGamers().b(this);
        this.e.o().remove(this);
        if (this.e.getPhase() == this.e.getPhaseLifecycle().getPlaying()) {
            this.e.w();
        }
        super.leave();
    }

    public void q() {
        if (!this.f() && this.e.u() >= VariantSettings.getTNTRunSafeDuration(this.e.AAsBlockPartySettings())) {
            Location var1 = this.a.getLocation();
            if (this.d != null && !(this.d.distanceSquared(var1) >= 4.0)) {
                int var2 = var1.getBlockY();
                for (double var3 = -0.3; var3 <= 0.3; var3 += 0.3) {
                    int var5 = Location.locToBlock(var1.getX() + var3);
                    for (double var6 = -0.3; var6 <= 0.3; var6 += 0.3) {
                        int var8 = Location.locToBlock(var1.getZ() + var6);
                        this.e.a(this.a.getWorld().getBlockAt(var5, var2, var8));
                    }
                }
            } else {
                this.d = var1;
            }
        }
        this.a(this.e.e().ao(), this);
    }
}
