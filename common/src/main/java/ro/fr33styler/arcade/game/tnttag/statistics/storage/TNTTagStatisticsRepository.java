package ro.fr33styler.arcade.game.tnttag.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;
import ro.fr33styler.arcade.game.tnttag.statistics.TNTTagStatistics;

import java.sql.ResultSet;

public class TNTTagStatisticsRepository extends GameStatisticsRepository {
   public TNTTagStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "tnt_tag");
   }

   @Override
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, kills INT);");
   }

   public void loadStatistics(TNTTagStatistics tNTTagStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTTagStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(tNTTagStatistics, var3);
            }

            tNTTagStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(TNTTagStatistics tNTTagStatistics, ResultSet resultSet) throws java.sql.SQLException {
      tNTTagStatistics.deserializeProperties(resultSet.getString("options"));
      tNTTagStatistics.setWins(resultSet.getInt("wins"));
      tNTTagStatistics.setWinStreak(resultSet.getInt("win_streak"));
      tNTTagStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      tNTTagStatistics.setLoses(resultSet.getInt("loses"));
      tNTTagStatistics.setKills(resultSet.getInt("kills"));
   }

   public void saveStatistics(TNTTagStatistics tNTTagStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTTagStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.updateStatistics(tNTTagStatistics);
            } else {
               this.insertStatistics(tNTTagStatistics);
            }
         }
      });
   }

   private void insertStatistics(TNTTagStatistics tNTTagStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, tNTTagStatistics.getUUID().toString());
         preparedStatement.setString(2, tNTTagStatistics.serializeProperties());
         preparedStatement.setInt(3, tNTTagStatistics.getWins());
         preparedStatement.setInt(4, tNTTagStatistics.getWinStreak());
         preparedStatement.setInt(5, tNTTagStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, tNTTagStatistics.getLoses());
         preparedStatement.setInt(7, tNTTagStatistics.getKills());
         preparedStatement.executeUpdate();
      });
   }

   private void updateStatistics(TNTTagStatistics tNTTagStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, kills = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, tNTTagStatistics.serializeProperties());
               preparedStatement.setInt(2, tNTTagStatistics.getWins());
               preparedStatement.setInt(3, tNTTagStatistics.getWinStreak());
               preparedStatement.setInt(4, tNTTagStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, tNTTagStatistics.getLoses());
               preparedStatement.setInt(6, tNTTagStatistics.getKills());
               preparedStatement.setString(7, tNTTagStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(TNTTagGamer tNTTagGamer) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", tNTTagGamer);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", tNTTagGamer);
   }

   private void upsertPeriodicStatistics(String text, TNTTagGamer tNTTagGamer) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, tNTTagGamer.getUUID().toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePeriodicStatistics(text, tNTTagGamer);
            } else {
               this.insertPeriodicStatistics(text, tNTTagGamer);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, TNTTagGamer tNTTagGamer) {
      String text2 = "current_win_streak";
      if (tNTTagGamer.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (tNTTagGamer.getLoses() > 0) {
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
               preparedStatement.setInt(1, tNTTagGamer.getWins());
               preparedStatement.setInt(2, tNTTagGamer.getLoses());
               preparedStatement.setInt(3, tNTTagGamer.getKills());
               preparedStatement.setString(4, tNTTagGamer.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, TNTTagGamer tNTTagGamer) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, tNTTagGamer.getUUID().toString());
         preparedStatement.setInt(2, tNTTagGamer.getWins());
         preparedStatement.setInt(3, tNTTagGamer.getWins());
         preparedStatement.setInt(4, tNTTagGamer.getWins());
         preparedStatement.setInt(5, tNTTagGamer.getLoses());
         preparedStatement.setInt(6, tNTTagGamer.getKills());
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
