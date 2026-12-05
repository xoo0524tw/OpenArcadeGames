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
   private int timeLeft;
   private final PropHuntTeam team;
   private final PropHuntTeam seekerTeam;
   private PropHuntGamer[] gamers;
   private final PropHuntMap map;
   private final PropHuntManager manager;
   private final Map<UUID, PropHuntProp> props = new HashMap<>();
   private final Lifecycle lifecycle = new PropHuntLifecycle(this);
   private final Map<UUID, List<UUID>> propInspectors = new HashMap<>();
   private final DefaultGamerSet<PropHuntGamer> gamerSet = new DefaultGamerSet();
   private final Set<GameAction> set = EnumSet.of(GameAction.HUNGER, GameAction.HEALTH_REGAIN, GameAction.BLOCK_BREAK, GameAction.BLOCK_PLACE, GameAction.ITEM_DROP, GameAction.ITEM_PICKUP, GameAction.CLICK);

   public PropHuntGame(PropHuntManager manager2, PropHuntMap propHuntMap) {
      this.map = propHuntMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
      this.team = new PropHuntTeam(this.getMessages().getTeamHider(), this.getScoreboard());
      this.team.getScoreboardTeam().setColor(ChatColor.GRAY);
      this.team.getScoreboardTeam().setCanSeeFriendlyInvisibles(true);
      this.seekerTeam = new PropHuntTeam(this.getMessages().getTeamSeeker(), this.getScoreboard());
      this.seekerTeam.getScoreboardTeam().setColor(ChatColor.GREEN);
      if (this.getSettings().isHideSeekerNameTag()) {
         this.seekerTeam.getScoreboardTeam().setNameTagVisibility(TeamRule.FOR_OWN_TEAM);
      }
   }

   public int getTimeLeft() {
      return this.timeLeft;
   }

   public void setTimeLeft(int index) {
      this.timeLeft = index;
   }

   public PropHuntMap getMap() {
      return this.map;
   }

   public PropHuntTeam getHiderTeam() {
      return this.team;
   }

   public PropHuntTeam getSeekerTeam() {
      return this.seekerTeam;
   }

   public Map<UUID, PropHuntProp> getProps() {
      return this.props;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public PropHuntMessages getMessages() {
      return this.manager.getMessages();
   }

   private PropHuntConfiguration getConfiguration() {
      PropHuntConfiguration propHuntConfiguration = (PropHuntConfiguration)this.getManager().getPerGameConfigurations().get(this.getMap().getId());
      return propHuntConfiguration == null ? this.getManager().getConfiguration() : propHuntConfiguration;
   }

   public PropHuntSettings getSettings() {
      return this.getConfiguration().getSettings();
   }

   public PropHuntRewards getRewards() {
      return this.getConfiguration().getRewards();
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

   public Map<UUID, List<UUID>> getPropInspectors() {
      return this.propInspectors;
   }

   @Override
   public DefaultGamerSet<PropHuntGamer> getGamers() {
      return this.gamerSet;
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "time_left" -> Strings.formatDuration(this.timeLeft);
         case "hiders_alive" -> String.valueOf(this.team.getList().size());
         case "seekers_alive" -> String.valueOf(this.seekerTeam.getList().size());
         default -> super.getVariable(text);
      };
   }

   public PropHuntProp findPropAt(Location location) {
      PropHuntProp propHuntProp = null;

      for (PropHuntProp propHuntProp2 : this.props.values()) {
         if (Locations.distanceSquared(propHuntProp2.getLocation(), location) <= 0.7) {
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

   public PropHuntProp raycastProp(Location location) {
      PropHuntProp propHuntProp = null;
      Vector vector = location.getDirection().multiply(0.3);

      for (int index = 0; index < 10; index++) {
         for (PropHuntProp propHuntProp2 : this.props.values()) {
            if (Locations.distanceSquared(propHuntProp2.getLocation(), location) <= 0.7) {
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

   public void checkWinCondition() {
      if (this.team.getList().isEmpty()) {
         for (PropHuntGamer propHuntGamer : this.gamerSet) {
            propHuntGamer.sendTitle(this.getMessages().getTitleSeekersWon(), this.getMessages().getSubtitleSeekersWon(), 0, 80, 0);
         }

         this.finishGame(this.seekerTeam);
      } else if (this.seekerTeam.getList().isEmpty()) {
         for (PropHuntGamer propHuntGamer2 : this.gamerSet) {
            propHuntGamer2.sendTitle(this.getMessages().getTitleHidersWon(), this.getMessages().getTitleHidersWonOnQuit(), 0, 80, 0);
         }

         this.finishGame(this.team);
      }
   }

   public void finishGame(PropHuntTeam propHuntTeam) {
      Arrays.sort(this.gamers, Comparator.comparingInt(PropHuntGamer::getKills).reversed());
      Context context = Contexts.withVariables(Contexts.withPodium(this.manager, this.gamers), text -> {
         return switch (text) {
            case "winner" -> propHuntTeam.getName();
            case "winner_color" -> (propHuntTeam == this.team ? ChatColor.AQUA : ChatColor.RED).toString();
            case "first_kills" -> String.valueOf(this.gamers.length > 0 ? this.gamers[0].getKills() : 0);
            case "second_kills" -> String.valueOf(this.gamers.length > 1 ? this.gamers[1].getKills() : 0);
            case "third_kills" -> String.valueOf(this.gamers.length > 2 ? this.gamers[2].getKills() : 0);
            default -> null;
         };
      });

      for (PropHuntGamer propHuntGamer : this.gamerSet) {
         propHuntGamer.sendMessages(this.getMessages().getEndingTop(), context);
         propHuntGamer.updateSidebar(this.getMessages().getSidebarPlaying(), propHuntGamer);
         if (!propHuntGamer.getSpectatorOptions().isExternal()) {
            if (propHuntTeam == propHuntGamer.getTeam()) {
               if (propHuntGamer.getLoses() == 0) {
                  propHuntGamer.setWins(1);
                  if (propHuntTeam == this.team) {
                     propHuntGamer.setHiderWins(1);
                  } else {
                     propHuntGamer.setSeekerWins(1);
                  }
               }

               if (this.getRewards().isEnabled()) {
                  propHuntGamer.setRewardCommands(this.getRewards().getWinners(), text2 -> text2.replace("%team%", propHuntGamer.getTeam().getName()));
               }
            } else if (this.getRewards().isEnabled()) {
               propHuntGamer.setRewardCommands(this.getRewards().getLosers(), text3 -> text3.replace("%team%", propHuntGamer.getTeam().getName()));
            }
         }
      }

      this.getPhase().stop();
   }
}
