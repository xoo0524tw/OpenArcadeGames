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
   public void b() {
      this.g();
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + " (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().a("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
   }

   public void a(PartyGamesStatistics partyGamesStatistics) {
      this.a().a("SELECT * FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.a(partyGamesStatistics, var3);
            }

            partyGamesStatistics.a(true);
         }
      });
   }

   private void a(PartyGamesStatistics partyGamesStatistics, ResultSet resultSet) throws java.sql.SQLException {
      partyGamesStatistics.b(resultSet.getString("options"));
      partyGamesStatistics.a(resultSet.getInt("wins"));
      partyGamesStatistics.c(resultSet.getInt("win_streak"));
      partyGamesStatistics.d(resultSet.getInt("current_win_streak"));
      partyGamesStatistics.b(resultSet.getInt("loses"));
   }

   public void b(PartyGamesStatistics partyGamesStatistics) {
      this.a().a("SELECT id FROM " + this.b + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());

         try (ResultSet var3 = preparedStatement.executeQuery()) {
            if (var3.next()) {
               this.d(partyGamesStatistics);
            } else {
               this.c(partyGamesStatistics);
            }
         }
      });
   }

   private void c(PartyGamesStatistics partyGamesStatistics) {
      this.a().a("INSERT INTO " + this.b + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, partyGamesStatistics.getUUID().toString());
         preparedStatement.setString(2, partyGamesStatistics.c());
         preparedStatement.setInt(3, partyGamesStatistics.getWins());
         preparedStatement.setInt(4, partyGamesStatistics.getWinStreak());
         preparedStatement.setInt(5, partyGamesStatistics.getCurrentWinStreak());
         preparedStatement.setInt(6, partyGamesStatistics.getLoses());
         preparedStatement.executeUpdate();
      });
   }

   private void d(PartyGamesStatistics partyGamesStatistics) {
      this.a()
         .a(
            "UPDATE "
               + this.b
               + " SET options = ?, wins = ?, win_streak = ?, current_win_streak = ?, loses = ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, partyGamesStatistics.c());
               preparedStatement.setInt(2, partyGamesStatistics.getWins());
               preparedStatement.setInt(3, partyGamesStatistics.getWinStreak());
               preparedStatement.setInt(4, partyGamesStatistics.getCurrentWinStreak());
               preparedStatement.setInt(5, partyGamesStatistics.getLoses());
               preparedStatement.setString(6, partyGamesStatistics.getUUID().toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   public void a(UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.b(this.b, uuid, partyGamesTeamMember);
   }

   public void b(UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.a(this.b + "_weekly", uuid, partyGamesTeamMember);
      this.a(this.b + "_monthly", uuid, partyGamesTeamMember);
   }

   private void a(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.a().a("SELECT id FROM " + text + " WHERE id IN (SELECT id FROM " + this.a().b() + "_id WHERE uuid = ?) LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var5 = preparedStatement.executeQuery()) {
            if (var5.next()) {
               this.b(text, uuid, partyGamesTeamMember);
            } else {
               this.c(text, uuid, partyGamesTeamMember);
            }
         }
      });
   }

   private void b(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      String text2 = "current_win_streak";
      if (partyGamesTeamMember.getWins() > 0) {
         text2 = "current_win_streak + 1";
      } else if (partyGamesTeamMember.getLoses() > 0) {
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
               + ", loses = loses + ? WHERE id IN (SELECT id FROM "
               + this.a().b()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setInt(1, partyGamesTeamMember.getWins());
               preparedStatement.setInt(2, partyGamesTeamMember.getLoses());
               preparedStatement.setString(3, uuid.toString());
               preparedStatement.executeUpdate();
            }
         );
   }

   private void c(String text, UUID uuid, PartyGamesTeamMember partyGamesTeamMember) {
      this.a().a("INSERT INTO " + text + " VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setInt(2, partyGamesTeamMember.getWins());
         preparedStatement.setInt(3, partyGamesTeamMember.getWins());
         preparedStatement.setInt(4, partyGamesTeamMember.getWins());
         preparedStatement.setInt(5, partyGamesTeamMember.getLoses());
         preparedStatement.executeUpdate();
      });
   }

   private void e() {
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_new (id INT UNIQUE, options TEXT, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_weekly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
      this.a().b("CREATE TABLE IF NOT EXISTS " + this.b + "_monthly_new (id INT UNIQUE, wins INT, win_streak INT, current_win_streak INT, loses INT);");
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
                        this.a()
                           .b(
                              "INSERT " + text4 + " INTO " + text + "_new VALUES ((SELECT id FROM " + this.a().b() + "_id WHERE uuid = ? LIMIT 1), ?, ?, ?, ?);",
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
