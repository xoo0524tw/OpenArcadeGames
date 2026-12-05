package ro.fr33styler.arcade.game.prophunt.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.statistics.PropHuntStatistics;

import java.sql.ResultSet;

public class PropHuntStatisticsRepository extends GameStatisticsRepository {
   public PropHuntStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "prop_hunt");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.a()
         .a(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
   }

   public void a(PropHuntStatistics propHuntStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(propHuntStatistics, var3);
            }

            propHuntStatistics.a(true);
         }
      });
   }

   private void a(PropHuntStatistics propHuntStatistics, ResultSet resultSet) throws java.sql.SQLException {
      propHuntStatistics.b(resultSet.getString("options"));
      propHuntStatistics.a(resultSet.getInt("wins"));
      propHuntStatistics.c(resultSet.getInt("win_streak"));
      propHuntStatistics.d(resultSet.getInt("current_win_streak"));
      propHuntStatistics.b(resultSet.getInt("loses"));
      propHuntStatistics.e(resultSet.getInt("hider_wins"));
      propHuntStatistics.f(resultSet.getInt("seeker_wins"));
   }

   public void b(PropHuntStatistics propHuntStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(propHuntStatistics);
            } else {
               this.c(propHuntStatistics);
            }
         }
      });
   }

   private void c(PropHuntStatistics propHuntStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());
         preparedStatement.setString(2, propHuntStatistics.c());
         preparedStatement.setInt(3, propHuntStatistics.getWins());
         preparedStatement.setInt(4, propHuntStatistics.getWinStreak());
         preparedStatement.setInt(5, propHuntStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, propHuntStatistics.getLoses());
         preparedStatement.setInt(7, propHuntStatistics.d());
         preparedStatement.setInt(8, propHuntStatistics.e());
         preparedStatement.executeUpdate();
      });
   }

   private void d(PropHuntStatistics propHuntStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, hider_wins = ?, seeker_wins = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, propHuntStatistics.c());
               preparedStatement.setInt(2, propHuntStatistics.getWins());
               preparedStatement.setInt(3, propHuntStatistics.getWinStreak());
               preparedStatement.setInt(4, propHuntStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, propHuntStatistics.getLoses());
               preparedStatement.setInt(6, propHuntStatistics.d());
               preparedStatement.setInt(7, propHuntStatistics.e());
               preparedStatement.setString(8, propHuntStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(PropHuntGamer propHuntGamer) {
      this.a(this.b + "_weekly", propHuntGamer);
      this.a(this.b + "_monthly", propHuntGamer);
   }

   private void a(String text, PropHuntGamer propHuntGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, propHuntGamer);
            } else {
               this.c(text, propHuntGamer);
            }
         }
      });
   }

   private void b(String text, PropHuntGamer propHuntGamer) {
      String text2 = "current_win_streak";
      if (propHuntGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (propHuntGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, hider_wins = hider_wins + ?, seeker_wins = seeker_wins + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, propHuntGamer.getWins());
               preparedStatement.setInt(2, propHuntGamer.getLoses());
               preparedStatement.setInt(3, propHuntGamer.o());
               preparedStatement.setInt(4, propHuntGamer.q());
               preparedStatement.setString(5, propHuntGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, PropHuntGamer propHuntGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, propHuntGamer.getUUID().toString());
         preparedStatement.setInt(2, propHuntGamer.getWins());
         preparedStatement.setInt(3, propHuntGamer.getWins());
         preparedStatement.setInt(4, propHuntGamer.getWins());
         preparedStatement.setInt(5, propHuntGamer.getLoses());
         preparedStatement.setInt(6, propHuntGamer.o());
         preparedStatement.setInt(7, propHuntGamer.q());
         preparedStatement.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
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
                     int index3 = var4.getInt("hider_wins");
                     int index4 = var4.getInt("seeker_wins");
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
