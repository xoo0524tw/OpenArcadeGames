package ro.fr33styler.arcade.game.tntrun;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunConfiguration;
import ro.fr33styler.arcade.game.tntrun.config.TNTRunSettings;
import ro.fr33styler.arcade.game.tntrun.config.message.TNTRunMessages;
import ro.fr33styler.arcade.game.tntrun.config.reward.TNTRunRewards;
import ro.fr33styler.arcade.game.tntrun.lifecycle.TNTRunLifecycle;
import ro.fr33styler.arcade.game.tntrun.map.TNTRunMap;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;

public class TNTRunGame extends AbstractGame implements GameEventHandler {

    private int elapsedSeconds;

    private TNTRunGamer[] gamers;

    private final TNTRunMap map;

    private final TNTRunManager manager;

    private final List<TNTRunGamer> list = new ArrayList<>();

    private final Lifecycle lifecycle = new TNTRunLifecycle(this);

    private final DefaultGamerSet<TNTRunGamer> gamerSet = new DefaultGamerSet();

    private final Set<GameAction> set = EnumSet.allOf(GameAction.class);

    private final Map<Block, Integer> crumblingBlocks = new LinkedHashMap<>();

    public TNTRunGame(TNTRunManager tNTRunManager, TNTRunMap tNTRunMap) {
        this.map = tNTRunMap;
        this.manager = tNTRunManager;
        this.setPhase(this.lifecycle.getWaiting());
    }

    public List<TNTRunGamer> getAliveGamers() {
        return this.list;
    }

    public TNTRunMap getMap() {
        return this.map;
    }

    public Lifecycle getPhaseLifecycle() {
        return this.lifecycle;
    }

    public TNTRunMessages getMessages() {
        return this.manager.getMessages();
    }

    private TNTRunConfiguration getActiveConfiguration() {
        TNTRunConfiguration tNTRunConfiguration = (TNTRunConfiguration) this.getManager().getPerGameConfigurations().get(this.getMap().getId());
        return tNTRunConfiguration == null ? this.getManager().getConfiguration() : tNTRunConfiguration;
    }

    public TNTRunSettings getSettings() {
        return this.getActiveConfiguration().getSettings();
    }

    public TNTRunRewards getRewards() {
        return this.getActiveConfiguration().getRewards();
    }

    public TNTRunManager getManager() {
        return this.manager;
    }

    public Set<GameAction> getBlockedActions() {
        return this.set;
    }

    public int getElapsedSeconds() {
        return this.elapsedSeconds;
    }

    public void setElapsedSeconds(int index) {
        this.elapsedSeconds = index;
    }

    public void setGamers(TNTRunGamer[] gamers3) {
        this.gamers = gamers3;
    }

    public Map<Block, Integer> getCrumblingBlocks() {
        return this.crumblingBlocks;
    }

    @Override
    public DefaultGamerSet<TNTRunGamer> getGamers() {
        return this.gamerSet;
    }

    @Override
    public String getVariable(String text) {
        if (text.equals("duration")) {
            return String.valueOf(this.elapsedSeconds);
        } else {
            return text.equals("players_alive") ? String.valueOf(this.list.size()) : super.getVariable(text);
        }
    }

    public void queueCrumbleBlock(Block block) {
        Block block2 = block.getRelative(0, -1, 0);
        if (block2.getRelative(0, -1, 0).getType() == Material.TNT) {
            this.crumblingBlocks.putIfAbsent(block2, this.getSettings().getRemovalDelayInTicks());
        }
    }

    public void checkWinCondition() {
        if (this.list.size() <= 1) {
            this.finishGame();
        }
    }

    public void finishGame() {
        TNTRunGamer tNTRunGamer = this.list.get(0);
        tNTRunGamer.setWins(1);
        Arrays.sort(this.gamers, Comparator.comparingInt(TNTRunGamer::getPlacementScore).reversed());
        Context context = Contexts.withPodium(this.manager, this.gamers);
        for (TNTRunGamer tNTRunGamer2 : this.gamerSet) {
            tNTRunGamer2.sendMessages(this.getMessages().getEndingTop(), context);
            if (!tNTRunGamer2.getSpectatorOptions().isExternal() && this.getRewards().isEnabled()) {
                tNTRunGamer2.setRewardCommands(tNTRunGamer == tNTRunGamer2 ? this.getRewards().getWinner() : this.getRewards().getLosers());
            }
        }
        this.getPhase().stop();
    }
}
