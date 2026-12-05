package ro.fr33styler.arcade.game.blockparty.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.game.blockparty.statistics.BlockPartyStatistics;

import java.sql.ResultSet;

public class BlockPartyStatisticsRepository extends GameStatisticsRepository {
   public BlockPartyStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "block_party");
   }

   @Override
   public void b() {
      this.g();
      this.a()
         .a("CREATE TABLE IF NOT EXISTS " + this.b + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);");
   }

   public void a(BlockPartyStatistics blockPartyStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, blockPartyStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(blockPartyStatistics, var3);
            }

            blockPartyStatistics.a(true);
         }
      });
   }

   private void a(BlockPartyStatistics blockPartyStatistics, ResultSet resultSet) throws java.sql.SQLException {
      blockPartyStatistics.b(resultSet.getString("options"));
      blockPartyStatistics.a(resultSet.getInt("wins"));
      blockPartyStatistics.c(resultSet.getInt("win_streak"));
      blockPartyStatistics.d(resultSet.getInt("current_win_streak"));
      blockPartyStatistics.b(resultSet.getInt("loses"));
      blockPartyStatistics.e(resultSet.getInt("points"));
   }

   public void b(BlockPartyStatistics blockPartyStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, blockPartyStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(blockPartyStatistics);
            } else {
               this.c(blockPartyStatistics);
            }
         }
      });
   }

   private void c(BlockPartyStatistics blockPartyStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, blockPartyStatistics.getUUID().toString());
         preparedStatement.setString(2, blockPartyStatistics.c());
         preparedStatement.setInt(3, blockPartyStatistics.getWins());
         preparedStatement.setInt(4, blockPartyStatistics.getWinStreak());
         preparedStatement.setInt(5, blockPartyStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, blockPartyStatistics.getLoses());
         preparedStatement.setInt(7, blockPartyStatistics.d());
         preparedStatement.executeUpdate();
      });
   }

   private void d(BlockPartyStatistics blockPartyStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, points = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, blockPartyStatistics.c());
               preparedStatement.setInt(2, blockPartyStatistics.getWins());
               preparedStatement.setInt(3, blockPartyStatistics.getWinStreak());
               preparedStatement.setInt(4, blockPartyStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, blockPartyStatistics.getLoses());
               preparedStatement.setInt(6, blockPartyStatistics.d());
               preparedStatement.setString(7, blockPartyStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(BlockPartyGamer blockPartyGamer) {
      this.a(this.b + "_weekly", blockPartyGamer);
      this.a(this.b + "_monthly", blockPartyGamer);
   }

   private void a(String text, BlockPartyGamer blockPartyGamer) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, blockPartyGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(text, blockPartyGamer);
            } else {
               this.c(text, blockPartyGamer);
            }
         }
      });
   }

   private void b(String text, BlockPartyGamer blockPartyGamer) {
      String text2 = "current_win_streak";
      if (blockPartyGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (blockPartyGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, points = points + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, blockPartyGamer.getWins());
               preparedStatement.setInt(2, blockPartyGamer.getLoses());
               preparedStatement.setInt(3, blockPartyGamer.m());
               preparedStatement.setString(4, blockPartyGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, BlockPartyGamer blockPartyGamer) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, blockPartyGamer.getUUID().toString());
         preparedStatement.setInt(2, blockPartyGamer.getWins());
         preparedStatement.setInt(3, blockPartyGamer.getWins());
         preparedStatement.setInt(4, blockPartyGamer.getWins());
         preparedStatement.setInt(5, blockPartyGamer.getLoses());
         preparedStatement.setInt(6, blockPartyGamer.m());
         preparedStatement.executeUpdate();
      });
   }

   private void e() {
      this.a()
         .b(
            "CREATE TABLE IF NOT EXISTS "
               + this.b
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);"
         );
      this.a()
         .b("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);");
      this.a()
         .b("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, points INT);");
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
                     int index3 = var4.getInt("points");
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
