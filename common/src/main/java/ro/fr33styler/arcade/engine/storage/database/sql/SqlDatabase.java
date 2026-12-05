package ro.fr33styler.arcade.engine.storage.database.sql;

import ro.fr33styler.arcade.engine.core.DefaultEngine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class SqlDatabase {
   private final String tablePrefix;
   protected final DefaultEngine engine;
   private final Connection connection;
   private final ExecutorService executor;
   private final Queue<Runnable> queue = new ArrayDeque<>();

   public SqlDatabase(DefaultEngine engine2, Connection connection) {
      this.engine = engine2;
      this.connection = connection;
      this.tablePrefix = engine2.getNamespace().replace('-', '_');
      this.executor = engine2.getJdkFeatures().startSingleThreadExecutor();
      this.executeAsync("CREATE TABLE IF NOT EXISTS " + this.getTablePrefix() + "_time (id TINYINT UNIQUE, weekly DATETIME, monthly DATETIME);");
   }

   public String getTablePrefix() {
      return this.tablePrefix;
   }

   public void executeAsync(String text) {
      this.submit(() -> this.executeSync(text));
   }

   public void executeAsync(String text, PreparedStatementConsumer preparedStatementConsumer) {
      this.submit(() -> this.executeSync(text, preparedStatementConsumer));
   }

   public void executeSync(String text) {
      try (Statement var2 = this.connection.createStatement()) {
         var2.execute(text);
      } catch (SQLException ex) {
         ex.printStackTrace();
      }
   }

   public void executeSync(String text, PreparedStatementConsumer preparedStatementConsumer) {
      try (PreparedStatement var3 = this.connection.prepareStatement(text)) {
         preparedStatementConsumer.accept(var3);
      } catch (SQLException ex) {
         ex.printStackTrace();
      }
   }

   private void submit(Runnable runnable) {
      if (this.executor.isShutdown()) {
         this.queue.add(runnable);
      } else {
         this.executor.execute(runnable);
      }
   }

   public abstract void checkResetTimers();

   public abstract boolean hasColumn(String var1, String var2);

   public void upsertPlayer(UUID uuid, String text) {
      this.executeAsync("SELECT name FROM " + this.getTablePrefix() + "_id WHERE uuid = ? LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.updatePlayerName(uuid, text);
            } else {
               this.insertPlayer(uuid, text);
            }
         }
      });
   }

   private void updatePlayerName(UUID uuid, String text) {
      this.executeAsync("UPDATE " + this.getTablePrefix() + "_id SET name = ? WHERE uuid = ?;", preparedStatement -> {
         preparedStatement.setString(1, text);
         preparedStatement.setString(2, uuid.toString());
         preparedStatement.executeUpdate();
      });
   }

   private void insertPlayer(UUID uuid, String text) {
      this.executeAsync("INSERT INTO " + this.getTablePrefix() + "_id(uuid, name) VALUES (?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setString(2, text);
         preparedStatement.executeUpdate();
      });
   }

   public void close() {
      try {
         this.queue.addAll(this.executor.shutdownNow());
         this.executor.awaitTermination(3L, TimeUnit.MINUTES);

         while (!this.queue.isEmpty()) {
            this.queue.poll().run();
         }

         this.connection.close();
      } catch (SQLException | InterruptedException ex) {
         ex.printStackTrace();
      }
   }
}
