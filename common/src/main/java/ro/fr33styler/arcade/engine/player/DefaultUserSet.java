package ro.fr33styler.arcade.engine.player;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;

import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.player.User;
import ro.fr33styler.arcade.api.engine.player.UserSet;

public class DefaultUserSet extends PlayerRegistry<DefaultUser> implements UserSet {
   private final DefaultEngine engine;

   public DefaultUserSet(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public void loadOnlineUsers() {
      Bukkit.getOnlinePlayers().forEach(this::addUser);
   }

   public void unloadOnlineUsers() {
      Bukkit.getOnlinePlayers().forEach(this::removeUser);
      this.map.clear();
   }

   public DefaultUser addUser(Player player) {
      DefaultUser defaultUser = new DefaultUser(this.engine, player);
      this.map.put(player.getUniqueId(), defaultUser);
      defaultUser.injectPacketInterceptor();
      return defaultUser;
   }

   public DefaultUser removeUser(Player player) {
      DefaultUser defaultUser = (DefaultUser)super.remove(player.getUniqueId());
      if (defaultUser != null) {
         defaultUser.ejectPacketInterceptor();
         if (defaultUser.hasOpenMenu()) {
            player.closeInventory();
         }

         if (defaultUser.isInSetup()) {
            defaultUser.getArenaSetup().cleanup();
         }
      }

      return defaultUser;
   }

   public void onTick(long longVal) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.onTick(longVal);
         if (defaultUser.isInSetup() && defaultUser.getArenaSetup().getCancelCountdown() > 0) {
            defaultUser.getArenaSetup().setCancelCountdown(defaultUser.getArenaSetup().getCancelCountdown() - 1);
         }
      }
   }

   public void addLeaderboardGroup(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.addLeaderboardDisplay(leaderboardGroup);
      }
   }

   public void removeLeaderboardGroup(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.removeLeaderboardDisplay(leaderboardGroup);
      }
   }

   public void refreshLeaderboardGroup(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.refreshLeaderboardGroup(leaderboardGroup);
      }
   }

   public void addLeaderboardToggle(LeaderboardToggle leaderboardToggle) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.addLeaderboardToggle(leaderboardToggle);
      }
   }

   public void removeLeaderboardToggle(LeaderboardToggle leaderboardToggle) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.removeLeaderboardToggle(leaderboardToggle);
      }
   }

   public void forEachUser(Consumer<User> consumer) {
      this.map.values().forEach(consumer);
   }
}
