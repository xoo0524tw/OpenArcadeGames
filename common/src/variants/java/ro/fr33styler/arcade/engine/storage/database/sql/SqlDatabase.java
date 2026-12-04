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
   protected final DefaultEngine a;
   private final Connection c;
   private final ExecutorService d;
   private final Queue<Runnable> e = new ArrayDeque<>();

   public SqlDatabase(DefaultEngine var1, Connection var2) {
      this.a = var1;
      this.c = var2;
      this.b = var1.b().replace('-', '_');
      this.d = var1.a().startSingleThreadExecutor();
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_time (id TINYINT UNIQUE, weekly DATETIME, monthly DATETIME);");
   }

   public String b() {
      return this.b;
   }

   public void a(String var1) {
      this.a(() -> this.b(var1));
   }

   public void a(String var1, PreparedStatementConsumer var2) {
      this.a(() -> this.b(var1, var2));
   }

   public void b(String var1) {
      try (Statement var2 = this.c.createStatement()) {
         var2.execute(var1);
      } catch (SQLException var7) {
         var7.printStackTrace();
      }
   }

   public void b(String var1, PreparedStatementConsumer var2) {
      try (PreparedStatement var3 = this.c.prepareStatement(var1)) {
         var2.accept(var3);
      } catch (SQLException var8) {
         var8.printStackTrace();
      }
   }

   private void a(Runnable var1) {
      if (this.d.isShutdown()) {
         this.e.add(var1);
      } else {
         this.d.execute(var1);
      }
   }

   public abstract void a();

   public abstract boolean a(String var1, String var2);

   public void a(UUID var1, String var2) {
      this.a("SELECT name FROM " + this.b() + "_id WHERE uuid = ? LIMIT 1;", var3 -> {
         var3.setString(1, var1.toString());

         try (ResultSet var4 = var3.executeQuery()) {
            if (var4.next()) {
               this.b(var1, var2);
            } else {
               this.c(var1, var2);
            }
         }
      });
   }

   private void b(UUID var1, String var2) {
      this.a("UPDATE " + this.b() + "_id SET name = ? WHERE uuid = ?;", var2x -> {
         var2x.setString(1, var2);
         var2x.setString(2, var1.toString());
         var2x.executeUpdate();
      });
   }

   private void c(UUID var1, String var2) {
      this.a("INSERT INTO " + this.b() + "_id(uuid, name) VALUES (?, ?);", var2x -> {
         var2x.setString(1, var1.toString());
         var2x.setString(2, var2);
         var2x.executeUpdate();
      });
   }

   public void c() {
      try {
         this.e.addAll(this.d.shutdownNow());
         this.d.awaitTermination(3L, TimeUnit.MINUTES);

         while (!this.e.isEmpty()) {
            this.e.poll().run();
         }

         this.c.close();
      } catch (SQLException | InterruptedException var2) {
         var2.printStackTrace();
      }
   }
}
