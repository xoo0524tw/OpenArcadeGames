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
   private final String b;
   protected final DefaultEngine engine;
   private final Connection c;
   private final ExecutorService executor;
   private final Queue<Runnable> queue = new ArrayDeque<>();

   public SqlDatabase(DefaultEngine engine2, Connection connection) {
      this.engine = engine2;
      this.c = connection;
      this.b = engine2.getNamespace().replace('-', '_');
      this.executor = engine2.getJdkFeatures().startSingleThreadExecutor();
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_time (id TINYINT UNIQUE, weekly DATETIME, monthly DATETIME);");
   }

   public String b() {
      return this.b;
   }

   public void a(String text) {
      this.a(() -> this.b(text));
   }

   public void a(String text, PreparedStatementConsumer preparedStatementConsumer) {
      this.a(() -> this.b(text, preparedStatementConsumer));
   }

   public void b(String text) {
      try (Statement var2 = this.c.createStatement()) {
         var2.execute(text);
      } catch (SQLException ex) {
         ex.printStackTrace();
      }
   }

   public void b(String text, PreparedStatementConsumer preparedStatementConsumer) {
      try (PreparedStatement var3 = this.c.prepareStatement(text)) {
         preparedStatementConsumer.accept(var3);
      } catch (SQLException ex) {
         ex.printStackTrace();
      }
   }

   private void a(Runnable runnable) {
      if (this.executor.isShutdown()) {
         this.queue.add(runnable);
      } else {
         this.executor.execute(runnable);
      }
   }

   public abstract void a();

   public abstract boolean a(String var1, String var2);

   public void a(UUID uuid, String text) {
      this.a("SELECT name FROM " + this.b() + "_id WHERE uuid = ? LIMIT 1;", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());

         try (ResultSet var4 = preparedStatement.executeQuery()) {
            if (var4.next()) {
               this.b(uuid, text);
            } else {
               this.c(uuid, text);
            }
         }
      });
   }

   private void b(UUID uuid, String text) {
      this.a("UPDATE " + this.b() + "_id SET name = ? WHERE uuid = ?;", preparedStatement -> {
         preparedStatement.setString(1, text);
         preparedStatement.setString(2, uuid.toString());
         preparedStatement.executeUpdate();
      });
   }

   private void c(UUID uuid, String text) {
      this.a("INSERT INTO " + this.b() + "_id(uuid, name) VALUES (?, ?);", preparedStatement -> {
         preparedStatement.setString(1, uuid.toString());
         preparedStatement.setString(2, text);
         preparedStatement.executeUpdate();
      });
   }

   public void c() {
      try {
         this.queue.addAll(this.executor.shutdownNow());
         this.executor.awaitTermination(3L, TimeUnit.MINUTES);

         while (!this.queue.isEmpty()) {
            this.queue.poll().run();
         }

         this.c.close();
      } catch (SQLException | InterruptedException ex) {
         ex.printStackTrace();
      }
   }
}
