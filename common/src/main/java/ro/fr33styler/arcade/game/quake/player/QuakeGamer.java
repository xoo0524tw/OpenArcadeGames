package ro.fr33styler.arcade.game.quake.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;
import ro.fr33styler.arcade.support.text.Strings;

public class QuakeGamer extends BaseGamer {

    private int kills;

    private int deaths;

    private int shotCooldown;

    private int dashCooldown;

    private final QuakeGame game;

    public QuakeGamer(QuakeGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public QuakeGame getGame() {
        return this.game;
    }

    public int getKills() {
        return this.kills;
    }

    public void setKills(int index) {
        this.kills = index;
    }

    public int getDeaths() {
        return this.deaths;
    }

    public void setDeaths(int index) {
        this.deaths = index;
    }

    public int getShotCooldown() {
        return this.shotCooldown;
    }

    public void setShotCooldown(int index) {
        this.shotCooldown = index;
    }

    public int getDashCooldown() {
        return this.dashCooldown;
    }

    public void setDashCooldown(int index) {
        this.dashCooldown = index;
    }

    private void saveStatistics() {
        QuakeStatistics quakeStatistics = this.game.getManager().getData(this.getUUID());
        if (quakeStatistics.isLoaded()) {
            quakeStatistics.setWins(quakeStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                quakeStatistics.setCurrentWinStreak(quakeStatistics.getCurrentWinStreak() + 1);
                if (quakeStatistics.getWinStreak() < quakeStatistics.getCurrentWinStreak()) {
                    quakeStatistics.setWinStreak(quakeStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                quakeStatistics.setCurrentWinStreak(0);
            }
            quakeStatistics.setLoses(quakeStatistics.getLoses() + this.getLoses());
            quakeStatistics.setKills(quakeStatistics.getKills() + this.kills);
            quakeStatistics.setDeaths(quakeStatistics.getDeaths() + this.deaths);
            this.saveProperties(quakeStatistics.getMap());
            this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(quakeStatistics);
            this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
        }
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "kills" ->
                String.valueOf(this.kills);
            case "shot_cooldown_bar" ->
                Strings.formatProgressBar('■', 10, (double) this.shotCooldown / this.game.getSettings().getShotCooldown());
            case "shot_remaining" ->
                Strings.formatFixedDecimal(this.shotCooldown / 20.0F, 1);
            case "dash_remaining" ->
                Strings.formatFixedDecimal(this.dashCooldown / 20.0F, 1);
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            QuakeGamer[] quakeGamers = this.game.getStandings();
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
            return text.equals("HAS_DASH") ? this.dashCooldown > 0 : super.getCondition(text);
        }
    }

    public void updateCompassTarget() {
        if (!this.isSpectator()) {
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
        this.saveStatistics();
        this.game.getGamers().remove(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying() && this.game.getGamers().getAliveCount() == 1) {
            for (QuakeGamer quakeGamer : this.game.getGamers()) {
                if (!quakeGamer.isSpectator()) {
                    quakeGamer.setKills(this.game.getSettings().getKillsToWin());
                }
            }
            this.game.finishGame();
        }
        super.leave();
    }
}
