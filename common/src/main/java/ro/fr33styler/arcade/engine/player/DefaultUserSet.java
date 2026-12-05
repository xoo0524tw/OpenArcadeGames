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

   public void a() {
      Bukkit.getOnlinePlayers().forEach(this::a);
   }

   public void b() {
      Bukkit.getOnlinePlayers().forEach(this::b);
      this.map.clear();
   }

   public DefaultUser a(Player player) {
      DefaultUser defaultUser = new DefaultUser(this.engine, player);
      this.map.put(player.getUniqueId(), defaultUser);
      defaultUser.n();
      return defaultUser;
   }

   public DefaultUser b(Player player) {
      DefaultUser defaultUser = (DefaultUser)super.b(player.getUniqueId());
      if (defaultUser != null) {
         defaultUser.o();
         if (defaultUser.b()) {
            player.closeInventory();
         }

         if (defaultUser.g()) {
            defaultUser.getArenaSetup().h();
         }
      }

      return defaultUser;
   }

   public void a(long longVal) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.b(longVal);
         if (defaultUser.g() && defaultUser.getArenaSetup().g() > 0) {
            defaultUser.getArenaSetup().a(defaultUser.getArenaSetup().g() - 1);
         }
      }
   }

   public void a(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.a(leaderboardGroup);
      }
   }

   public void b(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.b(leaderboardGroup);
      }
   }

   public void c(LeaderboardGroup leaderboardGroup) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.c(leaderboardGroup);
      }
   }

   public void a(LeaderboardToggle leaderboardToggle) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.a(leaderboardToggle);
      }
   }

   public void b(LeaderboardToggle leaderboardToggle) {
      for (DefaultUser defaultUser : this.map.values()) {
         defaultUser.b(leaderboardToggle);
      }
   }

   public void forEachUser(Consumer<User> consumer) {
      this.map.values().forEach(consumer);
   }
}
