package ro.fr33styler.arcade.engine.storage.database.sqlite;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;

import java.io.File;
import java.sql.DriverManager;
import java.sql.ResultSet;
import org.apache.commons.lang.mutable.MutableBoolean;
import org.bukkit.Bukkit;

public class SqliteDatabase extends SqlDatabase {
   public SqliteDatabase(DefaultEngine var1, File var2) throws java.sql.SQLException {
      super(var1, DriverManager.getConnection("jdbc:sqlite:" + var2));
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_id (id INTEGER PRIMARY KEY, uuid CHAR(36) UNIQUE, name VARCHAR(16));");
   }

   @Override
   public void a() {
      this.a("SELECT monthly, weekly FROM " + this.b() + "_time WHERE id = 1 LIMIT 1;", var1 -> {
         try (ResultSet var2 = var1.executeQuery()) {
            if (var2.next()) {
               this.e();
            } else {
               this.d();
            }
         }
      });
   }

   private void d() {
      this.a("INSERT INTO " + this.b() + "_time VALUES (1, DATETIME('now', '+7 day'), DATETIME('now', '+1 month'));");
   }

   private void e() {
      this.a("SELECT monthly FROM " + this.b() + "_time where monthly < (SELECT DATETIME('now')) LIMIT 1;", var1 -> {
         try (ResultSet var2 = var1.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> {
               for (AbstractGameManager var2x : this.a.getGameManagerRegistry()) {
                  var2x.BAsBombLobbersStorage().e().c();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET monthly = DATETIME('now', '+1 month') WHERE id = 1;");
         }
      });
      this.a("SELECT weekly FROM " + this.b() + "_time where weekly < (SELECT DATETIME('now')) LIMIT 1;", var1 -> {
         try (ResultSet var2 = var1.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> {
               for (AbstractGameManager var2x : this.a.getGameManagerRegistry()) {
                  var2x.BAsBombLobbersStorage().e().d();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET weekly = DATETIME('now', '+7 day') WHERE id = 1;");
         }
      });
   }

   @Override
   public boolean a(String var1, String var2) {
      MutableBoolean var3 = new MutableBoolean(false);
      this.b("PRAGMA table_info(\"" + var1 + "\");", var2x -> {
         try (ResultSet var3x = var2x.executeQuery()) {
            while (var3x.next()) {
               if (var3x.getString("name").equals(var2)) {
                  var3.setValue(true);
                  break;
               }
            }
         }
      });
      return var3.booleanValue();
   }
}
