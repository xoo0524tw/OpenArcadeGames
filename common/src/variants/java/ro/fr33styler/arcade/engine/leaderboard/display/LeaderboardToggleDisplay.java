package ro.fr33styler.arcade.engine.leaderboard.display;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class LeaderboardToggleDisplay implements Context, Viewable {
   private int a;
   private final LeaderboardToggle b;
   private final Hologram c;

   public LeaderboardToggleDisplay(LeaderboardToggle var1) {
      this.c = new Hologram(var1.b());
      this.b = var1;
   }

   public LeaderboardToggle a() {
      return this.b;
   }

   public int b() {
      return this.a;
   }

   public void a(int var1) {
      this.a = var1;
   }

   public boolean b(int var1) {
      return this.c.a(var1);
   }

   public Location c() {
      return this.c.c();
   }

   public Set<UUID> d() {
      return this.c.d();
   }

   public LeaderboardSource c(int var1) {
      if (this.b.e().isEmpty()) {
         return null;
      }

      for (String var3 : this.b.c().b()) {
         LeaderboardGroup var4 = (LeaderboardGroup)this.b.d().h().b().get(var3);
         if (var4 != null) {
            int var5 = var1 % this.b.e().size();
            return (LeaderboardSource)var4.d().get(this.b.e().get(var5));
         }
      }

      return null;
   }

   public void a(Player var1, boolean var2) {
      this.c.a(var1, var2);
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "mode_1" -> this.c(this.b()).c();
         case "mode_2" -> this.c(this.b() + 1).c();
         case "mode_3" -> this.c(this.b() + 2).c();
         default -> null;
      };
   }

   public void a(ServerPlatform var1, List<Text> var2) {
      if (this.b.e().isEmpty()) {
         this.c.a(var1, new String[]{ChatColor.RED + "No modes found!"});
      } else {
         this.c.a(var1, TextRenderer.a(var2, this));
      }
   }
}
