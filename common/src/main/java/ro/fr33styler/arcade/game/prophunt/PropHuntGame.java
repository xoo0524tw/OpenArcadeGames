package ro.fr33styler.arcade.game.prophunt;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntConfiguration;
import ro.fr33styler.arcade.game.prophunt.config.PropHuntSettings;
import ro.fr33styler.arcade.game.prophunt.config.message.PropHuntMessages;
import ro.fr33styler.arcade.game.prophunt.config.reward.PropHuntRewards;
import ro.fr33styler.arcade.game.prophunt.lifecycle.PropHuntLifecycle;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.team.PropHuntTeam;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PropHuntGame extends AbstractGame implements GameEventHandler {
   private int c;
   private final PropHuntTeam team;
   private final PropHuntTeam team2;
   private PropHuntGamer[] gamers;
   private final PropHuntMap g;
   private final PropHuntManager manager;
   private final Map<UUID, PropHuntProp> i = new HashMap<>();
   private final Lifecycle lifecycle = new PropHuntLifecycle(this);
   private final Map<UUID, List<UUID>> k = new HashMap<>();
   private final DefaultGamerSet<PropHuntGamer> gamers2 = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.of(GameAction.HUNGER, GameAction.HEALTH_REGAIN, GameAction.BLOCK_BREAK, GameAction.BLOCK_PLACE, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP, GameAction.CLICK);

   public PropHuntGame(PropHuntManager manager2, PropHuntMap propHuntMap) {
      this.g = propHuntMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.team = new PropHuntTeam(this.getMessages().getTeamHider(), this.getScoreboard());
      this.team.getScoreboardTeam().setColor(ChatColor.GRAY);
      this.team.getScoreboardTeam().setCanSeeFriendlyInvisibles(true);
      this.team2 = new PropHuntTeam(this.getMessages().getTeamSeeker(), this.getScoreboard());
      this.team2.getScoreboardTeam().setColor(ChatColor.GREEN);
      if (this.getSettings().isHideSeekerNameTag()) {
         this.team2.getScoreboardTeam().setNameTagVisibility(TeamRule.FOR_OWN_TEAM);
      }
   }

   public int o() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   public PropHuntMap getMap() {
      return this.g;
   }

   public PropHuntTeam getTeam4() {
      return this.team;
   }

   public PropHuntTeam getTeam2() {
      return this.team2;
   }

   public Map<UUID, PropHuntProp> s() {
      return this.i;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public PropHuntMessages getMessages() {
      return this.manager.getMessages();
   }

   private PropHuntConfiguration z() {
      PropHuntConfiguration propHuntConfiguration = (PropHuntConfiguration)this.getManager().H().get(this.getMap().getId());
      return propHuntConfiguration == null ? this.getManager().getConfiguration4() : propHuntConfiguration;
   }

   public PropHuntSettings getSettings() {
      return this.z().getSettings();
   }

   public PropHuntRewards v() {
      return this.z().getRewards();
   }

   public PropHuntManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public void setGamers(PropHuntGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public Map<UUID, List<UUID>> x() {
      return this.k;
   }

   @Override
   public DefaultGamerSet<PropHuntGamer> getGamers() {
      return this.gamers2;
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "time_left" -> Strings.a(this.c);
         case "hiders_alive" -> String.valueOf(this.team.getList().size());
         case "seekers_alive" -> String.valueOf(this.team2.getList().size());
         default -> super.getVariable(text);
      };
   }

   public PropHuntProp a(Location location) {
      PropHuntProp propHuntProp = null;

      for (PropHuntProp propHuntProp2 : this.i.values()) {
         if (Locations.b(propHuntProp2.getLocation(), location) <= 0.7) {
            if (propHuntProp2.getOwner() != null) {
               return propHuntProp2;
            }

            if (propHuntProp == null) {
               propHuntProp = propHuntProp2;
            }
         }
      }

      return propHuntProp;
   }

   public PropHuntProp b(Location location) {
      PropHuntProp propHuntProp = null;
      Vector vector = location.getDirection().multiply(0.3);

      for (int index = 0; index < 10; index++) {
         for (PropHuntProp propHuntProp2 : this.i.values()) {
            if (Locations.b(propHuntProp2.getLocation(), location) <= 0.7) {
               if (propHuntProp2.getOwner() != null) {
                  return propHuntProp2;
               }

               if (propHuntProp == null) {
                  propHuntProp = propHuntProp2;
               }
            }
         }

         location.add(vector);
      }

      return propHuntProp;
   }

   public void y() {
      if (this.team.getList().isEmpty()) {
         for (PropHuntGamer propHuntGamer : this.gamers2) {
            propHuntGamer.sendTitle(this.getMessages().getTitleSeekersWon(), this.getMessages().getSubtitleSeekersWon(), 0, 80, 0);
         }

         this.a(this.team2);
      } else if (this.team2.getList().isEmpty()) {
         for (PropHuntGamer propHuntGamer2 : this.gamers2) {
            propHuntGamer2.sendTitle(this.getMessages().getTitleHidersWon(), this.getMessages().getTitleHidersWonOnQuit(), 0, 80, 0);
         }

         this.a(this.team);
      }
   }

   public void a(PropHuntTeam propHuntTeam) {
      Arrays.sort(this.gamers, Comparator.comparingInt(PropHuntGamer::n).reversed());
      Context context = Contexts.a(Contexts.a(this.manager, this.gamers), text -> {
         return switch (text) {
            case "winner" -> propHuntTeam.a();
            case "winner_color" -> (propHuntTeam == this.team ? ChatColor.AQUA : ChatColor.RED).toString();
            case "first_kills" -> String.valueOf(this.gamers.length > 0 ? this.gamers[0].n() : 0);
            case "second_kills" -> String.valueOf(this.gamers.length > 1 ? this.gamers[1].n() : 0);
            case "third_kills" -> String.valueOf(this.gamers.length > 2 ? this.gamers[2].n() : 0);
            default -> null;
         };
      });

      for (PropHuntGamer propHuntGamer : this.gamers2) {
         propHuntGamer.sendMessages(this.getMessages().getEndingTop(), context);
         propHuntGamer.a(this.getMessages().getSidebarPlaying(), propHuntGamer);
         if (!propHuntGamer.getSpectatorOptions().g()) {
            if (propHuntTeam == propHuntGamer.getTeam6()) {
               if (propHuntGamer.getLoses() == 0) {
                  propHuntGamer.a(1);
                  if (propHuntTeam == this.team) {
                     propHuntGamer.c(1);
                  } else {
                     propHuntGamer.d(1);
                  }
               }

               if (this.v().isEnabled()) {
                  propHuntGamer.a(this.v().getWinners(), text2 -> text2.replace("%team%", propHuntGamer.getTeam6().a()));
               }
            } else if (this.v().isEnabled()) {
               propHuntGamer.a(this.v().getLosers(), text3 -> text3.replace("%team%", propHuntGamer.getTeam6().a()));
            }
         }
      }

      this.getPhase().stop();
   }
}
