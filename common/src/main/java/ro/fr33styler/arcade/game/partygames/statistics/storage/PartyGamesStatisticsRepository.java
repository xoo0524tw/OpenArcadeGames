package ro.fr33styler.arcade.game.partygames.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.statistics.storage.GameStatisticsRepository;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;

import java.sql.ResultSet;
import java.util.UUID;

public class PartyGamesStatisticsRepository extends GameStatisticsRepository {
   public PartyGamesStatisticsRepository(DefaultEngine defaultEngine) {
      super(defaultEngine, "party_games");
   }

   @Override
   public void createTables() {
      this.migrateLegacyTables();
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.getDatabase().executeAsync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
   }

   public void loadStatistics(PartyGamesStatistics partyGamesStatistics) {
      this.getDatabase().executeAsync("SELECT * FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.readStatistics(partyGamesStatistics, var3);
            }

            partyGamesStatistics.setLoaded(true);
         }
      });
   }

   private void readStatistics(PartyGamesStatistics partyGamesStatistics, ResultSet resultSet) throws java.sql.SQLException {
      partyGamesStatistics.deserializeProperties(resultSet.getString("options"));
      partyGamesStatistics.setWins(resultSet.getInt("wins"));
      partyGamesStatistics.setWinStreak(resultSet.getInt("win_streak"));
      partyGamesStatistics.setCurrentWinStreak(resultSet.getInt("current_win_streak"));
      partyGamesStatistics.setLoses(resultSet.getInt("loses"));
   }

   public void saveStatistics(PartyGamesStatistics partyGamesStatistics) {
      this.getDatabase().executeAsync("SELECT id FROM " + this.tableName + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.updateStatistics(partyGamesStatistics);
            } else {
               this.insertStatistics(partyGamesStatistics);
            }
         }
      });
   }

   private void insertStatistics(PartyGamesStatistics partyGamesStatistics) {
      this.getDatabase().executeAsync("INSERT INTO " + this.tableName + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());
         preparedStatement.setString(2, partyGamesStatistics.serializeProperties());
         preparedStatement.setInt(3, partyGamesStatistics.getWins());
         preparedStatement.setInt(4, partyGamesStatistics.getWinStreak());
         preparedStatement.setInt(5, partyGamesStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, partyGamesStatistics.getLoses());
         preparedStatement.executeUpdate();
      });
   }

   private void updateStatistics(PartyGamesStatistics partyGamesStatistics) {
      this.getDatabase()
         .executeAsync(
            "UPDATE "
               + this.tableName
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, partyGamesStatistics.serializeProperties());
               preparedStatement.setInt(2, partyGamesStatistics.getWins());
               preparedStatement.setInt(3, partyGamesStatistics.getWinStreak());
               preparedStatement.setInt(4, partyGamesStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, partyGamesStatistics.getLoses());
               preparedStatement.setString(6, partyGamesStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void saveAllTimeMatchStats(UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.updatePeriodicStatistics(this.tableName, uuid, partyGamesTeamMember);
   }

   public void savePeriodicMatchStats(UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.upsertPeriodicStatistics(this.tableName + "_weekly", uuid, partyGamesTeamMember);
      this.upsertPeriodicStatistics(this.tableName + "_monthly", uuid, partyGamesTeamMember);
   }

   private void upsertPeriodicStatistics(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.getDatabase().executeAsync("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var5 = preparedStatement.executeQuery()) {
            if (var5.next()) {
               this.updatePeriodicStatistics(text, uuid, partyGamesTeamMember);
            } else {
               this.insertPeriodicStatistics(text, uuid, partyGamesTeamMember);
            }
         }
      });
   }

   private void updatePeriodicStatistics(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      String text2 = "current_win_streak";
      if (partyGamesTeamMember.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (partyGamesTeamMember.getLoses() > 0) {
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
               + ", loses = loses + ? WHERE id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, partyGamesTeamMember.getWins());
               preparedStatement.setInt(2, partyGamesTeamMember.getLoses());
               preparedStatement.setString(3, uuid.toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void insertPeriodicStatistics(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.getDatabase().executeAsync("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setInt(2, partyGamesTeamMember.getWins());
         preparedStatement.setInt(3, partyGamesTeamMember.getWins());
         preparedStatement.setInt(4, partyGamesTeamMember.getWins());
         preparedStatement.setInt(5, partyGamesTeamMember.getLoses());
         preparedStatement.executeUpdate();
      });
   }

   private void createMigrationTables() {
      this.getDatabase().executeSync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.getDatabase().executeSync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.getDatabase().executeSync("CREATE TABLE IF NOT EXISTS " + this.tableName + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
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
                                 + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);",
                              preparedStatement2 -> {
                                 preparedStatement2.setString(1, text2);
                                 preparedStatement2.setString(2, text5);
                                 preparedStatement2.setInt(3, index);
                                 preparedStatement2.setInt(4, 0);
                                 preparedStatement2.setInt(5, 0);
                                 preparedStatement2.setInt(6, index2);
                                 preparedStatement2.executeUpdate();
                              }
                           );
                     } else {
                        this.getDatabase()
                           .executeSync(
                              "INSERT " + text4 + " INTO " + text + "_new VALUES ((SELECT id FROM " + this.getDatabase().getTablePrefix() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);",
                              preparedStatement3 -> {
                                 preparedStatement3.setString(1, text2);
                                 preparedStatement3.setInt(2, index);
                                 preparedStatement3.setInt(3, 0);
                                 preparedStatement3.setInt(4, 0);
                                 preparedStatement3.setInt(5, index2);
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
