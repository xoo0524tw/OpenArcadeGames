package ro.fr33styler.arcade.game.templerun.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.game.templerun.statistics.TempleRunStatistics;

import java.sql.ResultSet;

public class TempleRunStatisticsRepository extends GameStatisticsRepository {
   public TempleRunStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "temple_run");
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

   public void a(TempleRunStatistics templeRunStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, templeRunStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(templeRunStatistics, var3);
            }

            templeRunStatistics.a(true);
         }
      });
   }

   private void a(TempleRunStatistics templeRunStatistics, ResultSet resultSet) throws java.sql.SQLException {
      templeRunStatistics.b(resultSet.getString("options"));
      templeRunStatistics.a(resultSet.getInt("wins"));
      templeRunStatistics.c(resultSet.getInt("win_streak"));
      templeRunStatistics.d(resultSet.getInt("current_win_streak"));
      templeRunStatistics.b(resultSet.getInt("loses"));
      templeRunStatistics.e(resultSet.getInt("attempts"));
      templeRunStatistics.f(resultSet.getInt("coins_collected"));
   }

   public void b(TempleRunStatistics templeRunStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, templeRunStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.c(templeRunStatistics);
            } else {
               this.d(templeRunStatistics);
            }
         }
      });
   }

   private void d(TempleRunStatistics templeRunStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, templeRunStatistics.getUUID().toString());
         preparedStatement.setString(2, templeRunStatistics.c());
         preparedStatement.setInt(3, templeRunStatistics.getWins());
         preparedStatement.setInt(4, templeRunStatistics.getWinStreak());
         preparedStatement.setInt(5, templeRunStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, templeRunStatistics.getLoses());
         preparedStatement.setInt(7, templeRunStatistics.d());
         preparedStatement.setInt(8, templeRunStatistics.e());
         preparedStatement.executeUpdate();
      });
   }

   public void c(TempleRunStatistics templeRunStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, attempts = ?, coins_collected = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, templeRunStatistics.c());
               preparedStatement.setInt(2, templeRunStatistics.getWins());
               preparedStatement.setInt(3, templeRunStatistics.getWinStreak());
               preparedStatement.setInt(4, templeRunStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, templeRunStatistics.getLoses());
               preparedStatement.setInt(6, templeRunStatistics.d());
               preparedStatement.setInt(7, templeRunStatistics.e());
               preparedStatement.setString(8, templeRunStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(TempleRunGamer templeRunGamer) {
      this.a(this.b + "_weekly", templeRunGamer);
      this.a(this.b + "_monthly", templeRunGamer);
   }

   private void a(String text, TempleRunGamer templeRunGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, templeRunGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, templeRunGamer);
            } else {
               this.c(text, templeRunGamer);
            }
         }
      });
   }

   private void b(String text, TempleRunGamer templeRunGamer) {
      String text2 = "current_win_streak";
      if (templeRunGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (templeRunGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, attempts = attempts + ?, coins_collected = coins_collected + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, templeRunGamer.getWins());
               preparedStatement.setInt(2, templeRunGamer.getLoses());
               preparedStatement.setInt(3, templeRunGamer.q());
               preparedStatement.setInt(4, templeRunGamer.n());
               preparedStatement.setString(5, templeRunGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, TempleRunGamer templeRunGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, templeRunGamer.getUUID().toString());
         preparedStatement.setInt(2, templeRunGamer.getWins());
         preparedStatement.setInt(3, templeRunGamer.getWins());
         preparedStatement.setInt(4, templeRunGamer.getWins());
         preparedStatement.setInt(5, templeRunGamer.getLoses());
         preparedStatement.setInt(6, templeRunGamer.q());
         preparedStatement.setInt(7, templeRunGamer.n());
         preparedStatement.executeUpdate();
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
                     int index3 = var4.getInt("attempts");
                     int index4 = var4.getInt("coins");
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
