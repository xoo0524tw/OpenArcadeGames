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
   private final DefaultEngine b;

   public DefaultUserSet(DefaultEngine var1) {
      this.b = var1;
   }

   public void a() {
      Bukkit.getOnlinePlayers().forEach(this::a);
   }

   public void b() {
      Bukkit.getOnlinePlayers().forEach(this::b);
      this.a.clear();
   }

   public DefaultUser a(Player var1) {
      DefaultUser var2 = new DefaultUser(this.b, var1);
      this.a.put(var1.getUniqueId(), var2);
      var2.n();
      return var2;
   }

   public DefaultUser b(Player var1) {
      DefaultUser var2 = (DefaultUser)super.b(var1.getUniqueId());
      if (var2 != null) {
         var2.o();
         if (var2.b()) {
            var1.closeInventory();
         }

         if (var2.g()) {
            var2.h().h();
         }
      }

      return var2;
   }

   public void a(long var1) {
      for (DefaultUser var4 : this.a.values()) {
         var4.b(var1);
         if (var4.g() && var4.h().g() > 0) {
            var4.h().a(var4.h().g() - 1);
         }
      }
   }

   public void a(LeaderboardGroup var1) {
      for (DefaultUser var3 : this.a.values()) {
         var3.a(var1);
      }
   }

   public void b(LeaderboardGroup var1) {
      for (DefaultUser var3 : this.a.values()) {
         var3.b(var1);
      }
   }

   public void c(LeaderboardGroup var1) {
      for (DefaultUser var3 : this.a.values()) {
         var3.c(var1);
      }
   }

   public void a(LeaderboardToggle var1) {
      for (DefaultUser var3 : this.a.values()) {
         var3.a(var1);
      }
   }

   public void b(LeaderboardToggle var1) {
      for (DefaultUser var3 : this.a.values()) {
         var3.b(var1);
      }
   }

   public void forEachUser(Consumer<User> var1) {
      this.a.values().forEach(var1);
   }
}
