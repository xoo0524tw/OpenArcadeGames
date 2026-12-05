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
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
   }

   public void loadStatistics(SpleggStatistics spleggStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(spleggStatistics, var3);
            }

            spleggStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(SpleggStatistics spleggStatistics, ResultSet resultSet) throws java.sql.SQLException {
      spleggStatistics.deserializeProperties(resultSet.getString("options"));
      spleggStatistics.setWins(resultSet.getInt("wins"));
      spleggStatistics.setWinStreak(resultSet.getInt("win_streak"));
      spleggStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      spleggStatistics.setLoses(resultSet.getInt("loses"));
      spleggStatistics.setBlocksHit(resultSet.getInt("blocks_hit"));
      spleggStatistics.setEggsFired(resultSet.getInt("eggs_fired"));
   }

   public void saveStatistics(SpleggStatistics spleggStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.updateStatistics(spleggStatistics);
            } else {
               this.insertStatistics(spleggStatistics);
            }
         }
      });
   }

   private void insertStatistics(SpleggStatistics spleggStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, spleggStatistics.getUUID().toString());
         preparedStatement.setString(2, spleggStatistics.serializeProperties());
         preparedStatement.setInt(3, spleggStatistics.getWins());
         preparedStatement.setInt(4, spleggStatistics.getWinStreak());
         preparedStatement.setInt(5, spleggStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, spleggStatistics.getLoses());
         preparedStatement.setInt(7, spleggStatistics.getBlocksHit());
         preparedStatement.setInt(8, spleggStatistics.getEggsFired());
         preparedStatement.executeUpdate();
      });
   }

   private void updateStatistics(SpleggStatistics spleggStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, blocks_hit = ?, eggs_fired = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, spleggStatistics.serializeProperties());
               preparedStatement.setInt(2, spleggStatistics.getWins());
               preparedStatement.setInt(3, spleggStatistics.getWinStreak());
               preparedStatement.setInt(4, spleggStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, spleggStatistics.getLoses());
               preparedStatement.setInt(6, spleggStatistics.getBlocksHit());
               preparedStatement.setInt(7, spleggStatistics.getEggsFired());
               preparedStatement.setString(8, spleggStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(SpleggGamer spleggGamer) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", spleggGamer);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", spleggGamer);
   }

   private void upsertPeriodicStatistics(String text, SpleggGamer spleggGamer) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, spleggGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePeriodicStatistics(text, spleggGamer);
            } else {
               this.insertPeriodicStatistics(text, spleggGamer);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, SpleggGamer spleggGamer) {
      String text2 = "current_win_streak";
      if (spleggGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (spleggGamer.getLoses() > 0) {
         text2 = "0";
      }

      String text3 = this.getDatabase() instanceof MysqlDatabase ? "GREATEST" : "MAX";
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + text
               + " SET wins = wins + ?, win_streak = "
               + text3
               + "(win_streak, "
               + text2
               + "), current_win_streak = "
               + text2
               + ", loses = loses + ?, blocks_hit = blocks_hit + ?, eggs_fired = eggs_fired + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, spleggGamer.getWins());
               preparedStatement.setInt(2, spleggGamer.getLoses());
               preparedStatement.setInt(3, spleggGamer.getBrokenBlocks());
               preparedStatement.setInt(4, spleggGamer.getEggsFired());
               preparedStatement.setString(5, spleggGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, SpleggGamer spleggGamer) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, spleggGamer.getUUID().toString());
         preparedStatement.setInt(2, spleggGamer.getWins());
         preparedStatement.setInt(3, spleggGamer.getWins());
         preparedStatement.setInt(4, spleggGamer.getWins());
         preparedStatement.setInt(5, spleggGamer.getLoses());
         preparedStatement.setInt(6, spleggGamer.getBrokenBlocks());
         preparedStatement.setInt(7, spleggGamer.getEggsFired());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, blocks_hit INT, eggs_fired INT);"
         );
   }

   private void swapMigrationTables() {
      this.getDatabase().executeSync("DROP TABLE IF EXISTS " + this.tableName + ";");
      this.getDatabase().executeSync("DROP TABLE IF EXISTS " + this.tableName + "_weekly;");
      this.getDatabase().executeSync("DROP TABLE IF EXISTS " + this.tableName + "_monthly;");
      if (this.getDatabase() instanceof MysqlDatabase) {
         this.getDatabase().executeSync("RENAME TABLE " + this.tableName + "_new TO " + this.tableName + ";");
         this.getDatabase().executeSync("RENAME TABLE " + this.tableName + "_weekly_new TO " + this.tableName + "_weekly;");
         this.getDatabase().executeSync("RENAME TABLE " + this.tableName + "_monthly_new TO " + this.tableName + "_monthly;");
      } else {
         this.getDatabase().executeSync("ALTER TABLE " + this.tableName + "_new RENAME TO " + this.tableName + ";");
         this.getDatabase().executeSync("ALTER TABLE " + this.tableName + "_weekly_new RENAME TO " + this.tableName + "_weekly;");
         this.getDatabase().executeSync("ALTER TABLE " + this.tableName + "_monthly_new RENAME TO " + this.tableName + "_monthly;");
      }
   }

   private void migrateLegacyTables() {
      if (this.getDatabase().hasColumn(this.tableName, "wins") && !this.getDatabase().hasColumn(this.tableName, "current_win_streak")) {
         this.engine.getLogger().sendWarn("Upgrading " + this.tableName + " to the newer format. Please don't stop the server!");
         this.createMigrationTables();
         this.migrateTableData(this.tableName, true);
         this.migrateTableData(this.tableName + "_weekly", false);
         this.migrateTableData(this.tableName + "_monthly", false);
         if (!this.tableName.equals(this.getDatabase().getTablePrefix())) {
            this.getDatabase().executeSync("DROP TABLE IF EXISTS " + this.tableName + "_time;");
         }

         this.swapMigrationTables();
      }
   }

   private void migrateTableData(String text, boolean flag) {
      this.getDatabase()
         .executeSync(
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
                     String text4 = this.getDatabase() instanceof MysqlDatabase ? "IGNORE" : "OR IGNORE";
                     this.getDatabase().executeSync("INSERT " + text4 + " INTO " + this.getDatabase().getTablePrefix() + "_id(uuid, name) VALUES (?, ?);", var2xx -> {
                        var2xx.setString(1, text2);
                        var2xx.setString(2, text3);
                        var2xx.executeUpdate();
                     });
                     if (flag) {
                        String text5 = var4.getString("options");
                        this.getDatabase()
                           .executeSync(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.getDatabase().getTablePrefix()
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
                        this.getDatabase()
                           .executeSync(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.getDatabase().getTablePrefix()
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
