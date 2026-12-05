package ro.fr33styler.arcade.game.tntrun.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;
import ro.fr33styler.arcade.game.tntrun.statistics.TNTRunStatistics;

import java.sql.ResultSet;

public class TNTRunStatisticsRepository extends GameStatisticsRepository {
   public TNTRunStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "tnt_run");
   }

   @Override
   public void b() {
      this.g();
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
   }

   public void a(TNTRunStatistics tNTRunStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTRunStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(tNTRunStatistics, var3);
            }

            tNTRunStatistics.a(true);
         }
      });
   }

   private void a(TNTRunStatistics tNTRunStatistics, ResultSet resultSet) throws java.sql.SQLException {
      tNTRunStatistics.b(resultSet.getString("options"));
      tNTRunStatistics.a(resultSet.getInt("wins"));
      tNTRunStatistics.c(resultSet.getInt("win_streak"));
      tNTRunStatistics.d(resultSet.getInt("current_win_streak"));
      tNTRunStatistics.b(resultSet.getInt("loses"));
   }

   public void b(TNTRunStatistics tNTRunStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTRunStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(tNTRunStatistics);
            } else {
               this.c(tNTRunStatistics);
            }
         }
      });
   }

   private void c(TNTRunStatistics tNTRunStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, tNTRunStatistics.getUUID().toString());
         preparedStatement.setString(2, tNTRunStatistics.c());
         preparedStatement.setInt(3, tNTRunStatistics.getWins());
         preparedStatement.setInt(4, tNTRunStatistics.getWinStreak());
         preparedStatement.setInt(5, tNTRunStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, tNTRunStatistics.getLoses());
         preparedStatement.executeUpdate();
      });
   }

   private void d(TNTRunStatistics tNTRunStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, tNTRunStatistics.c());
               preparedStatement.setInt(2, tNTRunStatistics.getWins());
               preparedStatement.setInt(3, tNTRunStatistics.getWinStreak());
               preparedStatement.setInt(4, tNTRunStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, tNTRunStatistics.getLoses());
               preparedStatement.setString(6, tNTRunStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(TNTRunGamer tNTRunGamer) {
      this.a(this.b + "_weekly", tNTRunGamer);
      this.a(this.b + "_monthly", tNTRunGamer);
   }

   private void a(String text, TNTRunGamer tNTRunGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTRunGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, tNTRunGamer);
            } else {
               this.c(text, tNTRunGamer);
            }
         }
      });
   }

   private void b(String text, TNTRunGamer tNTRunGamer) {
      String text2 = "current_win_streak";
      if (tNTRunGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (tNTRunGamer.getLoses() > 0) {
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
               + ", loses = loses + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, tNTRunGamer.getWins());
               preparedStatement.setInt(2, tNTRunGamer.getLoses());
               preparedStatement.setString(3, tNTRunGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, TNTRunGamer tNTRunGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, tNTRunGamer.getUUID().toString());
         preparedStatement.setInt(2, tNTRunGamer.getWins());
         preparedStatement.setInt(3, tNTRunGamer.getWins());
         preparedStatement.setInt(4, tNTRunGamer.getWins());
         preparedStatement.setInt(5, tNTRunGamer.getLoses());
         preparedStatement.executeUpdate();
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);",
                              preparedStatement2 -> {
                                 preparedStatement2.setString(1, text2);
                                 preparedStatement2.setString(2, text5);
                                 preparedStatement2.setInt(3, index);
                                 preparedStatement2.setInt(4, 0);
                                 preparedStatement2.setInt(5, 0);
                                 preparedStatement2.setInt(6, index2);
                                 preparedStatement2.executeUpdate();
                              }
                           );
                     } else {
                        this.a()
                           .b(
                              "INSERT " + text4 + " INTO " + text + "_new VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);",
                              preparedStatement3 -> {
                                 preparedStatement3.setString(1, text2);
                                 preparedStatement3.setInt(2, index);
                                 preparedStatement3.setInt(3, 0);
                                 preparedStatement3.setInt(4, 0);
                                 preparedStatement3.setInt(5, index2);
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
