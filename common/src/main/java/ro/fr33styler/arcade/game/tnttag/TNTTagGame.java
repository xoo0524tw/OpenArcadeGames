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
   private final TNTTagManager f;
   private final List<TNTTagGamer> list = new ArrayList<>();
   private final Lifecycle lifecycle = new TNTTagLifecycle(this);
   private final DefaultGamerSet<TNTTagGamer> gamers2 = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT, GameAction.INTERACT, GameAction.CLICK, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP);

   public TNTTagGame(TNTTagManager tNTTagManager, TNTTagMap map2) {
      this.map = map2;
      this.f = tNTTagManager;
      this.setPhase(this.lifecycle.getWaiting());
      this.scoreboardTeam = this.getScoreboard().createTeam("It");
      this.scoreboardTeam.setPrefix(tNTTagManager.getMessages().getItNameTag());
   }

   public ScoreboardTeam getScoreboardTeam7() {
      return this.scoreboardTeam;
   }

   public List<TNTTagGamer> getList20() {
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
      return this.f.getMessages();
   }

   private TNTTagConfiguration w() {
      TNTTagConfiguration tNTTagConfiguration = (TNTTagConfiguration)this.getManager().G().get(this.getMap().getId());
      return tNTTagConfiguration == null ? this.getManager().getConfiguration9() : tNTTagConfiguration;
   }

   public TNTTagSettings getSettings() {
      return this.w().getSettings();
   }

   public TNTTagRewards t() {
      return this.w().getRewards();
   }

   public TNTTagManager getManager() {
      return this.f;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   @Override
   public DefaultGamerSet<TNTTagGamer> getGamers() {
      return this.gamers2;
   }

   public void v() {
      if (this.list.size() == 1) {
         this.a(this.list.get(0));
      } else if (this.list.isEmpty()) {
         this.x();
      }
   }

   private void x() {
      this.getPhase().stop();

      for (TNTTagGamer tNTTagGamer : this.gamers2) {
         tNTTagGamer.a(this.getMessages().getEndingDraw());
         if (this.t().isEnabled()) {
            tNTTagGamer.b(this.t().getLosers());
         }
      }
   }

   private void a(TNTTagGamer tNTTagGamer) {
      tNTTagGamer.a(1);
      Arrays.sort(this.gamers, Comparator.comparingInt(TNTTagGamer::n).reversed());
      Context context = Contexts.a(this.f, this.gamers);

      for (TNTTagGamer tNTTagGamer2 : this.gamers2) {
         tNTTagGamer2.sendMessages(this.getMessages().getEndingTop(), context);
         tNTTagGamer2.a(this.getMessages().getSidebarPlaying(), tNTTagGamer2);
         if (!tNTTagGamer2.getSpectatorOptions().g() && this.t().isEnabled()) {
            tNTTagGamer2.b(tNTTagGamer2 == tNTTagGamer ? this.t().getWinner() : this.t().getLosers());
         }
      }

      this.getPhase().stop();
   }
}
