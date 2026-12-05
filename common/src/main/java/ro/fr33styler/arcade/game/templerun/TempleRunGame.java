package ro.fr33styler.arcade.game.templerun;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.templerun.config.TempleRunConfiguration;
import ro.fr33styler.arcade.game.templerun.config.TempleRunSettings;
import ro.fr33styler.arcade.game.templerun.config.message.TempleRunMessages;
import ro.fr33styler.arcade.game.templerun.config.reward.TempleRunRewards;
import ro.fr33styler.arcade.game.templerun.lifecycle.TempleRunLifecycle;
import ro.fr33styler.arcade.game.templerun.map.TempleRunMap;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.entity.Item;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TempleRunGame extends AbstractGame implements GameEventHandler {
   private int c;
   private TempleRunGamer[] gamers;
   private final ScoreboardTeam scoreboardTeam;
   private final ScoreboardTeam scoreboardTeam2;
   private final TempleRunMap g;
   private final TempleRunManager manager;
   private final Lifecycle lifecycle = new TempleRunLifecycle(this);
   private final DefaultGamerSet<TempleRunGamer> gamers2 = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final Map<UUID, Item> l = new HashMap<>();

   public TempleRunGame(TempleRunManager manager2, TempleRunMap templeRunMap) {
      this.g = templeRunMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.scoreboardTeam = this.getScoreboard().createTeam("Playing");
      this.scoreboardTeam.setColor(ChatColor.RED);
      if (!ro.fr33styler.arcade.platform.compat.VersionAdapters.get().isLatestVariant()) {
         this.scoreboardTeam.setPrefix(ChatColor.RED.toString());
      }
      this.scoreboardTeam2 = this.getScoreboard().createTeam("Finished");
      this.scoreboardTeam2.setColor(ChatColor.GREEN);
      if (!ro.fr33styler.arcade.platform.compat.VersionAdapters.get().isLatestVariant()) {
         this.scoreboardTeam2.setPrefix(ChatColor.GREEN.toString());
      }
   }

   public TempleRunMap getMap() {
      return this.g;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public ScoreboardTeam getScoreboardTeam5() {
      return this.scoreboardTeam;
   }

   public ScoreboardTeam getScoreboardTeam2() {
      return this.scoreboardTeam2;
   }

   public TempleRunMessages getMessages() {
      return this.manager.getMessages();
   }

   private TempleRunConfiguration B() {
      TempleRunConfiguration templeRunConfiguration = (TempleRunConfiguration)this.getManager().G().get(this.getMap().getId());
      return templeRunConfiguration == null ? this.getManager().getConfiguration7() : templeRunConfiguration;
   }

   public TempleRunSettings getSettings() {
      return this.B().getSettings();
   }

   public TempleRunRewards t() {
      return this.B().getRewards();
   }

   public TempleRunManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public TempleRunGamer[] getGamers12() {
      return this.gamers;
   }

   public void setGamers(TempleRunGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public Map<UUID, Item> w() {
      return this.l;
   }

   public int x() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   @Override
   public DefaultGamerSet<TempleRunGamer> getGamers() {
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

         if (this.gamers.length > 0 && text.equals("first_position")) {
            return this.gamers[0].x();
         }

         if (this.gamers.length > 1 && text.equals("second")) {
            return this.gamers[1].getName();
         }

         if (this.gamers.length > 1 && text.equals("second_position")) {
            return this.gamers[1].x();
         }

         if (this.gamers.length > 2 && text.equals("third")) {
            return this.gamers[2].getName();
         }

         if (this.gamers.length > 2 && text.equals("third_position")) {
            return this.gamers[2].x();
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

   public void y() {
      if (this.gamers2.a() == 0) {
         this.A();
      } else {
         int index = 0;

         for (TempleRunGamer templeRunGamer : this.gamers2) {
            if (templeRunGamer.s()) {
               index++;
            }
         }

         if (this.gamers2.size() > 3 && index == 3) {
            this.c = 30;
            this.gamers2.a(this.getMessages().getEndingSoon());
         }
      }
   }

   public void z() {
      Arrays.sort(this.gamers, (templeRunGamer, templeRunGamer2) -> {
         if (templeRunGamer.s() && templeRunGamer2.s()) {
            return Integer.compare(templeRunGamer.m(), templeRunGamer2.m());
         } else if (!templeRunGamer.s() && !templeRunGamer2.s()) {
            return Double.compare(templeRunGamer2.w(), templeRunGamer.w());
         } else {
            return templeRunGamer.s() ? -1 : 1;
         }
      });
   }

   public void A() {
      this.z();
      Context context = Contexts.a(this.manager, this.gamers);

      for (TempleRunGamer templeRunGamer : this.gamers2) {
         templeRunGamer.sendMessages(this.getMessages().getEndingTop(), context);
         templeRunGamer.a(this.getMessages().getSidebarPlaying(), templeRunGamer);
         if (!templeRunGamer.getSpectatorOptions().g()) {
            if (this.gamers[0] == templeRunGamer) {
               templeRunGamer.a(1);
               templeRunGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.t().isEnabled()) {
                  templeRunGamer.b(this.t().getWinner());
               }
            } else {
               templeRunGamer.b(1);
               templeRunGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.t().isEnabled()) {
                  templeRunGamer.b(this.t().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}
