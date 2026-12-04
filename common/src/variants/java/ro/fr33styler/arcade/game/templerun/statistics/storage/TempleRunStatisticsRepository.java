package ro.fr33styler.arcade.game.templerun.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.game.templerun.statistics.TempleRunStatistics;

import java.sql.ResultSet;

public class TempleRunStatisticsRepository extends GameStatisticsRepository {
   public TempleRunStatisticsRepository(DefaultEngine var1) {
      super(var1, "temple_run");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
   }

   public void a(TempleRunStatistics var1) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", var2 -> {
         var2.setString(1, var1.getUUID().toString());

         try (ResultSet var3 = var2.executeQuery()) {
            if (var3.next()) {
               this.a(var1, var3);
            }

            var1.a(true);
         }
      });
   }

   private void a(TempleRunStatistics var1, ResultSet var2) throws java.sql.SQLException {
      var1.b(var2.getString("options"));
      var1.a(var2.getInt("wins"));
      var1.c(var2.getInt("win_streak"));
      var1.d(var2.getInt("current_win_streak"));
      var1.b(var2.getInt("loses"));
      var1.e(var2.getInt("attempts"));
      var1.f(var2.getInt("coins_collected"));
   }

   public void b(TempleRunStatistics var1) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", var2 -> {
         var2.setString(1, var1.getUUID().toString());

         try (ResultSet var3 = var2.executeQuery()) {
            if (var3.next()) {
               this.c(var1);
            } else {
               this.d(var1);
            }
         }
      });
   }

   private void d(TempleRunStatistics var1) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", var1x -> {
         var1x.setString(1, var1.getUUID().toString());
         var1x.setString(2, var1.c());
         var1x.setInt(3, var1.getWins());
         var1x.setInt(4, var1.getWinStreak());
         var1x.setInt(5, var1.getCurrentWinStreak());
         var1x.setInt(6, var1.getLoses());
         var1x.setInt(7, var1.d());
         var1x.setInt(8, var1.e());
         var1x.executeUpdate();
      });
   }

   public void c(TempleRunStatistics var1) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, attempts = ?, coins_collected = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var1x -> {
               var1x.setString(1, var1.c());
               var1x.setInt(2, var1.getWins());
               var1x.setInt(3, var1.getWinStreak());
               var1x.setInt(4, var1.getCurrentWinStreak());
               var1x.setInt(5, var1.getLoses());
               var1x.setInt(6, var1.d());
               var1x.setInt(7, var1.e());
               var1x.setString(8, var1.getUUID().toString());
               var1x.executeUpdate();
            }
         );
   }

   public void a(TempleRunGamer var1) {
      this.a(this.b + "_weekly", var1);
      this.a(this.b + "_monthly", var1);
   }

   private void a(String var1, TempleRunGamer var2) {
      this.a().a("SELECT id FROM " + var1 + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", var3 -> {
         var3.setString(1, var2.getUUID().toString());

         try (ResultSet var4 = var3.executeQuery()) {
            if (var4.next()) {
               this.b(var1, var2);
            } else {
               this.c(var1, var2);
            }
         }
      });
   }

   private void b(String var1, TempleRunGamer var2) {
      String var3 = "current_win_streak";
      if (var2.getWins() > 0) {
         var3 = "current_win_streak + 1";
      } else if (var2.getLoses() > 0) {
         var3 = "0";
      }

      String var4 = this.a() instanceof MysqlDatabase ? "GREATEST" : "MAX";
      this.a()
         .a(
            "UPDATE "
               + var1
               + " SET wins = wins + ?, win_streak = "
               + var4
               + "(win_streak, "
               + var3
               + "), current_win_streak = "
               + var3
               + ", loses = loses + ?, attempts = attempts + ?, coins_collected = coins_collected + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var1x -> {
               var1x.setInt(1, var2.getWins());
               var1x.setInt(2, var2.getLoses());
               var1x.setInt(3, var2.q());
               var1x.setInt(4, var2.n());
               var1x.setString(5, var2.getUUID().toString());
               var1x.executeUpdate();
            }
         );
   }

   private void c(String var1, TempleRunGamer var2) {
      this.a().a("INSERT INTO " + var1 + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", var1x -> {
         var1x.setString(1, var2.getUUID().toString());
         var1x.setInt(2, var2.getWins());
         var1x.setInt(3, var2.getWins());
         var1x.setInt(4, var2.getWins());
         var1x.setInt(5, var2.getLoses());
         var1x.setInt(6, var2.q());
         var1x.setInt(7, var2.n());
         var1x.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, attempts INT, coins_collected INT);"
         );
   }

   private void f() {
      this.a().b("DROP TABLE IF EXISTS " + this.b + ";");
      this.a().b("DROP TABLE IF EXISTS " + this.b + "_weekly;");
      this.a().b("DROP TABLE IF EXISTS " + this.b + "_monthly;");
      if (this.a() instanceof MysqlDatabase) {
         this.a().b("RENAME TABLE " + this.b + "_new TO " + this.b + ";");
         this.a().b("RENAME TABLE " + this.b + "_weekly_new TO " + this.b + "_weekly;");
         this.a().b("RENAME TABLE " + this.b + "_monthly_new TO " + this.b + "_monthly;");
      } else {
         this.a().b("ALTER TABLE " + this.b + "_new RENAME TO " + this.b + ";");
         this.a().b("ALTER TABLE " + this.b + "_weekly_new RENAME TO " + this.b + "_weekly;");
         this.a().b("ALTER TABLE " + this.b + "_monthly_new RENAME TO " + this.b + "_monthly;");
      }
   }

   private void g() {
      if (this.a().a(this.b, "wins") && !this.a().a(this.b, "current_win_streak")) {
         this.a.getLogger().sendWarn("Upgrading " + this.b + " to the newer format. Please don't stop the server!");
         this.e();
         this.a(this.b, true);
         this.a(this.b + "_weekly", false);
         this.a(this.b + "_monthly", false);
         if (!this.b.equals(this.a().b())) {
            this.a().b("DROP TABLE IF EXISTS " + this.b + "_time;");
         }

         this.f();
      }
   }

   private void a(String var1, boolean var2) {
      this.a()
         .b(
            "SELECT * from " + var1 + ";",
            var3 -> {
               try (ResultSet var4 = var3.executeQuery()) {
                  while (var4.next()) {
                     String var5 = var4.getString("uuid");
                     String var6 = var4.getString("name");
                     int var7 = var4.getInt("wins");
                     int var8 = var4.getInt("loses");
                     int var9 = var4.getInt("attempts");
                     int var10 = var4.getInt("coins");
                     String var11 = this.a() instanceof MysqlDatabase ? "IGNORE" : "OR IGNORE";
                     this.a().b("INSERT " + var11 + " INTO " + this.a().b() + "_id(uuid, name) VALUES (?, ?);", var2xx -> {
                        var2xx.setString(1, var5);
                        var2xx.setString(2, var6);
                        var2xx.executeUpdate();
                     });
                     if (var2) {
                        String var12 = var4.getString("options");
                        this.a()
                           .b(
                              "INSERT "
                                 + var11
                                 + " INTO "
                                 + var1
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);",
                              var6x -> {
                                 var6x.setString(1, var5);
                                 var6x.setString(2, var12);
                                 var6x.setInt(3, var7);
                                 var6x.setInt(4, 0);
                                 var6x.setInt(5, 0);
                                 var6x.setInt(6, var8);
                                 var6x.setInt(7, var9);
                                 var6x.setInt(8, var10);
                                 var6x.executeUpdate();
                              }
                           );
                     } else {
                        this.a()
                           .b(
                              "INSERT "
                                 + var11
                                 + " INTO "
                                 + var1
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);",
                              var5x -> {
                                 var5x.setString(1, var5);
                                 var5x.setInt(2, var7);
                                 var5x.setInt(3, 0);
                                 var5x.setInt(4, 0);
                                 var5x.setInt(5, var8);
                                 var5x.setInt(6, var9);
                                 var5x.setInt(7, var10);
                                 var5x.executeUpdate();
                              }
                           );
                     }
                  }
               }
            }
         );
   }
}
