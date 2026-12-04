package ro.fr33styler.arcade.engine.leaderboard.model;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;

public class LeaderboardToggle {
   private final String a;
   private final LeaderboardToggleSettings b;
   private final DefaultEngine c;
   private final List<String> d = new ArrayList<>();

   public LeaderboardToggle(DefaultEngine var1, String var2, LeaderboardToggleSettings var3) {
      this.a = var2;
      this.b = var3;
      this.c = var1;
   }

   public String a() {
      return this.a;
   }

   public Location b() {
      return this.b.a();
   }

   public LeaderboardToggleSettings c() {
      return this.b;
   }

   public DefaultEngine d() {
      return this.c;
   }

   public List<String> e() {
      return this.d;
   }

   public void f() {
      this.d.clear();

      for (String var2 : this.b.b()) {
         LeaderboardGroup var3 = (LeaderboardGroup)this.c.h().b().get(var2);
         if (var3 != null) {
            if (this.d.isEmpty() && var3.d().isEmpty()) {
               return;
            }

            if (this.d.isEmpty()) {
               this.d.addAll(var3.d().keySet());
            } else {
               this.d.retainAll(var3.d().keySet());
            }
         }
      }
   }
}
