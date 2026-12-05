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
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
   }

   public void loadStatistics(BombLobbersStatistics bombLobbersStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(bombLobbersStatistics, var3);
            }

            bombLobbersStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(BombLobbersStatistics bombLobbersStatistics, ResultSet resultSet) throws java.sql.SQLException {
      bombLobbersStatistics.deserializeProperties(resultSet.getString("options"));
      bombLobbersStatistics.setWins(resultSet.getInt("wins"));
      bombLobbersStatistics.setWinStreak(resultSet.getInt("win_streak"));
      bombLobbersStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      bombLobbersStatistics.setLoses(resultSet.getInt("loses"));
      bombLobbersStatistics.setKills(resultSet.getInt("kills"));
   }

   public void saveStatistics(BombLobbersStatistics bombLobbersStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.updateStatistics(bombLobbersStatistics);
            } else {
               this.insertStatistics(bombLobbersStatistics);
            }
         }
      });
   }

   private void insertStatistics(BombLobbersStatistics bombLobbersStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersStatistics.getUUID().toString());
         preparedStatement.setString(2, bombLobbersStatistics.serializeProperties());
         preparedStatement.setInt(3, bombLobbersStatistics.getWins());
         preparedStatement.setInt(4, bombLobbersStatistics.getWinStreak());
         preparedStatement.setInt(5, bombLobbersStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, bombLobbersStatistics.getLoses());
         preparedStatement.setInt(7, bombLobbersStatistics.getKills());
         preparedStatement.executeUpdate();
      });
   }

   private void updateStatistics(BombLobbersStatistics bombLobbersStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, kills = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, bombLobbersStatistics.serializeProperties());
               preparedStatement.setInt(2, bombLobbersStatistics.getWins());
               preparedStatement.setInt(3, bombLobbersStatistics.getWinStreak());
               preparedStatement.setInt(4, bombLobbersStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, bombLobbersStatistics.getLoses());
               preparedStatement.setInt(6, bombLobbersStatistics.getKills());
               preparedStatement.setString(7, bombLobbersStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(BombLobbersGamer bombLobbersGamer) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", bombLobbersGamer);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", bombLobbersGamer);
   }

   private void upsertPeriodicStatistics(String text, BombLobbersGamer bombLobbersGamer) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePeriodicStatistics(text, bombLobbersGamer);
            } else {
               this.insertPeriodicStatistics(text, bombLobbersGamer);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, BombLobbersGamer bombLobbersGamer) {
      String text2 = "current_win_streak";
      if (bombLobbersGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (bombLobbersGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, kills = kills + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, bombLobbersGamer.getWins());
               preparedStatement.setInt(2, bombLobbersGamer.getLoses());
               preparedStatement.setInt(3, bombLobbersGamer.getKills());
               preparedStatement.setString(4, bombLobbersGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, BombLobbersGamer bombLobbersGamer) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, bombLobbersGamer.getUUID().toString());
         preparedStatement.setInt(2, bombLobbersGamer.getWins());
         preparedStatement.setInt(3, bombLobbersGamer.getWins());
         preparedStatement.setInt(4, bombLobbersGamer.getWins());
         preparedStatement.setInt(5, bombLobbersGamer.getLoses());
         preparedStatement.setInt(6, bombLobbersGamer.getKills());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);"
         );
      this.getDatabase()
         .executeSync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.getDatabase()
         .executeSync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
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
                        this.getDatabase()
                           .executeSync(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.getDatabase().getTablePrefix()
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
