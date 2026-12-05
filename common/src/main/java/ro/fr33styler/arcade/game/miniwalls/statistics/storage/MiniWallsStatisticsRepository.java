package ro.fr33styler.arcade.game.miniwalls.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.sql.ResultSet;
import java.util.UUID;

public class MiniWallsStatisticsRepository extends GameStatisticsRepository {
   public MiniWallsStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "mini_walls");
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

   public void a(MiniWallsStatistics miniWallsStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(miniWallsStatistics, var3);
            }

            miniWallsStatistics.a(true);
         }
      });
   }

   private void a(MiniWallsStatistics miniWallsStatistics, ResultSet resultSet) throws java.sql.SQLException {
      miniWallsStatistics.b(resultSet.getString("options"));
      miniWallsStatistics.a(resultSet.getInt("wins"));
      miniWallsStatistics.c(resultSet.getInt("win_streak"));
      miniWallsStatistics.d(resultSet.getInt("current_win_streak"));
      miniWallsStatistics.b(resultSet.getInt("loses"));
      miniWallsStatistics.e(resultSet.getInt("deaths"));
      miniWallsStatistics.f(resultSet.getInt("kills"));
      miniWallsStatistics.g(resultSet.getInt("final_kills"));
      miniWallsStatistics.h(resultSet.getInt("arrows_shot"));
      miniWallsStatistics.i(resultSet.getInt("withers_killed"));
      miniWallsStatistics.j(resultSet.getInt("withers_damage"));
   }

   public void b(MiniWallsStatistics miniWallsStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.c(miniWallsStatistics);
            } else {
               this.d(miniWallsStatistics);
            }
         }
      });
   }

   private void d(MiniWallsStatistics miniWallsStatistics) {
      this.a()
         .a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
            preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());
            preparedStatement.setString(2, miniWallsStatistics.c());
            preparedStatement.setInt(3, miniWallsStatistics.getWins());
            preparedStatement.setInt(4, miniWallsStatistics.getWinStreak());
            preparedStatement.setInt(5, miniWallsStatistics.getCurrentWinStreak());
            preparedStatement.setInt(6, miniWallsStatistics.getLoses());
            preparedStatement.setInt(7, miniWallsStatistics.d());
            preparedStatement.setInt(8, miniWallsStatistics.e());
            preparedStatement.setInt(9, miniWallsStatistics.f());
            preparedStatement.setInt(10, miniWallsStatistics.g());
            preparedStatement.setInt(11, miniWallsStatistics.h());
            preparedStatement.setInt(12, miniWallsStatistics.i());
            preparedStatement.executeUpdate();
         });
   }

   public void c(MiniWallsStatistics miniWallsStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, deaths = ?, kills = ?, final_kills = ?, arrows_shot = ?, withers_killed = ?, withers_damage = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, miniWallsStatistics.c());
               preparedStatement.setInt(2, miniWallsStatistics.getWins());
               preparedStatement.setInt(3, miniWallsStatistics.getWinStreak());
               preparedStatement.setInt(4, miniWallsStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, miniWallsStatistics.getLoses());
               preparedStatement.setInt(6, miniWallsStatistics.d());
               preparedStatement.setInt(7, miniWallsStatistics.e());
               preparedStatement.setInt(8, miniWallsStatistics.f());
               preparedStatement.setInt(9, miniWallsStatistics.g());
               preparedStatement.setInt(10, miniWallsStatistics.h());
               preparedStatement.setInt(11, miniWallsStatistics.i());
               preparedStatement.setString(12, miniWallsStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.b(this.b, uuid, miniWallsTeamMember);
   }

   public void b(UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.a(this.b + "_weekly", uuid, miniWallsTeamMember);
      this.a(this.b + "_monthly", uuid, miniWallsTeamMember);
   }

   private void a(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var5 = preparedStatement.executeQuery()) {
            if (var5.next()) {
               this.b(text, uuid, miniWallsTeamMember);
            } else {
               this.c(text, uuid, miniWallsTeamMember);
            }
         }
      });
   }

   private void b(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      String text2 = "current_win_streak";
      if (miniWallsTeamMember.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (miniWallsTeamMember.getLoses() > 0) {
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
               + ", loses = loses + ?, deaths = deaths + ?, kills = kills + ?, final_kills = final_kills + ?, arrows_shot = arrows_shot + ?, withers_killed = withers_killed + ?, withers_damage = withers_damage + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, miniWallsTeamMember.getWins());
               preparedStatement.setInt(2, miniWallsTeamMember.getLoses());
               preparedStatement.setInt(3, miniWallsTeamMember.r());
               preparedStatement.setInt(4, miniWallsTeamMember.s());
               preparedStatement.setInt(5, miniWallsTeamMember.t());
               preparedStatement.setInt(6, miniWallsTeamMember.u());
               preparedStatement.setInt(7, miniWallsTeamMember.w());
               preparedStatement.setInt(8, miniWallsTeamMember.v());
               preparedStatement.setString(9, uuid.toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setInt(2, miniWallsTeamMember.getWins());
         preparedStatement.setInt(3, miniWallsTeamMember.getWins());
         preparedStatement.setInt(4, miniWallsTeamMember.getWins());
         preparedStatement.setInt(5, miniWallsTeamMember.getLoses());
         preparedStatement.setInt(6, miniWallsTeamMember.r());
         preparedStatement.setInt(7, miniWallsTeamMember.s());
         preparedStatement.setInt(8, miniWallsTeamMember.t());
         preparedStatement.setInt(9, miniWallsTeamMember.u());
         preparedStatement.setInt(10, miniWallsTeamMember.w());
         preparedStatement.setInt(11, miniWallsTeamMember.v());
         preparedStatement.executeUpdate();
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
                     int index3 = var4.getInt("deaths");
                     int index4 = var4.getInt("kills");
                     int index5 = var4.getInt("final_kills");
                     int index6 = var4.getInt("arrows_shot");
                     int index7 = var4.getInt("withers_killed");
                     int index8 = var4.getInt("withers_damage");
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);",
                              preparedStatement2 -> {
                                 preparedStatement2.setString(1, text2);
                                 preparedStatement2.setString(2, text5);
                                 preparedStatement2.setInt(3, index);
                                 preparedStatement2.setInt(4, 0);
                                 preparedStatement2.setInt(5, 0);
                                 preparedStatement2.setInt(6, index2);
                                 preparedStatement2.setInt(7, index3);
                                 preparedStatement2.setInt(8, index4);
                                 preparedStatement2.setInt(9, index5);
                                 preparedStatement2.setInt(10, index6);
                                 preparedStatement2.setInt(11, index7);
                                 preparedStatement2.setInt(12, index8);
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);",
                              preparedStatement3 -> {
                                 preparedStatement3.setString(1, text2);
                                 preparedStatement3.setInt(2, index);
                                 preparedStatement3.setInt(3, 0);
                                 preparedStatement3.setInt(4, 0);
                                 preparedStatement3.setInt(5, index2);
                                 preparedStatement3.setInt(6, index3);
                                 preparedStatement3.setInt(7, index4);
                                 preparedStatement3.setInt(8, index5);
                                 preparedStatement3.setInt(9, index6);
                                 preparedStatement3.setInt(10, index7);
                                 preparedStatement3.setInt(11, index8);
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
