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
   public MysqlDatabase(DefaultEngine defaultEngine, MysqlSettings mysqlSettings, Properties properties) throws java.sql.SQLException {
      super(defaultEngine, DriverManager.getConnection("jdbc:mysql://" + mysqlSettings.getHost() + ":" + mysqlSettings.getPort() + "/" + mysqlSettings.getDatabase(), properties));
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_id (id INT AUTO_INCREMENT PRIMARY KEY, uuid CHAR(36) UNIQUE, name VARCHAR(16));");
   }

   @Override
   public void a() {
      this.a("SELECT monthly, weekly FROM " + this.b() + "_time WHERE id = 1 LIMIT 1;", preparedStatement -> {
         try (ResultSet var2 = preparedStatement.executeQuery()) {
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
      this.a("SELECT monthly FROM " + this.b() + "_time where monthly < (SELECT NOW()) LIMIT 1;", preparedStatement -> {
         try (ResultSet var2 = preparedStatement.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
                  abstractGameManager.getStorage().e().c();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET monthly = DATE_ADD(NOW(), INTERVAL 1 MONTH) WHERE id = 1;");
         }
      });
      this.a("SELECT weekly FROM " + this.b() + "_time where weekly < (SELECT NOW()) LIMIT 1;", preparedStatement2 -> {
         try (ResultSet var2 = preparedStatement2.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager2 : this.engine.getGameManagerRegistry()) {
                  abstractGameManager2.getStorage().e().d();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET weekly = DATE_ADD(NOW(), INTERVAL 7 DAY) WHERE id = 1;");
         }
      });
   }

   private boolean c(String text) {
      MutableBoolean mutableBoolean = new MutableBoolean(false);
      this.b("SHOW TABLES LIKE " + text + ";", preparedStatement -> {
         try (ResultSet var2x = preparedStatement.executeQuery()) {
            mutableBoolean.setValue(var2x.next());
         }
      });
      return mutableBoolean.booleanValue();
   }

   @Override
   public boolean a(String text, String text2) {
      if (!this.c(text)) {
         return false;
      }

      MutableBoolean mutableBoolean = new MutableBoolean(false);
      this.b("SHOW COLUMNS FROM " + text + " LIKE '" + text2 + "';", preparedStatement -> {
         try (ResultSet var2x = preparedStatement.executeQuery()) {
            mutableBoolean.setValue(var2x.next());
         }
      });
      return mutableBoolean.booleanValue();
   }
}
