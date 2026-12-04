package ro.fr33styler.arcade.game.miniwalls.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.sql.ResultSet;
import java.util.UUID;

public class MiniWallsStatisticsRepository extends GameStatisticsRepository {
   public MiniWallsStatisticsRepository(DefaultEngine var1) {
      super(var1, "mini_walls");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
   }

   public void a(MiniWallsStatistics var1) {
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

   private void a(MiniWallsStatistics var1, ResultSet var2) throws java.sql.SQLException {
      var1.b(var2.getString("options"));
      var1.a(var2.getInt("wins"));
      var1.c(var2.getInt("win_streak"));
      var1.d(var2.getInt("current_win_streak"));
      var1.b(var2.getInt("loses"));
      var1.e(var2.getInt("deaths"));
      var1.f(var2.getInt("kills"));
      var1.g(var2.getInt("final_kills"));
      var1.h(var2.getInt("arrows_shot"));
      var1.i(var2.getInt("withers_killed"));
      var1.j(var2.getInt("withers_damage"));
   }

   public void b(MiniWallsStatistics var1) {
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

   private void d(MiniWallsStatistics var1) {
      this.a()
         .a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", var1x -> {
            var1x.setString(1, var1.getUUID().toString());
            var1x.setString(2, var1.c());
            var1x.setInt(3, var1.getWins());
            var1x.setInt(4, var1.getWinStreak());
            var1x.setInt(5, var1.getCurrentWinStreak());
            var1x.setInt(6, var1.getLoses());
            var1x.setInt(7, var1.d());
            var1x.setInt(8, var1.e());
            var1x.setInt(9, var1.f());
            var1x.setInt(10, var1.g());
            var1x.setInt(11, var1.h());
            var1x.setInt(12, var1.i());
            var1x.executeUpdate();
         });
   }

   public void c(MiniWallsStatistics var1) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, deaths = ?, kills = ?, final_kills = ?, arrows_shot = ?, withers_killed = ?, withers_damage = ? WHERE id IN (SELECT id FROM "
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
               var1x.setInt(8, var1.f());
               var1x.setInt(9, var1.g());
               var1x.setInt(10, var1.h());
               var1x.setInt(11, var1.i());
               var1x.setString(12, var1.getUUID().toString());
               var1x.executeUpdate();
            }
         );
   }

   public void a(UUID var1, MiniWallsTeamMember var2) {
      this.b(this.b, var1, var2);
   }

   public void b(UUID var1, MiniWallsTeamMember var2) {
      this.a(this.b + "_weekly", var1, var2);
      this.a(this.b + "_monthly", var1, var2);
   }

   private void a(String var1, UUID var2, MiniWallsTeamMember var3) {
      this.a().a("SELECT id FROM " + var1 + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", var4 -> {
         var4.setString(1, var2.toString());

         try (ResultSet var5 = var4.executeQuery()) {
            if (var5.next()) {
               this.b(var1, var2, var3);
            } else {
               this.c(var1, var2, var3);
            }
         }
      });
   }

   private void b(String var1, UUID var2, MiniWallsTeamMember var3) {
      String var4 = "current_win_streak";
      if (var3.getWins() > 0) {
         var4 = "current_win_streak + 1";
      } else if (var3.getLoses() > 0) {
         var4 = "0";
      }

      String var5 = this.a() instanceof MysqlDatabase ? "GREATEST" : "MAX";
      this.a()
         .a(
            "UPDATE "
               + var1
               + " SET wins = wins + ?, win_streak = "
               + var5
               + "(win_streak, "
               + var4
               + "), current_win_streak = "
               + var4
               + ", loses = loses + ?, deaths = deaths + ?, kills = kills + ?, final_kills = final_kills + ?, arrows_shot = arrows_shot + ?, withers_killed = withers_killed + ?, withers_damage = withers_damage + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var2x -> {
               var2x.setInt(1, var3.getWins());
               var2x.setInt(2, var3.getLoses());
               var2x.setInt(3, var3.r());
               var2x.setInt(4, var3.s());
               var2x.setInt(5, var3.t());
               var2x.setInt(6, var3.u());
               var2x.setInt(7, var3.w());
               var2x.setInt(8, var3.v());
               var2x.setString(9, var2.toString());
               var2x.executeUpdate();
            }
         );
   }

   private void c(String var1, UUID var2, MiniWallsTeamMember var3) {
      this.a().a("INSERT INTO " + var1 + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", var2x -> {
         var2x.setString(1, var2.toString());
         var2x.setInt(2, var3.getWins());
         var2x.setInt(3, var3.getWins());
         var2x.setInt(4, var3.getWins());
         var2x.setInt(5, var3.getLoses());
         var2x.setInt(6, var3.r());
         var2x.setInt(7, var3.s());
         var2x.setInt(8, var3.t());
         var2x.setInt(9, var3.u());
         var2x.setInt(10, var3.w());
         var2x.setInt(11, var3.v());
         var2x.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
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
                     int var9 = var4.getInt("deaths");
                     int var10 = var4.getInt("kills");
                     int var11 = var4.getInt("final_kills");
                     int var12 = var4.getInt("arrows_shot");
                     int var13 = var4.getInt("withers_killed");
                     int var14 = var4.getInt("withers_damage");
                     String var15 = this.a() instanceof MysqlDatabase ? "IGNORE" : "OR IGNORE";
                     this.a().b("INSERT " + var15 + " INTO " + this.a().b() + "_id(uuid, name) VALUES (?, ?);", var2xx -> {
                        var2xx.setString(1, var5);
                        var2xx.setString(2, var6);
                        var2xx.executeUpdate();
                     });
                     if (var2) {
                        String var16 = var4.getString("options");
                        this.a()
                           .b(
                              "INSERT "
                                 + var15
                                 + " INTO "
                                 + var1
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);",
                              var10x -> {
                                 var10x.setString(1, var5);
                                 var10x.setString(2, var16);
                                 var10x.setInt(3, var7);
                                 var10x.setInt(4, 0);
                                 var10x.setInt(5, 0);
                                 var10x.setInt(6, var8);
                                 var10x.setInt(7, var9);
                                 var10x.setInt(8, var10);
                                 var10x.setInt(9, var11);
                                 var10x.setInt(10, var12);
                                 var10x.setInt(11, var13);
                                 var10x.setInt(12, var14);
                                 var10x.executeUpdate();
                              }
                           );
                     } else {
                        this.a()
                           .b(
                              "INSERT "
                                 + var15
                                 + " INTO "
                                 + var1
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);",
                              var9x -> {
                                 var9x.setString(1, var5);
                                 var9x.setInt(2, var7);
                                 var9x.setInt(3, 0);
                                 var9x.setInt(4, 0);
                                 var9x.setInt(5, var8);
                                 var9x.setInt(6, var9);
                                 var9x.setInt(7, var10);
                                 var9x.setInt(8, var11);
                                 var9x.setInt(9, var12);
                                 var9x.setInt(10, var13);
                                 var9x.setInt(11, var14);
                                 var9x.executeUpdate();
                              }
                           );
                     }
                  }
               }
            }
         );
   }
}
