package ro.fr33styler.arcade.game.bomblobbers.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.statistics.BombLobbersStatistics;

import java.sql.ResultSet;

public class BombLobbersStatisticsRepository extends GameStatisticsRepository {
   public BombLobbersStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "bomb_lobbers");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a("CREATE TABLE IF NOT EXISTS " + this.b + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
   }

   public void a(BombLobbersStatistics bombLobbersStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(bombLobbersStatistics, var3);
            }

            bombLobbersStatistics.a(true);
         }
      });
   }

   private void a(BombLobbersStatistics bombLobbersStatistics, ResultSet resultSet) throws java.sql.SQLException {
      bombLobbersStatistics.b(resultSet.getString("options"));
      bombLobbersStatistics.a(resultSet.getInt("wins"));
      bombLobbersStatistics.c(resultSet.getInt("win_streak"));
      bombLobbersStatistics.d(resultSet.getInt("current_win_streak"));
      bombLobbersStatistics.b(resultSet.getInt("loses"));
      bombLobbersStatistics.e(resultSet.getInt("kills"));
   }

   public void b(BombLobbersStatistics bombLobbersStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(bombLobbersStatistics);
            } else {
               this.c(bombLobbersStatistics);
            }
         }
      });
   }

   private void c(BombLobbersStatistics bombLobbersStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());
         preparedStatement.setString(2, bombLobbersStatistics.c());
         preparedStatement.setInt(3, bombLobbersStatistics.getWins());
         preparedStatement.setInt(4, bombLobbersStatistics.getWinStreak());
         preparedStatement.setInt(5, bombLobbersStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, bombLobbersStatistics.getLoses());
         preparedStatement.setInt(7, bombLobbersStatistics.d());
         preparedStatement.executeUpdate();
      });
   }

   private void d(BombLobbersStatistics bombLobbersStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, kills = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, bombLobbersStatistics.c());
               preparedStatement.setInt(2, bombLobbersStatistics.getWins());
               preparedStatement.setInt(3, bombLobbersStatistics.getWinStreak());
               preparedStatement.setInt(4, bombLobbersStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, bombLobbersStatistics.getLoses());
               preparedStatement.setInt(6, bombLobbersStatistics.d());
               preparedStatement.setString(7, bombLobbersStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(BombLobbersGamer bombLobbersGamer) {
      this.a(this.b + "_weekly", bombLobbersGamer);
      this.a(this.b + "_monthly", bombLobbersGamer);
   }

   private void a(String text, BombLobbersGamer bombLobbersGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, bombLobbersGamer);
            } else {
               this.c(text, bombLobbersGamer);
            }
         }
      });
   }

   private void b(String text, BombLobbersGamer bombLobbersGamer) {
      String text2 = "current_win_streak";
      if (bombLobbersGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (bombLobbersGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, kills = kills + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, bombLobbersGamer.getWins());
               preparedStatement.setInt(2, bombLobbersGamer.getLoses());
               preparedStatement.setInt(3, bombLobbersGamer.m());
               preparedStatement.setString(4, bombLobbersGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, BombLobbersGamer bombLobbersGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersGamer.getUUID().toString());
         preparedStatement.setInt(2, bombLobbersGamer.getWins());
         preparedStatement.setInt(3, bombLobbersGamer.getWins());
         preparedStatement.setInt(4, bombLobbersGamer.getWins());
         preparedStatement.setInt(5, bombLobbersGamer.getLoses());
         preparedStatement.setInt(6, bombLobbersGamer.m());
         preparedStatement.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);"
         );
      this.a()
         .b("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.a()
         .b("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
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
                     int index3 = var4.getInt("kills");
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);",
                              preparedStatement2 -> {
                                 preparedStatement2.setString(1, text2);
                                 preparedStatement2.setString(2, text5);
                                 preparedStatement2.setInt(3, index);
                                 preparedStatement2.setInt(4, 0);
                                 preparedStatement2.setInt(5, 0);
                                 preparedStatement2.setInt(6, index2);
                                 preparedStatement2.setInt(7, index3);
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);",
                              preparedStatement3 -> {
                                 preparedStatement3.setString(1, text2);
                                 preparedStatement3.setInt(2, index);
                                 preparedStatement3.setInt(3, 0);
                                 preparedStatement3.setInt(4, 0);
                                 preparedStatement3.setInt(5, index2);
                                 preparedStatement3.setInt(6, index3);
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
