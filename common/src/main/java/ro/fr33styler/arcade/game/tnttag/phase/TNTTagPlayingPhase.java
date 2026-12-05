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
import ro.fr33styler.arcade.support.random.Randoms;
import ro.fr33styler.arcade.support.text.Strings;

public class TNTTagPlayingPhase implements Phase {

    private int a;

    private int b;

    private int c;

    private final TNTTagGame game;

    public TNTTagPlayingPhase(TNTTagGame game2) {
        this.game = game2;
    }

    public void start() {
        this.a = 0;
        this.game.setGamers((TNTTagGamer[]) this.game.getGamers().a(new TNTTagGamer[this.game.getGamers().size()]));
        for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
            this.game.getList20().add(tNTTagGamer);
            tNTTagGamer.a(this.game.getMap().getSpawn());
            tNTTagGamer.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1));
        }
        this.a();
    }

    public void stop() {
        this.game.getList20().clear();
        this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
    }

    public String getName() {
        return this.game.getManager().getMessages().getGamePhasePlaying();
    }

    public PhaseType getType() {
        return PhaseType.PLAYING;
    }

    public String getVariable(String text) {
        return switch(text) {
            case "players_alive" ->
                String.valueOf(this.game.getList20().size());
            case "round" ->
                String.valueOf(this.a);
            case "countdown" ->
                Strings.a(this.c, this.game.getSettings().getCountdown());
            default ->
                null;
        };
    }

    public Boolean getCondition(String text) {
        return text.equals("TICKING") ? this.c % 2 == 0 : null;
    }

    public void a() {
        this.a++;
        this.c = this.game.getManager().getSettings().getCountdown();
        if (this.game.getList20().size() > this.game.getManager().getSettings().getDeathmatchAt()) {
            this.b();
        } else {
            this.c();
        }
    }

    private void b() {
        Collections.shuffle(this.game.getList20());
        TNTTagSettings tNTTagSettings = this.game.getSettings();
        int index = tNTTagSettings.getMinItEachRound();
        int index2 = tNTTagSettings.getMaxItEachRound();
        int index3 = index == index2 ? index : Randoms.a().nextInt(index, index2);
        List<TNTTagGamer> list = this.game.getList20().subList(0, index3);
        list.forEach(TNTTagGamer::r);
        String text = this.game.getMessages().getDelimiter();
        String text2 = this.game.getMessages().getDelimiterFinal();
        String text3 = Strings.a(text, text2, list, PlayerHandle::getName);
        for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
            Context context = Contexts.a(tNTTagGamer, text4 -> text4.equals("it") ? text3 : null);
            tNTTagGamer.sendMessages(this.game.getMessages().getRoundStart(), context);
        }
    }

    private void c() {
        TNTTagGamer tNTTagGamer = (TNTTagGamer) Randoms.a(this.game.getList20());
        tNTTagGamer.r();
        for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
            tNTTagGamer2.a(this.game.getMap().getSpawn());
            Context context = Contexts.a(tNTTagGamer2, text -> text.equals("it") ? tNTTagGamer.getName() : null);
            tNTTagGamer2.sendMessages(this.game.getMessages().getRoundDeathmatch(), context);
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
            for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
                if (tNTTagGamer.q() && !tNTTagGamer.f()) {
                    tNTTagGamer.o();
                    if (this.game.getPhase() != this) {
                        return;
                    }
                }
            }
            this.b = 6;
        }
    }

    public void onTick(long longVal) {
        if (longVal % 20L == 0L) {
            if (this.b > 0) {
                this.d();
            } else {
                this.e();
            }
            if (this.game.getPhase() != this) {
                return;
            }
            for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
                tNTTagGamer.c(this.c);
            }
        }
    }
}
