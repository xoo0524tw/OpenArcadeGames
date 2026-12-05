package ro.fr33styler.arcade.game.tnttag;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagConfiguration;
import ro.fr33styler.arcade.game.tnttag.config.TNTTagSettings;
import ro.fr33styler.arcade.game.tnttag.config.message.TNTTagMessages;
import ro.fr33styler.arcade.game.tnttag.config.reward.TNTTagRewards;
import ro.fr33styler.arcade.game.tnttag.lifecycle.TNTTagLifecycle;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class TNTTagGame extends AbstractGame implements GameEventHandler {
   private TNTTagGamer[] gamers;
   private final ScoreboardTeam scoreboardTeam;
   private final TNTTagMap map;
   private final TNTTagManager manager;
   private final List<TNTTagGamer> list = new ArrayList<>();
   private final Lifecycle lifecycle = new TNTTagLifecycle(this);
   private final DefaultGamerSet<TNTTagGamer> gamerSet = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT, GameAction.INTERACT, GameAction.CLICK, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP);

   public TNTTagGame(TNTTagManager tNTTagManager, TNTTagMap map2) {
      this.map = map2;
      this.manager = tNTTagManager;
      this.setPhase(this.lifecycle.getWaiting());
      this.scoreboardTeam = this.getScoreboard().createTeam("It");
      this.scoreboardTeam.setPrefix(tNTTagManager.getMessages().getItNameTag());
   }

   public ScoreboardTeam getItTeam() {
      return this.scoreboardTeam;
   }

   public List<TNTTagGamer> getAliveGamers() {
      return this.list;
   }

   public void setGamers(TNTTagGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public TNTTagMap getMap() {
      return this.map;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public TNTTagMessages getMessages() {
      return this.manager.getMessages();
   }

   private TNTTagConfiguration getActiveConfiguration() {
      TNTTagConfiguration tNTTagConfiguration = (TNTTagConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return tNTTagConfiguration == null ? this.getManager().getConfiguration() : tNTTagConfiguration;
   }

   public TNTTagSettings getSettings() {
      return this.getActiveConfiguration().getSettings();
   }

   public TNTTagRewards getRewards() {
      return this.getActiveConfiguration().getRewards();
   }

   public TNTTagManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   @Override
   public DefaultGamerSet<TNTTagGamer> getGamers() {
      return this.gamerSet;
   }

   public void checkWinCondition() {
      if (this.list.size() == 1) {
         this.finishWithWinner(this.list.get(0));
      } else if (this.list.isEmpty()) {
         this.finishWithDraw();
      }
   }

   private void finishWithDraw() {
      this.getPhase().stop();

      for (TNTTagGamer tNTTagGamer : this.gamerSet) {
         tNTTagGamer.sendMessages(this.getMessages().getEndingDraw());
         if (this.getRewards().isEnabled()) {
            tNTTagGamer.setRewardCommands(this.getRewards().getLosers());
         }
      }
   }

   private void finishWithWinner(TNTTagGamer tNTTagGamer) {
      tNTTagGamer.setWins(1);
      Arrays.sort(this.gamers, Comparator.comparingInt(TNTTagGamer::getPlacementScore).reversed());
      Context context = Contexts.withPodium(this.manager, this.gamers);

      for (TNTTagGamer tNTTagGamer2 : this.gamerSet) {
         tNTTagGamer2.sendMessages(this.getMessages().getEndingTop(), context);
         tNTTagGamer2.updateSidebar(this.getMessages().getSidebarPlaying(), tNTTagGamer2);
         if (!tNTTagGamer2.getSpectatorOptions().isExternal() && this.getRewards().isEnabled()) {
            tNTTagGamer2.setRewardCommands(tNTTagGamer2 == tNTTagGamer ? this.getRewards().getWinner() : this.getRewards().getLosers());
         }
      }

      this.getPhase().stop();
   }
}
