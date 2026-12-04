package ro.fr33styler.arcade.engine.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardEntry;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;

import java.sql.ResultSet;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public abstract class GameStatisticsRepository {
   protected final DefaultEngine a;
   protected final String b;

   public GameStatisticsRepository(DefaultEngine var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   protected SqlDatabase a() {
      return this.a.c().d();
   }

   public abstract void b();

   public void a(String var1, String var2, Consumer<LeaderboardEntry[]> var3) {
      this.a()
         .a(
            "SELECT b.name, a." + var2 + " FROM " + var1 + " a LEFT JOIN " + this.a().b() + "_id b ON b.id = a.id ORDER BY a." + var2 + " DESC LIMIT 10;",
            var2x -> {
               int var3x = 0;
               LeaderboardEntry[] var4 = new LeaderboardEntry[10];

               try (ResultSet var5 = var2x.executeQuery()) {
                  while (var5.next()) {
                     var4[var3x++] = new LeaderboardEntry(var5.getString(1), var5.getInt(2));
                  }
               }

               while (var3x < 10) {
                  var4[var3x++] = new LeaderboardEntry(this.a.g().Y(), 0);
               }

               Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> var3.accept(var4));
            }
         );
   }

   public void a(Player var1, String var2, String var3, BiConsumer<LeaderboardEntry, Integer> var4) {
      this.a()
         .a(
            "SELECT a."
               + var3
               + ", (SELECT COUNT(*) FROM "
               + var2
               + " b WHERE b."
               + var3
               + " > a."
               + var3
               + ") + 1 AS position FROM "
               + var2
               + " a WHERE a.id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var3x -> {
               var3x.setString(1, var1.getUniqueId().toString());

               try (ResultSet var4x = var3x.executeQuery()) {
                  if (var4x.next()) {
                     int var5 = var4x.getInt(2);
                     LeaderboardEntry var6 = new LeaderboardEntry(var1.getName(), var4x.getInt(1));
                     if (this.a.getPlugin().isEnabled()) {
                        Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> var4.accept(var6, var5));
                     }
                  }
               }
            }
         );
   }

   public void c() {
      this.a().a("DELETE FROM " + this.b + "_monthly");
   }

   public void d() {
      this.a().a("DELETE FROM " + this.b + "_weekly");
   }
}
