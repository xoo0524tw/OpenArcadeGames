package ro.fr33styler.arcade.game.partygames.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;

import java.sql.ResultSet;
import java.util.UUID;

public class PartyGamesStatisticsRepository extends GameStatisticsRepository {
   public PartyGamesStatisticsRepository(DefaultEngine var1) {
      super(var1, "party_games");
   }

   @Override
   public void b() {
      this.g();
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
   }

   public void a(PartyGamesStatistics var1) {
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

   private void a(PartyGamesStatistics var1, ResultSet var2) throws java.sql.SQLException {
      var1.b(var2.getString("options"));
      var1.a(var2.getInt("wins"));
      var1.c(var2.getInt("win_streak"));
      var1.d(var2.getInt("current_win_streak"));
      var1.b(var2.getInt("loses"));
   }

   public void b(PartyGamesStatistics var1) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", var2 -> {
         var2.setString(1, var1.getUUID().toString());

         try (ResultSet var3 = var2.executeQuery()) {
            if (var3.next()) {
               this.d(var1);
            } else {
               this.c(var1);
            }
         }
      });
   }

   private void c(PartyGamesStatistics var1) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", var1x -> {
         var1x.setString(1, var1.getUUID().toString());
         var1x.setString(2, var1.c());
         var1x.setInt(3, var1.getWins());
         var1x.setInt(4, var1.getWinStreak());
         var1x.setInt(5, var1.getCurrentWinStreak());
         var1x.setInt(6, var1.getLoses());
         var1x.executeUpdate();
      });
   }

   private void d(PartyGamesStatistics var1) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var1x -> {
               var1x.setString(1, var1.c());
               var1x.setInt(2, var1.getWins());
               var1x.setInt(3, var1.getWinStreak());
               var1x.setInt(4, var1.getCurrentWinStreak());
               var1x.setInt(5, var1.getLoses());
               var1x.setString(6, var1.getUUID().toString());
               var1x.executeUpdate();
            }
         );
   }

   public void a(UUID var1, PartyGamesTeamMember var2) {
      this.b(this.b, var1, var2);
   }

   public void b(UUID var1, PartyGamesTeamMember var2) {
      this.a(this.b + "_weekly", var1, var2);
      this.a(this.b + "_monthly", var1, var2);
   }

   private void a(String var1, UUID var2, PartyGamesTeamMember var3) {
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

   private void b(String var1, UUID var2, PartyGamesTeamMember var3) {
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
               + ", loses = loses + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            var2x -> {
               var2x.setInt(1, var3.getWins());
               var2x.setInt(2, var3.getLoses());
               var2x.setString(3, var2.toString());
               var2x.executeUpdate();
            }
         );
   }

   private void c(String var1, UUID var2, PartyGamesTeamMember var3) {
      this.a().a("INSERT INTO " + var1 + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);", var2x -> {
         var2x.setString(1, var2.toString());
         var2x.setInt(2, var3.getWins());
         var2x.setInt(3, var3.getWins());
         var2x.setInt(4, var3.getWins());
         var2x.setInt(5, var3.getLoses());
         var2x.executeUpdate();
      });
   }

   private void e() {
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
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
                     String var9 = this.a() instanceof MysqlDatabase ? "IGNORE" : "OR IGNORE";
                     this.a().b("INSERT " + var9 + " INTO " + this.a().b() + "_id(uuid, name) VALUES (?, ?);", var2xx -> {
                        var2xx.setString(1, var5);
                        var2xx.setString(2, var6);
                        var2xx.executeUpdate();
                     });
                     if (var2) {
                        String var10 = var4.getString("options");
                        this.a()
                           .b(
                              "INSERT "
                                 + var9
                                 + " INTO "
                                 + var1
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);",
                              var4x -> {
                                 var4x.setString(1, var5);
                                 var4x.setString(2, var10);
                                 var4x.setInt(3, var7);
                                 var4x.setInt(4, 0);
                                 var4x.setInt(5, 0);
                                 var4x.setInt(6, var8);
                                 var4x.executeUpdate();
                              }
                           );
                     } else {
                        this.a()
                           .b(
                              "INSERT " + var9 + " INTO " + var1 + "_new VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);",
                              var3x -> {
                                 var3x.setString(1, var5);
                                 var3x.setInt(2, var7);
                                 var3x.setInt(3, 0);
                                 var3x.setInt(4, 0);
                                 var3x.setInt(5, var8);
                                 var3x.executeUpdate();
                              }
                           );
                     }
                  }
               }
            }
         );
   }
}
