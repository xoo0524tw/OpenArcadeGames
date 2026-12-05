package ro.fr33styler.arcade.game.quake.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;
import ro.fr33styler.arcade.game.quake.statistics.QuakeStatistics;

import java.sql.ResultSet;

public class QuakeStatisticsRepository extends GameStatisticsRepository {
   public QuakeStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "quake");
   }

   @Override
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
         );
   }

   public void loadStatistics(QuakeStatistics quakeStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, quakeStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(quakeStatistics, var3);
            }

            quakeStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(QuakeStatistics quakeStatistics, ResultSet resultSet) throws java.sql.SQLException {
      quakeStatistics.deserializeProperties(resultSet.getString("options"));
      quakeStatistics.setWins(resultSet.getInt("wins"));
      quakeStatistics.setWinStreak(resultSet.getInt("win_streak"));
      quakeStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      quakeStatistics.setLoses(resultSet.getInt("loses"));
      quakeStatistics.setKills(resultSet.getInt("kills"));
      quakeStatistics.setDeaths(resultSet.getInt("deaths"));
   }

   public void saveStatistics(QuakeStatistics quakeStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, quakeStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.insertStatistics(quakeStatistics);
            } else {
               this.updateStatistics(quakeStatistics);
            }
         }
      });
   }

   private void updateStatistics(QuakeStatistics quakeStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, quakeStatistics.getUUID().toString());
         preparedStatement.setString(2, quakeStatistics.serializeProperties());
         preparedStatement.setInt(3, quakeStatistics.getWins());
         preparedStatement.setInt(4, quakeStatistics.getWinStreak());
         preparedStatement.setInt(5, quakeStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, quakeStatistics.getLoses());
         preparedStatement.setInt(7, quakeStatistics.getKills());
         preparedStatement.setInt(8, quakeStatistics.getDeaths());
         preparedStatement.executeUpdate();
      });
   }

   public void insertStatistics(QuakeStatistics quakeStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, kills = ?, deaths = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, quakeStatistics.serializeProperties());
               preparedStatement.setInt(2, quakeStatistics.getWins());
               preparedStatement.setInt(3, quakeStatistics.getWinStreak());
               preparedStatement.setInt(4, quakeStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, quakeStatistics.getLoses());
               preparedStatement.setInt(6, quakeStatistics.getKills());
               preparedStatement.setInt(7, quakeStatistics.getDeaths());
               preparedStatement.setString(8, quakeStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(QuakeGamer quakeGamer) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", quakeGamer);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", quakeGamer);
   }

   private void upsertPeriodicStatistics(String text, QuakeGamer quakeGamer) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, quakeGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePeriodicStatistics(text, quakeGamer);
            } else {
               this.insertPeriodicStatistics(text, quakeGamer);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, QuakeGamer quakeGamer) {
      String text2 = "current_win_streak";
      if (quakeGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (quakeGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, kills = kills + ?, deaths = deaths + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, quakeGamer.getWins());
               preparedStatement.setInt(2, quakeGamer.getLoses());
               preparedStatement.setInt(3, quakeGamer.getKills());
               preparedStatement.setInt(4, quakeGamer.getDeaths());
               preparedStatement.setString(5, quakeGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, QuakeGamer quakeGamer) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, quakeGamer.getUUID().toString());
         preparedStatement.setInt(2, quakeGamer.getWins());
         preparedStatement.setInt(3, quakeGamer.getWins());
         preparedStatement.setInt(4, quakeGamer.getWins());
         preparedStatement.setInt(5, quakeGamer.getLoses());
         preparedStatement.setInt(6, quakeGamer.getKills());
         preparedStatement.setInt(7, quakeGamer.getDeaths());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT, deaths INT);"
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
                     int index3 = var4.getInt("kills");
                     int index4 = var4.getInt("deaths");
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
