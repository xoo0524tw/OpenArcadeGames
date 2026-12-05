package ro.fr33styler.arcade.game.tntrun.player;

import org.bukkit.Location;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;

public class TNTRunGamer extends BaseGamer {

    private int placementScore;

    private int doubleJumpsRemaining;

    private Location location;

    private final TNTRunGame game;

    public TNTRunGamer(TNTRunGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public TNTRunGame getGame() {
        return this.game;
    }

    public int getPlacementScore() {
        return this.placementScore;
    }

    public void setPlacementScore(int index) {
        this.placementScore = index;
    }

    public int getDoubleJumpsRemaining() {
        return this.doubleJumpsRemaining;
    }

    public void setDoubleJumpsRemaining(int index) {
        this.doubleJumpsRemaining = index;
    }

    private void saveStatistics() {
        TNTRunStatistics tNTRunStatistics = this.game.getManager().getData(this.getUUID());
        if (tNTRunStatistics.isLoaded()) {
            tNTRunStatistics.setWins(tNTRunStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                tNTRunStatistics.setCurrentWinStreak(tNTRunStatistics.getCurrentWinStreak() + 1);
                if (tNTRunStatistics.getWinStreak() < tNTRunStatistics.getCurrentWinStreak()) {
                    tNTRunStatistics.setWinStreak(tNTRunStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                tNTRunStatistics.setCurrentWinStreak(0);
            }
            tNTRunStatistics.setLoses(tNTRunStatistics.getLoses() + this.getLoses());
            this.saveProperties(tNTRunStatistics.getMap());
            this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(tNTRunStatistics);
            this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
        }
    }

    public void eliminate() {
        this.setLoses(this.getLoses() + 1);
        this.setSpectator(true);
        this.game.getSpectatorTeam().addEntry(this.player.getName());
        this.player.teleport(this.game.getMap().getSpectator());
        this.game.getAliveGamers().remove(this);
        for (TNTRunGamer tNTRunGamer : this.game.getGamers()) {
            tNTRunGamer.sendMessage(this.game.getMessages().getPlayerDied(), this);
            tNTRunGamer.sendMessage(this.game.getMessages().getPlayersLeft());
            if (!tNTRunGamer.isSpectator()) {
                tNTRunGamer.setPlacementScore(tNTRunGamer.getPlacementScore() + 1);
            }
        }
        this.game.checkWinCondition();
    }

    @Override
    public String getVariable(String text) {
        if (text.equals("double_jumps_remaining")) {
            return String.valueOf(this.doubleJumpsRemaining);
        } else {
            return text.equals("double_jumps") ? String.valueOf(this.game.getSettings().getDoubleJumps()) : super.getVariable(text);
        }
    }

    @Override
    public void leave() {
        this.saveStatistics();
        this.game.getGamers().remove(this);
        this.game.getAliveGamers().remove(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.checkWinCondition();
        }
        super.leave();
    }

    public void tickPlaying() {
        if (!this.isSpectator() && this.game.getElapsedSeconds() >= this.game.getSettings().getSafeDuration()) {
            Location location2 = this.player.getLocation();
            if (this.location != null && !(this.location.distanceSquared(location2) >= 4.0)) {
                int index = location2.getBlockY();
                for (double doubleVal = -0.3; doubleVal <= 0.3; doubleVal += 0.3) {
                    int index2 = Location.locToBlock(location2.getX() + doubleVal);
                    for (double doubleVal2 = -0.3; doubleVal2 <= 0.3; doubleVal2 += 0.3) {
                        int index3 = Location.locToBlock(location2.getZ() + doubleVal2);
                        this.game.queueCrumbleBlock(this.player.getWorld().getBlockAt(index2, index, index3));
                    }
                }
            } else {
                this.location = location2;
            }
        }
        this.updateSidebar(this.game.getMessages().getSidebarPlaying(), this);
    }
}
