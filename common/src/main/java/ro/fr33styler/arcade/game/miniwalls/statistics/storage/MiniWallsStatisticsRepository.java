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
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.getDatabase()
         .executeAsync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
   }

   public void loadStatistics(MiniWallsStatistics miniWallsStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(miniWallsStatistics, var3);
            }

            miniWallsStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(MiniWallsStatistics miniWallsStatistics, ResultSet resultSet) throws java.sql.SQLException {
      miniWallsStatistics.deserializeProperties(resultSet.getString("options"));
      miniWallsStatistics.setWins(resultSet.getInt("wins"));
      miniWallsStatistics.setWinStreak(resultSet.getInt("win_streak"));
      miniWallsStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      miniWallsStatistics.setLoses(resultSet.getInt("loses"));
      miniWallsStatistics.setDeaths(resultSet.getInt("deaths"));
      miniWallsStatistics.setKills(resultSet.getInt("kills"));
      miniWallsStatistics.setFinalKills(resultSet.getInt("final_kills"));
      miniWallsStatistics.setArrowsShot(resultSet.getInt("arrows_shot"));
      miniWallsStatistics.setWithersKilled(resultSet.getInt("withers_killed"));
      miniWallsStatistics.setWitherDamage(resultSet.getInt("withers_damage"));
   }

   public void saveStatistics(MiniWallsStatistics miniWallsStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.insertStatistics(miniWallsStatistics);
            } else {
               this.updateStatistics(miniWallsStatistics);
            }
         }
      });
   }

   private void updateStatistics(MiniWallsStatistics miniWallsStatistics) {
      this.getDatabase()
         .executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
            preparedStatement.setString(1, miniWallsStatistics.getUUID().toString());
            preparedStatement.setString(2, miniWallsStatistics.serializeProperties());
            preparedStatement.setInt(3, miniWallsStatistics.getWins());
            preparedStatement.setInt(4, miniWallsStatistics.getWinStreak());
            preparedStatement.setInt(5, miniWallsStatistics.getCurrentWinStreak());
            preparedStatement.setInt(6, miniWallsStatistics.getLoses());
            preparedStatement.setInt(7, miniWallsStatistics.getDeaths());
            preparedStatement.setInt(8, miniWallsStatistics.getKills());
            preparedStatement.setInt(9, miniWallsStatistics.getFinalKills());
            preparedStatement.setInt(10, miniWallsStatistics.getArrowsShot());
            preparedStatement.setInt(11, miniWallsStatistics.getWithersKilled());
            preparedStatement.setInt(12, miniWallsStatistics.getWitherDamage());
            preparedStatement.executeUpdate();
         });
   }

   public void insertStatistics(MiniWallsStatistics miniWallsStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ?, deaths = ?, kills = ?, final_kills = ?, arrows_shot = ?, withers_killed = ?, withers_damage = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, miniWallsStatistics.serializeProperties());
               preparedStatement.setInt(2, miniWallsStatistics.getWins());
               preparedStatement.setInt(3, miniWallsStatistics.getWinStreak());
               preparedStatement.setInt(4, miniWallsStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, miniWallsStatistics.getLoses());
               preparedStatement.setInt(6, miniWallsStatistics.getDeaths());
               preparedStatement.setInt(7, miniWallsStatistics.getKills());
               preparedStatement.setInt(8, miniWallsStatistics.getFinalKills());
               preparedStatement.setInt(9, miniWallsStatistics.getArrowsShot());
               preparedStatement.setInt(10, miniWallsStatistics.getWithersKilled());
               preparedStatement.setInt(11, miniWallsStatistics.getWitherDamage());
               preparedStatement.setString(12, miniWallsStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void savePeriodicStatistics(UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.updatePeriodicStatistics(this.tableName, uuid, miniWallsTeamMember);
   }

   public void savePeriodicMatchStats(UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", uuid, miniWallsTeamMember);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", uuid, miniWallsTeamMember);
   }

   private void upsertPeriodicStatistics(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var5 = preparedStatement.executeQuery()) {
            if (var5.next()) {
               this.updatePeriodicStatistics(text, uuid, miniWallsTeamMember);
            } else {
               this.insertPeriodicStatistics(text, uuid, miniWallsTeamMember);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      String text2 = "current_win_streak";
      if (miniWallsTeamMember.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (miniWallsTeamMember.getLoses() > 0) {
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
               + ", loses = loses + ?, deaths = deaths + ?, kills = kills + ?, final_kills = final_kills + ?, arrows_shot = arrows_shot + ?, withers_killed = withers_killed + ?, withers_damage = withers_damage + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, miniWallsTeamMember.getWins());
               preparedStatement.setInt(2, miniWallsTeamMember.getLoses());
               preparedStatement.setInt(3, miniWallsTeamMember.getDeaths());
               preparedStatement.setInt(4, miniWallsTeamMember.getKills());
               preparedStatement.setInt(5, miniWallsTeamMember.getFinalKills());
               preparedStatement.setInt(6, miniWallsTeamMember.getArrowsShot());
               preparedStatement.setInt(7, miniWallsTeamMember.getWithersKilled());
               preparedStatement.setInt(8, miniWallsTeamMember.getWitherDamage());
               preparedStatement.setString(9, uuid.toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, UUID uuid, MiniWallsTeamMember miniWallsTeamMember) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setInt(2, miniWallsTeamMember.getWins());
         preparedStatement.setInt(3, miniWallsTeamMember.getWins());
         preparedStatement.setInt(4, miniWallsTeamMember.getWins());
         preparedStatement.setInt(5, miniWallsTeamMember.getLoses());
         preparedStatement.setInt(6, miniWallsTeamMember.getDeaths());
         preparedStatement.setInt(7, miniWallsTeamMember.getKills());
         preparedStatement.setInt(8, miniWallsTeamMember.getFinalKills());
         preparedStatement.setInt(9, miniWallsTeamMember.getArrowsShot());
         preparedStatement.setInt(10, miniWallsTeamMember.getWithersKilled());
         preparedStatement.setInt(11, miniWallsTeamMember.getWitherDamage());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
         );
      this.getDatabase()
         .executeSync(
            "CREATE TABLE IF NOT EXISTS "
               + this.tableName
               + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT, deaths INT, kills INT, final_kills INT, arrows_shot INT, withers_killed INT, withers_damage INT);"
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
                     int index3 = var4.getInt("deaths");
                     int index4 = var4.getInt("kills");
                     int index5 = var4.getInt("final_kills");
                     int index6 = var4.getInt("arrows_shot");
                     int index7 = var4.getInt("withers_killed");
                     int index8 = var4.getInt("withers_damage");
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
                        this.getDatabase()
                           .executeSync(
                              "INSERT "
                                 + text4
                                 + " INTO "
                                 + text
                                 + "_new VALUES ((SELECT id FROM "
                                 + this.getDatabase().getTablePrefix()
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
