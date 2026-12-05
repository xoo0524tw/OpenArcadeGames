package ro.fr33styler.arcade.engine.statistics.storage;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardEntry;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;

import java.sql.ResultSet;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public abstract class GameStatisticsRepository {
   protected final DefaultEngine engine;
   protected final String tableName;

   public GameStatisticsRepository(DefaultEngine engine2, String text) {
      this.engine = engine2;
      this.tableName = text;
   }

   protected SqlDatabase getDatabase() {
      return this.engine.getDatabaseManager().getSqlDatabase();
   }

   public abstract void createTables();

   public void fetchTopEntries(String text, String text2, Consumer<LeaderboardEntry[]> consumer) {
      this.getDatabase()
         .executeAsync(
            "SELECT b.name, a." + text2 + " FROM " + text + " a LEFT JOIN " + this.getDatabase().getTablePrefix() + "_id b ON b.id = a.id ORDER BY a." + text2 + " DESC LIMIT 10;",
            preparedStatement -> {
               int index = 0;
               LeaderboardEntry[] leaderboardEntrys = new LeaderboardEntry[10];

               try (ResultSet var5 = preparedStatement.executeQuery()) {
                  while (var5.next()) {
                     leaderboardEntrys[index++] = new LeaderboardEntry(var5.getString(1), var5.getInt(2));
                  }
               }

               while (index < 10) {
                  leaderboardEntrys[index++] = new LeaderboardEntry(this.engine.getMessages().getLeaderboardNone(), 0);
               }

               Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> consumer.accept(leaderboardEntrys));
            }
         );
   }

   public void fetchPlayerRank(Player player, String text, String text2, BiConsumer<LeaderboardEntry, Integer> biConsumer) {
      this.getDatabase()
         .executeAsync(
            "SELECT a."
               + text2
               + ", (SELECT COUNT(*) FROM "
               + text
               + " b WHERE b."
               + text2
               + " > a."
               + text2
               + ") + 1 AS position FROM "
               + text
               + " a WHERE a.id IN (SELECT id FROM "
               + this.getDatabase().getTablePrefix()
               + "_id WHERE uuid = ?);",
            preparedStatement -> {
               preparedStatement.setString(1, player.getUniqueId().toString());

               try (ResultSet var4x = preparedStatement.executeQuery()) {
                  if (var4x.next()) {
                     int index = var4x.getInt(2);
                     LeaderboardEntry leaderboardEntry = new LeaderboardEntry(player.getName(), var4x.getInt(1));
                     if (this.engine.getPlugin().isEnabled()) {
                        Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> biConsumer.accept(leaderboardEntry, index));
                     }
                  }
               }
            }
         );
   }

   public void clearMonthly() {
      this.getDatabase().executeAsync("DELETE FROM " + this.tableName + "_monthly");
   }

   public void clearWeekly() {
      this.getDatabase().executeAsync("DELETE FROM " + this.tableName + "_weekly");
   }
}
