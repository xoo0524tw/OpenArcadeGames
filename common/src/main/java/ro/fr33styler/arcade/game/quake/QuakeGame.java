package ro.fr33styler.arcade.game.quake;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.quake.config.QuakeConfiguration;
import ro.fr33styler.arcade.game.quake.config.QuakeSettings;
import ro.fr33styler.arcade.game.quake.config.message.QuakeMessages;
import ro.fr33styler.arcade.game.quake.config.reward.QuakeRewards;
import ro.fr33styler.arcade.game.quake.lifecycle.QuakeLifecycle;
import ro.fr33styler.arcade.game.quake.map.QuakeMap;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Set;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class QuakeGame extends AbstractGame implements GameEventHandler {
   private int c;
   private QuakeGamer[] gamers;
   private final QuakeMap map;
   private final QuakeManager manager;
   private final ScoreboardTeam scoreboardTeam;
   private final Lifecycle lifecycle = new QuakeLifecycle(this);
   private final DefaultGamerSet<QuakeGamer> gamers2 = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);

   public QuakeGame(QuakeManager manager2, QuakeMap map2) {
      this.map = map2;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.scoreboardTeam = this.getScoreboard().createTeam("Transparent");
      this.scoreboardTeam.setCollisionRule(TeamRule.NEVER);
      this.scoreboardTeam.setCanSeeFriendlyInvisibles(true);
   }

   public QuakeMap getMap() {
      return this.map;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public ScoreboardTeam getScoreboardTeam() {
      return this.scoreboardTeam;
   }

   public QuakeMessages getMessages() {
      return this.manager.getMessages();
   }

   private QuakeConfiguration x() {
      QuakeConfiguration quakeConfiguration = (QuakeConfiguration)this.getManager().G().get(this.getMap().getId());
      return quakeConfiguration == null ? this.getManager().getConfiguration5() : quakeConfiguration;
   }

   public QuakeSettings getSettings() {
      return this.x().getSettings();
   }

   public QuakeRewards s() {
      return this.x().getRewards();
   }

   public QuakeManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public QuakeGamer[] getGamers8() {
      return this.gamers;
   }

   public void setGamers(QuakeGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public int v() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   @Override
   public DefaultGamerSet<QuakeGamer> getGamers() {
      return this.gamers2;
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("time_left")) {
         return Strings.a(this.c);
      }

      if (this.gamers != null) {
         if (this.gamers.length > 0 && text.equals("first")) {
            return this.gamers[0].getName();
         }

         if (this.gamers.length > 0 && text.equals("first_kills")) {
            return String.valueOf(this.gamers[0].m());
         }

         if (this.gamers.length > 1 && text.equals("second")) {
            return this.gamers[1].getName();
         }

         if (this.gamers.length > 1 && text.equals("second_kills")) {
            return String.valueOf(this.gamers[1].m());
         }

         if (this.gamers.length > 2 && text.equals("third_kills")) {
            return String.valueOf(this.gamers[2].m());
         }

         if (this.gamers.length > 2 && text.equals("third")) {
            return this.gamers[2].getName();
         }
      }

      return super.getVariable(text);
   }

   @Override
   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> this.gamers != null && this.gamers.length > 0;
         case "SECOND" -> this.gamers != null && this.gamers.length > 1;
         case "THIRD" -> this.gamers != null && this.gamers.length > 2;
         default -> super.getCondition(text);
      };
   }

   public void w() {
      Arrays.sort(this.gamers, Comparator.comparingInt(QuakeGamer::m).reversed());
      Context context = Contexts.a(this.manager, this.gamers);

      for (QuakeGamer quakeGamer : this.gamers2) {
         quakeGamer.sendMessages(this.getMessages().getEndingTop(), context);
         quakeGamer.a(this.getMessages().getSidebarPlaying(), quakeGamer);
         if (!quakeGamer.getSpectatorOptions().g()) {
            if (this.gamers[0] == quakeGamer) {
               quakeGamer.a(1);
               quakeGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.s().isEnabled()) {
                  quakeGamer.b(this.s().getWinner());
               }
            } else {
               quakeGamer.b(1);
               quakeGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.s().isEnabled()) {
                  quakeGamer.b(this.s().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}
