package ro.fr33styler.arcade.game.tnttag.phase;

import java.util.Collections;
import java.util.List;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.player.PlayerHandle;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;
import ro.fr33styler.arcade.platform.config.VariantSettings;
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

public class TNTTagPlayingPhase implements Phase {

    private int a;

    private int b;

    private int c;

    private final TNTTagGame d;

    public TNTTagPlayingPhase(TNTTagGame var1) {
        this.d = var1;
    }

    public void start() {
        this.a = 0;
        this.d.a((TNTTagGamer[]) this.d.getGamers().a(new TNTTagGamer[this.d.getGamers().size()]));
        for (TNTTagGamer var2 : this.d.getGamers()) {
            this.d.p().add(var2);
            var2.a(this.d.getMap().e());
            var2.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1));
        }
        this.a();
    }

    public void stop() {
        this.d.p().clear();
        this.d.a(this.d.getPhaseLifecycle().getEnding());
    }

    public String getName() {
        return this.d.getManager().F().g();
    }

    public PhaseType getType() {
        return PhaseType.PLAYING;
    }

    public String getVariable(String var1) {
        return switch(var1) {
            case "players_alive" ->
                String.valueOf(this.d.p().size());
            case "round" ->
                String.valueOf(this.a);
            case "countdown" ->
                Strings.a(this.c, VariantSettings.getTNTTagCountdown(this.d.AAsBlockPartySettings()));
            default ->
                null;
        };
    }

    public Boolean getCondition(String var1) {
        return var1.equals("TICKING") ? this.c % 2 == 0 : null;
    }

    public void a() {
        this.a++;
        this.c = VariantSettings.getTNTTagCountdown(this.d.getManager().EAsBombLobbersSettings());
        if (this.d.p().size() > VariantSettings.getTNTTagDeathmatchAt(this.d.getManager().EAsBombLobbersSettings())) {
            this.b();
        } else {
            this.c();
        }
    }

    private void b() {
        Collections.shuffle(this.d.p());
        TNTTagSettings var1 = this.d.AAsBlockPartySettings();
        int var2 = VariantSettings.getTNTTagMinItEachRound(var1);
        int var3 = VariantSettings.getTNTTagMaxItEachRound(var1);
        int var4 = var2 == var3 ? var2 : Randoms.a().nextInt(var2, var3);
        List<TNTTagGamer> var5 = this.d.p().subList(0, var4);
        var5.forEach(TNTTagGamer::r);
        String var6 = this.d.e().af();
        String var7 = this.d.e().ag();
        String var8 = Strings.a(var6, var7, var5, PlayerHandle::p);
        for (TNTTagGamer var10 : this.d.getGamers()) {
            Context var11 = Contexts.a(var10, var1x -> var1x.equals("it") ? var8 : null);
            var10.b(this.d.e().av(), var11);
        }
    }

    private void c() {
        TNTTagGamer var1 = (TNTTagGamer) Randoms.a(this.d.p());
        var1.r();
        for (TNTTagGamer var3 : this.d.getGamers()) {
            var3.a(this.d.getMap().e());
            Context var4 = Contexts.a(var3, var1x -> var1x.equals("it") ? var1.p() : null);
            var3.b(this.d.e().aw(), var4);
        }
    }

    private void d() {
        this.b--;
        if (this.b <= 0) {
            this.a();
        }
    }

    private void e() {
        if (this.c > 0) {
            this.c--;
        } else {
            for (TNTTagGamer var2 : this.d.getGamers()) {
                if (var2.q() && !var2.f()) {
                    var2.o();
                    if (this.d.getPhase() != this) {
                        return;
                    }
                }
            }
            this.b = 6;
        }
    }

    public void onTick(long var1) {
        if (var1 % 20L == 0L) {
            if (this.b > 0) {
                this.d();
            } else {
                this.e();
            }
            if (this.d.getPhase() != this) {
                return;
            }
            for (TNTTagGamer var4 : this.d.getGamers()) {
                var4.c(this.c);
            }
        }
    }
}
