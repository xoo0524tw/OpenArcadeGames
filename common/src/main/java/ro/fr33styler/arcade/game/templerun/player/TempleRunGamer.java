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

    private int coinsCollected;

    private int checkpointCoins;

    private int attempts;

    private int rank = 1;

    private TempleRunPowerup templeRunPowerup;

    private boolean finished;

    private Location location;

    private double progressPercent;

    private final Set<UUID> collectedItems = new HashSet<>();

    private final Set<UUID> checkpointCollectedItems = new HashSet<>();

    private final TempleRunGame game;

    public TempleRunGamer(TempleRunGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public TempleRunGame getGame() {
        return this.game;
    }

    public int getRank() {
        return this.rank;
    }

    public void setRank(int index) {
        this.rank = index;
    }

    public int getCoinsCollected() {
        return this.coinsCollected;
    }

    public void setCoinsCollected(int index) {
        this.coinsCollected = index;
    }

    public int getCheckpointCoins() {
        return this.checkpointCoins;
    }

    public void setCheckpointCoins(int index) {
        this.checkpointCoins = index;
    }

    public int getAttempts() {
        return this.attempts;
    }

    public void setAttempts(int index) {
        this.attempts = index;
    }

    public Location getCheckpoint() {
        return this.location;
    }

    public void setCheckpoint(Location location2) {
        this.location = location2;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public void setFinished(boolean flag) {
        this.finished = flag;
    }

    public TempleRunPowerup getTempleRunPowerup() {
        return this.templeRunPowerup;
    }

    public void setPowerup(TempleRunPowerup templeRunPowerup2) {
        this.templeRunPowerup = templeRunPowerup2;
        if (templeRunPowerup2 != null) {
            this.playSound(ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
            this.sendMessage(this.game.getMessages().getPowerUpActivated());
        }
    }

    public Set<UUID> getCollectedItems() {
        return this.collectedItems;
    }

    public Set<UUID> getCheckpointCollectedItems() {
        return this.checkpointCollectedItems;
    }

    public double getProgressPercent() {
        return this.progressPercent;
    }

    public void setProgressPercent(double doubleVal) {
        this.progressPercent = doubleVal;
    }

    public String getPositionDisplay() {
        return this.finished ? String.valueOf(this.rank) : Strings.formatFixedDecimal(this.getProgressPercent(), 1) + "%";
    }

    private void saveStatistics() {
        TempleRunStatistics templeRunStatistics = this.game.getManager().getData(this.getUUID());
        if (templeRunStatistics.isLoaded()) {
            templeRunStatistics.setWins(templeRunStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                templeRunStatistics.setCurrentWinStreak(templeRunStatistics.getCurrentWinStreak() + 1);
                if (templeRunStatistics.getWinStreak() < templeRunStatistics.getCurrentWinStreak()) {
                    templeRunStatistics.setWinStreak(templeRunStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                templeRunStatistics.setCurrentWinStreak(0);
            }
            templeRunStatistics.setLoses(templeRunStatistics.getLoses() + this.getLoses());
            templeRunStatistics.setAttempts(templeRunStatistics.getAttempts() + this.attempts);
            templeRunStatistics.setCoinsCollected(templeRunStatistics.getCoinsCollected() + this.coinsCollected);
            this.saveProperties(templeRunStatistics.getMap());
            this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(templeRunStatistics);
            this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
        }
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "coins_collected" ->
                String.valueOf(this.coinsCollected);
            case "attempts" ->
                String.valueOf(this.attempts);
            case "power_up" ->
                this.templeRunPowerup == null ? null : this.templeRunPowerup.getDisplayName(this.game.getMessages());
            case "position" ->
                this.getPositionDisplay();
            case "power_up_percentage_bar" ->
                this.templeRunPowerup == null ? null : Strings.formatProgressBar('▊', 10, this.templeRunPowerup.getProgressRatio());
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            TempleRunGamer[] templeRunGamers = this.game.getStandings();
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
        this.saveStatistics();
        this.game.getGamers().remove(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.checkEndCondition();
        }
        super.leave();
    }
}
