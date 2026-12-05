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

    private int c;

    private TNTRunGamer[] gamers;

    private final TNTRunMap e;

    private final TNTRunManager f;

    private final List<TNTRunGamer> list = new ArrayList<>();

    private final Lifecycle lifecycle = new TNTRunLifecycle(this);

    private final DefaultGamerSet<TNTRunGamer> gamers2 = new DefaultGamerSet();

    private final Set<GameAction> set = EnumSet.allOf(GameAction.class);

    private final Map<Block, Integer> k = new LinkedHashMap<>();

    public TNTRunGame(TNTRunManager tNTRunManager, TNTRunMap tNTRunMap) {
        this.e = tNTRunMap;
        this.f = tNTRunManager;
        this.setPhase(this.lifecycle.getWaiting());
    }

    public List<TNTRunGamer> getList19() {
        return this.list;
    }

    public TNTRunMap getMap() {
        return this.e;
    }

    public Lifecycle getPhaseLifecycle() {
        return this.lifecycle;
    }

    public TNTRunMessages getMessages() {
        return this.f.getMessages();
    }

    private TNTRunConfiguration y() {
        TNTRunConfiguration tNTRunConfiguration = (TNTRunConfiguration) this.getManager().G().get(this.getMap().getId());
        return tNTRunConfiguration == null ? this.getManager().getConfiguration8() : tNTRunConfiguration;
    }

    public TNTRunSettings getSettings() {
        return this.y().getSettings();
    }

    public TNTRunRewards s() {
        return this.y().getRewards();
    }

    public TNTRunManager getManager() {
        return this.f;
    }

    public Set<GameAction> getBlockedActions() {
        return this.set;
    }

    public int u() {
        return this.c;
    }

    public void a(int index) {
        this.c = index;
    }

    public void setGamers(TNTRunGamer[] gamers3) {
        this.gamers = gamers3;
    }

    public Map<Block, Integer> v() {
        return this.k;
    }

    @Override
    public DefaultGamerSet<TNTRunGamer> getGamers() {
        return this.gamers2;
    }

    @Override
    public String getVariable(String text) {
        if (text.equals("duration")) {
            return String.valueOf(this.c);
        } else {
            return text.equals("players_alive") ? String.valueOf(this.list.size()) : super.getVariable(text);
        }
    }

    public void a(Block block) {
        Block block2 = block.getRelative(0, -1, 0);
        if (block2.getRelative(0, -1, 0).getType() == Material.TNT) {
            this.k.putIfAbsent(block2, this.getSettings().getRemovalDelayInTicks());
        }
    }

    public void w() {
        if (this.list.size() <= 1) {
            this.x();
        }
    }

    public void x() {
        TNTRunGamer tNTRunGamer = this.list.get(0);
        tNTRunGamer.a(1);
        Arrays.sort(this.gamers, Comparator.comparingInt(TNTRunGamer::m).reversed());
        Context context = Contexts.a(this.f, this.gamers);
        for (TNTRunGamer tNTRunGamer2 : this.gamers2) {
            tNTRunGamer2.sendMessages(this.getMessages().getEndingTop(), context);
            if (!tNTRunGamer2.getSpectatorOptions().g() && this.s().isEnabled()) {
                tNTRunGamer2.b(tNTRunGamer == tNTRunGamer2 ? this.s().getWinner() : this.s().getLosers());
            }
        }
        this.getPhase().stop();
    }
}
