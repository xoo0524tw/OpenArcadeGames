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

    private int round;

    private int intermissionCountdown;

    private int roundCountdown;

    private final TNTTagGame game;

    public TNTTagPlayingPhase(TNTTagGame game2) {
        this.game = game2;
    }

    public void start() {
        this.round = 0;
        this.game.setGamers((TNTTagGamer[]) this.game.getGamers().toArray(new TNTTagGamer[this.game.getGamers().size()]));
        for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
            this.game.getAliveGamers().add(tNTTagGamer);
            tNTTagGamer.teleport(this.game.getMap().getSpawn());
            tNTTagGamer.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1));
        }
        this.startNextRound();
    }

    public void stop() {
        this.game.getAliveGamers().clear();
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
                String.valueOf(this.game.getAliveGamers().size());
            case "round" ->
                String.valueOf(this.round);
            case "countdown" ->
                Strings.formatProgressColor(this.roundCountdown, this.game.getSettings().getCountdown());
            default ->
                null;
        };
    }

    public Boolean getCondition(String text) {
        return text.equals("TICKING") ? this.roundCountdown % 2 == 0 : null;
    }

    public void startNextRound() {
        this.round++;
        this.roundCountdown = this.game.getManager().getSettings().getCountdown();
        if (this.game.getAliveGamers().size() > this.game.getManager().getSettings().getDeathmatchAt()) {
            this.selectNormalRoundTaggers();
        } else {
            this.startDeathmatchRound();
        }
    }

    private void selectNormalRoundTaggers() {
        Collections.shuffle(this.game.getAliveGamers());
        TNTTagSettings tNTTagSettings = this.game.getSettings();
        int index = tNTTagSettings.getMinItEachRound();
        int index2 = tNTTagSettings.getMaxItEachRound();
        int index3 = index == index2 ? index : Randoms.current().nextInt(index, index2);
        List<TNTTagGamer> list = this.game.getAliveGamers().subList(0, index3);
        list.forEach(TNTTagGamer::markAsIt);
        String text = this.game.getMessages().getDelimiter();
        String text2 = this.game.getMessages().getDelimiterFinal();
        String text3 = Strings.join(text, text2, list, PlayerHandle::getName);
        for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
            Context context = Contexts.withVariables(tNTTagGamer, text4 -> text4.equals("it") ? text3 : null);
            tNTTagGamer.sendMessages(this.game.getMessages().getRoundStart(), context);
        }
    }

    private void startDeathmatchRound() {
        TNTTagGamer tNTTagGamer = (TNTTagGamer) Randoms.pickRandom(this.game.getAliveGamers());
        tNTTagGamer.markAsIt();
        for (TNTTagGamer tNTTagGamer2 : this.game.getGamers()) {
            tNTTagGamer2.teleport(this.game.getMap().getSpawn());
            Context context = Contexts.withVariables(tNTTagGamer2, text -> text.equals("it") ? tNTTagGamer.getName() : null);
            tNTTagGamer2.sendMessages(this.game.getMessages().getRoundDeathmatch(), context);
        }
    }

    private void tickIntermission() {
        this.intermissionCountdown--;
        if (this.intermissionCountdown <= 0) {
            this.startNextRound();
        }
    }

    private void tickRoundCountdown() {
        if (this.roundCountdown > 0) {
            this.roundCountdown--;
        } else {
            for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
                if (tNTTagGamer.isIt() && !tNTTagGamer.isSpectator()) {
                    tNTTagGamer.detonate();
                    if (this.game.getPhase() != this) {
                        return;
                    }
                }
            }
            this.intermissionCountdown = 6;
        }
    }

    public void onTick(long longVal) {
        if (longVal % 20L == 0L) {
            if (this.intermissionCountdown > 0) {
                this.tickIntermission();
            } else {
                this.tickRoundCountdown();
            }
            if (this.game.getPhase() != this) {
                return;
            }
            for (TNTTagGamer tNTTagGamer : this.game.getGamers()) {
                tNTTagGamer.onSecondTick(this.roundCountdown);
            }
        }
    }
}
