package ro.fr33styler.arcade.game.splegg;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.splegg.config.SpleggConfiguration;
import ro.fr33styler.arcade.game.splegg.config.SpleggSettings;
import ro.fr33styler.arcade.game.splegg.config.message.SpleggMessages;
import ro.fr33styler.arcade.game.splegg.config.reward.SpleggRewards;
import ro.fr33styler.arcade.game.splegg.lifecycle.SpleggLifecycle;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Egg;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class SpleggGame extends AbstractGame implements GameEventHandler {
   private int timeLeft;
   private SpleggGamer[] gamers;
   private final SpleggMap map;
   private final SpleggManager manager;
   private final Map<UUID, Egg> activeEggs = new HashMap<>();
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final Lifecycle lifecycle = new SpleggLifecycle(this);
   private final DefaultGamerSet<SpleggGamer> gamerSet = new DefaultGamerSet();

   public SpleggGame(SpleggManager manager2, SpleggMap spleggMap) {
      this.map = spleggMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
   }

   public SpleggMap getMap() {
      return this.map;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public SpleggMessages getMessages() {
      return this.manager.getMessages();
   }

   private SpleggConfiguration getActiveConfiguration() {
      SpleggConfiguration spleggConfiguration = (SpleggConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return spleggConfiguration == null ? this.getManager().getConfiguration() : spleggConfiguration;
   }

   public SpleggSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public SpleggRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public SpleggManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public SpleggGamer[] getStandings() {
      return this.gamers;
   }

   public void setGamers(SpleggGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public Map<UUID, Egg> getActiveEggs() {
      return this.activeEggs;
   }

   public int getTimeLeft() {
      return this.timeLeft;
   }

   public void setTimeLeft(int index) {
      this.timeLeft = index;
   }

   @Override
   public DefaultGamerSet<SpleggGamer> getGamers() {
      return this.gamerSet;
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("time_left")) {
         return Strings.formatDuration(this.timeLeft);
      } else {
         return text.equals("alive") ? String.valueOf(this.gamerSet.getAliveCount()) : super.getVariable(text);
      }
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

   public void checkWinCondition() {
      if (this.gamerSet.getAliveCount() <= 1) {
         this.finishGame();
      }
   }

   public void finishGame() {
      Arrays.sort(this.gamers, Comparator.comparingInt(SpleggGamer::getPlacementScore).reversed());
      Context context = Contexts.withPodium(this.manager, this.gamers);

      for (SpleggGamer spleggGamer : this.gamerSet) {
         spleggGamer.sendMessages(this.getMessages().getEndingTop(), context);
         spleggGamer.updateSidebar(this.getMessages().getSidebarPlaying(), spleggGamer);
         if (!spleggGamer.getSpectatorOptions().isExternal()) {
            if (this.timeLeft <= 0) {
               spleggGamer.setLoses(1);
               spleggGamer.sendTitle(this.getMessages().getTitleDraw(), this.getMessages().getSubtitleDraw(), 0, 80, 0);
               spleggGamer.setRewardCommands(this.getRewards().getLosers());
            } else if (this.gamers[0] == spleggGamer) {
               spleggGamer.setWins(1);
               spleggGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  spleggGamer.setRewardCommands(this.getRewards().getWinner());
               }
            } else {
               spleggGamer.setLoses(1);
               spleggGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.getRewards().isEnabled()) {
                  spleggGamer.setRewardCommands(this.getRewards().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}
