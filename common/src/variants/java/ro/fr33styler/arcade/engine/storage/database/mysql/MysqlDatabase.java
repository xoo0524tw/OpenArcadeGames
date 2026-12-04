package ro.fr33styler.arcade.engine.storage.database.mysql;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.storage.database.config.MysqlSettings;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Properties;
import org.apache.commons.lang.mutable.MutableBoolean;
import org.bukkit.Bukkit;

public class MysqlDatabase extends SqlDatabase {
   public MysqlDatabase(DefaultEngine var1, MysqlSettings var2, Properties var3) throws java.sql.SQLException {
      super(var1, DriverManager.getConnection("jdbc:mysql://" + var2.b() + ":" + var2.d() + "/" + var2.c(), var3));
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_id (id INT AUTO_INCREMENT PRIMARY KEY, uuid CHAR(36) UNIQUE, name VARCHAR(16));");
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
      this.a("INSERT INTO " + this.b() + "_time VALUES (1, DATE_ADD(NOW(), INTERVAL 7 DAY), DATE_ADD(NOW(), INTERVAL 1 MONTH));");
   }

   private void e() {
      this.a("SELECT monthly FROM " + this.b() + "_time where monthly < (SELECT NOW()) LIMIT 1;", var1 -> {
         try (ResultSet var2 = var1.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> {
               for (AbstractGameManager var2x : this.a.getGameManagerRegistry()) {
                  var2x.BAsBombLobbersStorage().e().c();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET monthly = DATE_ADD(NOW(), INTERVAL 1 MONTH) WHERE id = 1;");
         }
      });
      this.a("SELECT weekly FROM " + this.b() + "_time where weekly < (SELECT NOW()) LIMIT 1;", var1 -> {
         try (ResultSet var2 = var1.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.a.getPlugin(), () -> {
               for (AbstractGameManager var2x : this.a.getGameManagerRegistry()) {
                  var2x.BAsBombLobbersStorage().e().d();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET weekly = DATE_ADD(NOW(), INTERVAL 7 DAY) WHERE id = 1;");
         }
      });
   }

   private boolean c(String var1) {
      MutableBoolean var2 = new MutableBoolean(false);
      this.b("SHOW TABLES LIKE " + var1 + ";", var1x -> {
         try (ResultSet var2x = var1x.executeQuery()) {
            var2.setValue(var2x.next());
         }
      });
      return var2.booleanValue();
   }

   @Override
   public boolean a(String var1, String var2) {
      if (!this.c(var1)) {
         return false;
      }

      MutableBoolean var3 = new MutableBoolean(false);
      this.b("SHOW COLUMNS FROM " + var1 + " LIKE '" + var2 + "';", var1x -> {
         try (ResultSet var2x = var1x.executeQuery()) {
            var3.setValue(var2x.next());
         }
      });
      return var3.booleanValue();
   }
}
