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
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class TNTRunGame extends AbstractGame implements GameEventHandler {

    private int c;

    private TNTRunGamer[] d;

    private final TNTRunMap e;

    private final TNTRunManager f;

    private final List<TNTRunGamer> g = new ArrayList<>();

    private final Lifecycle h = new TNTRunLifecycle(this);

    private final DefaultGamerSet<TNTRunGamer> i = new DefaultGamerSet();

    private final Set<GameAction> j = EnumSet.allOf(GameAction.class);

    private final Map<Block, Integer> k = new LinkedHashMap<>();

    public TNTRunGame(TNTRunManager var1, TNTRunMap var2) {
        this.e = var2;
        this.f = var1;
        this.a(this.h.getWaiting());
    }

    public List<TNTRunGamer> o() {
        return this.g;
    }

    public TNTRunMap getMap() {
        return this.e;
    }

    public Lifecycle getPhaseLifecycle() {
        return this.h;
    }

    public TNTRunMessages e() {
        return this.f.F();
    }

    private TNTRunConfiguration y() {
        TNTRunConfiguration var1 = (TNTRunConfiguration) this.getManager().G().get(this.getMap().getId());
        return var1 == null ? this.getManager().D() : var1;
    }

    public TNTRunSettings AAsBlockPartySettings() {
        return this.y().b();
    }

    public TNTRunRewards s() {
        return this.y().a();
    }

    public TNTRunManager getManager() {
        return this.f;
    }

    public Set<GameAction> a() {
        return this.j;
    }

    public int u() {
        return this.c;
    }

    public void a(int var1) {
        this.c = var1;
    }

    public void a(TNTRunGamer[] var1) {
        this.d = var1;
    }

    public Map<Block, Integer> v() {
        return this.k;
    }

    @Override
    public DefaultGamerSet<TNTRunGamer> getGamers() {
        return this.i;
    }

    @Override
    public String getVariable(String var1) {
        if (var1.equals("duration")) {
            return String.valueOf(this.c);
        } else {
            return var1.equals("players_alive") ? String.valueOf(this.g.size()) : super.getVariable(var1);
        }
    }

    public void a(Block var1) {
        Block var2 = var1.getRelative(0, -1, 0);
        if (var2.getRelative(0, -1, 0).getType() == Material.TNT) {
            this.k.putIfAbsent(var2, VariantSettings.getTNTRunRemovalDelayInTicks(this.AAsBlockPartySettings()));
        }
    }

    public void w() {
        if (this.g.size() <= 1) {
            this.x();
        }
    }

    public void x() {
        TNTRunGamer var1 = this.g.get(0);
        var1.a(1);
        Arrays.sort(this.d, Comparator.comparingInt(TNTRunGamer::m).reversed());
        Context var2 = Contexts.a(this.f, this.d);
        for (TNTRunGamer var4 : this.i) {
            var4.b(this.e().an(), var2);
            if (!var4.h().g() && this.s().a()) {
                var4.b(var1 == var4 ? this.s().b() : this.s().c());
            }
        }
        this.getPhase().stop();
    }
}
