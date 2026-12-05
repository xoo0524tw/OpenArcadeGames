package ro.fr33styler.arcade.game.tntrun.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;

public class TNTRunGamer extends BaseGamer {

    private int b;

    private int c;

    private Location location;

    private final TNTRunGame game;

    public TNTRunGamer(TNTRunGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public TNTRunGame getGame() {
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

    private void r() {
        TNTRunStatistics tNTRunStatistics = this.game.getManager().getData(this.getUUID());
        if (tNTRunStatistics.a()) {
            tNTRunStatistics.a(tNTRunStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                tNTRunStatistics.d(tNTRunStatistics.getCurrentWinStreak() + 1);
                if (tNTRunStatistics.getWinStreak() < tNTRunStatistics.getCurrentWinStreak()) {
                    tNTRunStatistics.c(tNTRunStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                tNTRunStatistics.d(0);
            }
            tNTRunStatistics.b(tNTRunStatistics.getLoses() + this.getLoses());
            this.b(tNTRunStatistics.getMap());
            this.game.getManager().getStorage().e().b(tNTRunStatistics);
            this.game.getManager().getStorage().e().a(this);
        }
    }

    public void o() {
        this.b(this.getLoses() + 1);
        this.b(true);
        this.game.getSpectatorTeam().addEntry(this.player.getName());
        this.player.teleport(this.game.getMap().getSpectator());
        this.game.getList19().remove(this);
        for (TNTRunGamer tNTRunGamer : this.game.getGamers()) {
            tNTRunGamer.sendMessage(this.game.getMessages().getPlayerDied(), this);
            tNTRunGamer.a(this.game.getMessages().getPlayersLeft());
            if (!tNTRunGamer.f()) {
                tNTRunGamer.c(tNTRunGamer.m() + 1);
            }
        }
        this.game.w();
    }

    @Override
    public String getVariable(String text) {
        if (text.equals("double_jumps_remaining")) {
            return String.valueOf(this.c);
        } else {
            return text.equals("double_jumps") ? String.valueOf(this.game.getSettings().getDoubleJumps()) : super.getVariable(text);
        }
    }

    @Override
    public void leave() {
        this.r();
        this.game.getGamers().b(this);
        this.game.getList19().remove(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.w();
        }
        super.leave();
    }

    public void q() {
        if (!this.f() && this.game.u() >= this.game.getSettings().getSafeDuration()) {
            Location location2 = this.player.getLocation();
            if (this.location != null && !(this.location.distanceSquared(location2) >= 4.0)) {
                int index = location2.getBlockY();
                for (double doubleVal = -0.3; doubleVal <= 0.3; doubleVal += 0.3) {
                    int index2 = Location.locToBlock(location2.getX() + doubleVal);
                    for (double doubleVal2 = -0.3; doubleVal2 <= 0.3; doubleVal2 += 0.3) {
                        int index3 = Location.locToBlock(location2.getZ() + doubleVal2);
                        this.game.a(this.player.getWorld().getBlockAt(index2, index, index3));
                    }
                }
            } else {
                this.location = location2;
            }
        }
        this.a(this.game.getMessages().getSidebarPlaying(), this);
    }
}
