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
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
   }

   public void loadStatistics(PropHuntStatistics propHuntStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(propHuntStatistics, var3);
            }

            propHuntStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(PropHuntStatistics propHuntStatistics, ResultSet resultSet) throws java.sql.SQLException {
      propHuntStatistics.deserializeProperties(resultSet.getString("options"));
      propHuntStatistics.setWins(resultSet.getInt("wins"));
      propHuntStatistics.setWinStreak(resultSet.getInt("win_streak"));
      propHuntStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      propHuntStatistics.setLoses(resultSet.getInt("loses"));
      propHuntStatistics.setHiderWins(resultSet.getInt("hider_wins"));
      propHuntStatistics.setSeekerWins(resultSet.getInt("seeker_wins"));
   }

   public void saveStatistics(PropHuntStatistics propHuntStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.updateStatistics(propHuntStatistics);
            } else {
               this.insertStatistics(propHuntStatistics);
            }
         }
      });
   }

   private void insertStatistics(PropHuntStatistics propHuntStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, propHuntStatistics.getUUID().toString());
         preparedStatement.setString(2, propHuntStatistics.serializeProperties());
         preparedStatement.setInt(3, propHuntStatistics.getWins());
         preparedStatement.setInt(4, propHuntStatistics.getWinStreak());
         preparedStatement.setInt(5, propHuntStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, propHuntStatistics.getLoses());
         preparedStatement.setInt(7, propHuntStatistics.getHiderWins());
         preparedStatement.setInt(8, propHuntStatistics.getSeekerWins());
         preparedStatement.executeUpdate();
      });
   }

   private void updateStatistics(PropHuntStatistics propHuntStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, hider_wins = ?, seeker_wins = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, propHuntStatistics.serializeProperties());
               preparedStatement.setInt(2, propHuntStatistics.getWins());
               preparedStatement.setInt(3, propHuntStatistics.getWinStreak());
               preparedStatement.setInt(4, propHuntStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, propHuntStatistics.getLoses());
               preparedStatement.setInt(6, propHuntStatistics.getHiderWins());
               preparedStatement.setInt(7, propHuntStatistics.getSeekerWins());
               preparedStatement.setString(8, propHuntStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(PropHuntGamer propHuntGamer) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", propHuntGamer);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", propHuntGamer);
   }

   private void upsertPeriodicStatistics(String text, PropHuntGamer propHuntGamer) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, propHuntGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePeriodicStatistics(text, propHuntGamer);
            } else {
               this.insertPeriodicStatistics(text, propHuntGamer);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, PropHuntGamer propHuntGamer) {
      String text2 = "current_win_streak";
      if (propHuntGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (propHuntGamer.getLoses() > 0) {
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
               + ", loses = loses + ?, hider_wins = hider_wins + ?, seeker_wins = seeker_wins + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, propHuntGamer.getWins());
               preparedStatement.setInt(2, propHuntGamer.getLoses());
               preparedStatement.setInt(3, propHuntGamer.getHiderWins());
               preparedStatement.setInt(4, propHuntGamer.getSeekerWins());
               preparedStatement.setString(5, propHuntGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, PropHuntGamer propHuntGamer) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, propHuntGamer.getUUID().toString());
         preparedStatement.setInt(2, propHuntGamer.getWins());
         preparedStatement.setInt(3, propHuntGamer.getWins());
         preparedStatement.setInt(4, propHuntGamer.getWins());
         preparedStatement.setInt(5, propHuntGamer.getLoses());
         preparedStatement.setInt(6, propHuntGamer.getHiderWins());
         preparedStatement.setInt(7, propHuntGamer.getSeekerWins());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, hider_wins INT, seeker_wins INT);"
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
                     int index3 = var4.getInt("hider_wins");
                     int index4 = var4.getInt("seeker_wins");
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
