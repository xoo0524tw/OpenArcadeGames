package ro.fr33styler.arcade.game.splegg.player;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;

public class SpleggGamer extends BaseGamer {

    private int brokenBlocks;

    private int eggsFired;

    private int placementScore = 1;

    private int eggBurstRemaining;

    private final SpleggGame game;

    public SpleggGamer(SpleggGame game2, DefaultUser defaultUser) {
        super(defaultUser);
        this.game = game2;
    }

    public SpleggGame getGame() {
        return this.game;
    }

    public int getBrokenBlocks() {
        return this.brokenBlocks;
    }

    public void setBrokenBlocks(int index) {
        this.brokenBlocks = index;
    }

    public int getEggsFired() {
        return this.eggsFired;
    }

    public void setEggsFired(int index) {
        this.eggsFired = index;
    }

    public int getPlacementScore() {
        return this.placementScore;
    }

    public int getEggBurstRemaining() {
        return this.eggBurstRemaining;
    }

    public void setEggBurstRemaining(int index) {
        this.eggBurstRemaining = index;
    }

    private void saveStatistics() {
        SpleggStatistics spleggStatistics = this.game.getManager().getData(this.getUUID());
        if (spleggStatistics.isLoaded()) {
            spleggStatistics.setWins(spleggStatistics.getWins() + this.getWins());
            if (this.getWins() > 0) {
                spleggStatistics.setCurrentWinStreak(spleggStatistics.getCurrentWinStreak() + 1);
                if (spleggStatistics.getWinStreak() < spleggStatistics.getCurrentWinStreak()) {
                    spleggStatistics.setWinStreak(spleggStatistics.getCurrentWinStreak());
                }
            } else if (this.getLoses() > 0) {
                spleggStatistics.setCurrentWinStreak(0);
            }
            spleggStatistics.setLoses(spleggStatistics.getLoses() + this.getLoses());
            spleggStatistics.setBlocksHit(spleggStatistics.getBlocksHit() + this.brokenBlocks);
            spleggStatistics.setEggsFired(spleggStatistics.getEggsFired() + this.eggsFired);
            this.saveProperties(spleggStatistics.getMap());
            this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(spleggStatistics);
            this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
        }
    }

    public void eliminate() {
        this.setLoses(this.getLoses() + 1);
        this.setSpectator(true);
        this.game.getSpectatorTeam().addEntry(this.player.getName());
        this.teleport(this.game.getMap().getSpectator());
        this.playSound(ArcadeSound.LIGHTNING_THUNDER, 100.0F, 1.0F);
        for (SpleggGamer spleggGamer : this.game.getGamers()) {
            spleggGamer.sendMessage(this.game.getMessages().getPlayerEliminated(), this);
            if (!spleggGamer.isSpectator()) {
                spleggGamer.placementScore++;
            }
        }
        this.game.checkWinCondition();
    }

    @Override
    public String getVariable(String text) {
        return switch(text) {
            case "eggs_fired" ->
                String.valueOf(this.eggsFired);
            case "broken_blocks" ->
                String.valueOf(this.brokenBlocks);
            default ->
                super.getVariable(text);
        };
    }

    @Override
    public Boolean getCondition(String text) {
        if (text.equals("IN_TOP")) {
            SpleggGamer[] spleggGamers = this.game.getStandings();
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
        this.saveStatistics();
        this.game.getGamers().remove(this);
        if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
            this.game.checkWinCondition();
        }
        super.leave();
    }
}
