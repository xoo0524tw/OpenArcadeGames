package ro.fr33styler.arcade.game.bomblobbers;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersConfiguration;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.config.reward.BombLobbersRewards;
import ro.fr33styler.arcade.game.bomblobbers.lifecycle.BombLobbersLifecycle;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeamColor;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.TNTPrimed;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class BombLobbersGame extends AbstractGame implements GameEventHandler {
   private int c;
   private final BombLobbersTeam team;
   private final BombLobbersTeam team3;
   private BombLobbersGamer[] gamers;
   private final BombLobbersMap g;
   private final BombLobbersManager manager;
   private final Map<UUID, TNTPrimed> i = new HashMap<>();
   private final Lifecycle lifecycle = new BombLobbersLifecycle(this);
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final DefaultGamerSet<BombLobbersGamer> gamers2 = new DefaultGamerSet();

   public BombLobbersGame(BombLobbersManager manager2, BombLobbersMap bombLobbersMap) {
      this.g = bombLobbersMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.team = new BombLobbersTeam(this, BombLobbersTeamColor.RED);
      this.team3 = new BombLobbersTeam(this, BombLobbersTeamColor.BLUE);
      this.set.remove(GameAction.DAMAGE);
   }

   public BombLobbersMap getMap() {
      return this.g;
   }

   public BombLobbersTeam getTeam() {
      return this.team;
   }

   public BombLobbersTeam getTeam3() {
      return this.team3;
   }

   public Map<UUID, TNTPrimed> r() {
      return this.i;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public BombLobbersMessages getMessages() {
      return this.manager.getMessages();
   }

   private BombLobbersConfiguration y() {
      BombLobbersConfiguration bombLobbersConfiguration = (BombLobbersConfiguration)this.getManager().H().get(this.getMap().getId());
      return bombLobbersConfiguration == null ? this.getManager().getConfiguration() : bombLobbersConfiguration;
   }

   public BombLobbersSettings getSettings() {
      return this.y().getSettings();
   }

   public BombLobbersRewards u() {
      return this.y().getRewards();
   }

   public BombLobbersManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public void setGamers(BombLobbersGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public int w() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   @Override
   public DefaultGamerSet<BombLobbersGamer> getGamers() {
      return this.gamers2;
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "time_left" -> Strings.a(this.c);
         case "red_alive" -> String.valueOf(this.team.f());
         case "blue_alive" -> String.valueOf(this.team3.f());
         default -> super.getVariable(text);
      };
   }

   public void x() {
      if (this.team.f() == 0) {
         this.a(this.team3);
      } else if (this.team3.f() == 0) {
         this.a(this.team);
      }
   }

   public void a(BombLobbersTeam bombLobbersTeam) {
      Arrays.sort(this.gamers, Comparator.comparingInt(BombLobbersGamer::m).reversed());
      Context context = Contexts.a(this.manager, this.gamers);

      for (BombLobbersGamer bombLobbersGamer : this.gamers2) {
         bombLobbersGamer.sendMessages(this.getMessages().getEndingTop(), context);
         bombLobbersGamer.a(this.getMessages().getSidebarPlaying(), bombLobbersGamer);
         if (!bombLobbersGamer.getSpectatorOptions().g()) {
            if (bombLobbersTeam != null && bombLobbersTeam == bombLobbersGamer.getTeam()) {
               bombLobbersGamer.a(1);
               bombLobbersGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.u().isEnabled()) {
                  bombLobbersGamer.a(this.u().getWinners(), text -> text.replace("%team%", bombLobbersGamer.getTeam().c()));
               }
            } else {
               bombLobbersGamer.b(1);
               bombLobbersGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.u().isEnabled()) {
                  bombLobbersGamer.a(this.u().getLosers(), text2 -> text2.replace("%team%", bombLobbersGamer.getTeam().c()));
               }
            }
         }
      }

      this.getPhase().stop();
   }
}
