package ro.fr33styler.arcade.game.splegg.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;
import ro.fr33styler.arcade.game.splegg.statistics.SpleggStatistics;

import java.sql.ResultSet;

public class SpleggStatisticsRepository extends GameStatisticsRepository {
   public SpleggStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "splegg");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
   }

   public void a(SpleggStatistics spleggStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(spleggStatistics, var3);
            }

            spleggStatistics.a(true);
         }
      });
   }

   private void a(SpleggStatistics spleggStatistics, ResultSet resultSet) throws java.sql.SQLException {
      spleggStatistics.b(resultSet.getString("options"));
      spleggStatistics.a(resultSet.getInt("wins"));
      spleggStatistics.c(resultSet.getInt("win_streak"));
      spleggStatistics.d(resultSet.getInt("current_win_streak"));
      spleggStatistics.b(resultSet.getInt("loses"));
      spleggStatistics.e(resultSet.getInt("blocks_hit"));
      spleggStatistics.f(resultSet.getInt("eggs_fired"));
   }

   public void b(SpleggStatistics spleggStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(spleggStatistics);
            } else {
               this.c(spleggStatistics);
            }
         }
      });
   }

   private void c(SpleggStatistics spleggStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());
         preparedStatement.setString(2, spleggStatistics.c());
         preparedStatement.setInt(3, spleggStatistics.getWins());
         preparedStatement.setInt(4, spleggStatistics.getWinStreak());
         preparedStatement.setInt(5, spleggStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, spleggStatistics.getLoses());
         preparedStatement.setInt(7, spleggStatistics.d());
         preparedStatement.setInt(8, spleggStatistics.e());
         preparedStatement.executeUpdate();
      });
   }

   private void d(SpleggStatistics spleggStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, blocks_hit = ?, eggs_fired = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, spleggStatistics.c());
               preparedStatement.setInt(2, spleggStatistics.getWins());
               preparedStatement.setInt(3, spleggStatistics.getWinStreak());
               preparedStatement.setInt(4, spleggStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, spleggStatistics.getLoses());
               preparedStatement.setInt(6, spleggStatistics.d());
               preparedStatement.setInt(7, spleggStatistics.e());
               preparedStatement.setString(8, spleggStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(SpleggGamer spleggGamer) {
      this.a(this.b + "_weekly", spleggGamer);
      this.a(this.b + "_monthly", spleggGamer);
   }

   private void a(String text, SpleggGamer spleggGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, spleggGamer);
            } else {
               this.c(text, spleggGamer);
            }
         }
      });
   }

   private void b(String text, SpleggGamer spleggGamer) {
      String text2 = "current_win_streak";
      if (spleggGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (spleggGamer.getLoses() > 0) {
         text2 = "0";
      }

      String text3 = this.a() instanceof MysqlDatabase ? "GREATEST" : "MAX";
      this.a()
         .a(
            "UPDATE "
               + text
               + " SET wins = wins + ?, win_streak = "
               + text3
               + "(win_streak, "
               + text2
               + "), current_win_streak = "
               + text2
               + ", loses = loses + ?, blocks_hit = blocks_hit + ?, eggs_fired = eggs_fired + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, spleggGamer.getWins());
               preparedStatement.setInt(2, spleggGamer.getLoses());
               preparedStatement.setInt(3, spleggGamer.m());
               preparedStatement.setInt(4, spleggGamer.n());
               preparedStatement.setString(5, spleggGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, SpleggGamer spleggGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, spleggGamer.getUUID().toString());
         preparedStatement.setInt(2, spleggGamer.getWins());
         preparedStatement.setInt(3, spleggGamer.getWins());
         preparedStatement.setInt(4, spleggGamer.getWins());
         preparedStatement.setInt(5, spleggGamer.getLoses());
         preparedStatement.setInt(6, spleggGamer.m());
         preparedStatement.setInt(7, spleggGamer.n());
         preparedStatement.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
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
         this.engine.getLogger().sendWarn("Upgrading " + this.b + " to the newer format. Please don't stop the server!");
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

   private void a(String text, boolean flag) {
      this.a()
         .b(
            "SELECT * from " + text + ";",
            preparedStatement -> {
               try (ResultSet var4 = preparedStatement.executeQuery()) {
                  while (var4.next()) {
                     String text2 = var4.getString("uuid");
                     String text3 = var4.getString("name");
                     int index = var4.getInt("wins");
                     int index2 = var4.getInt("loses");
                     int index3 = var4.getInt("blocks_hit");
                     int index4 = var4.getInt("eggs_fired");
                     String text4 = this.a() instanceof MysqlDatabase ? "IGNORE" : "OR IGNORE";
                     this.a().b("INSERT " + text4 + " INTO " + this.a().b() + "_id(uuid, name) VALUES (?, ?);", var2xx -> {
                        var2xx.setString(1, text2);
                        var2xx.setString(2, text3);
                        var2xx.executeUpdate();
                     });
                     if (flag) {
                        String text5 = var4.getString("options");
                        this.a()
                           .b(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);",
                              preparedStatement2 -> {
                                 preparedStatement2.setString(1, text2);
                                 preparedStatement2.setString(2, text5);
                                 preparedStatement2.setInt(3, index);
                                 preparedStatement2.setInt(4, 0);
                                 preparedStatement2.setInt(5, 0);
                                 preparedStatement2.setInt(6, index2);
                                 preparedStatement2.setInt(7, index3);
                                 preparedStatement2.setInt(8, index4);
                                 preparedStatement2.executeUpdate();
                              }
                           );
                     } else {
                        this.a()
                           .b(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.a().b()
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);",
                              preparedStatement3 -> {
                                 preparedStatement3.setString(1, text2);
                                 preparedStatement3.setInt(2, index);
                                 preparedStatement3.setInt(3, 0);
                                 preparedStatement3.setInt(4, 0);
                                 preparedStatement3.setInt(5, index2);
                                 preparedStatement3.setInt(6, index3);
                                 preparedStatement3.setInt(7, index4);
                                 preparedStatement3.executeUpdate();
                              }
                           );
                     }
                  }
               }
            }
         );
   }
}
