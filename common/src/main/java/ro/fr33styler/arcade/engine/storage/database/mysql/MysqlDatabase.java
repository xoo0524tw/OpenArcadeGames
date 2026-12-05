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
      this.executeAsync("CREATE TABLE IF NOT EXISTS " + this.getTablePrefix() + "_id (id INT AUTO_INCREMENT PRIMARY KEY, uuid CHAR(36) UNIQUE, name VARCHAR(16));");
   }

   @Override
   public void checkResetTimers() {
      this.executeAsync("SELECT monthly, weekly FROM " + this.getTablePrefix() + "_time WHERE id = 1 LIMIT 1;", preparedStatement -> {
         try (ResultSet var2 = preparedStatement.executeQuery()) {
            if (var2.next()) {
               this.processExpiredTimers();
            } else {
               this.initializeTimers();
            }
         }
      });
   }

   private void initializeTimers() {
      this.executeAsync("INSERT INTO " + this.getTablePrefix() + "_time VALUES (1, DATE_ADD(NOW(), INTERVAL 7 DAY), DATE_ADD(NOW(), INTERVAL 1 MONTH));");
   }

   private void processExpiredTimers() {
      this.executeAsync("SELECT monthly FROM " + this.getTablePrefix() + "_time where monthly < (SELECT NOW()) LIMIT 1;", preparedStatement -> {
         try (ResultSet var2 = preparedStatement.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
                  abstractGameManager.getStorage().getStatisticsRepository().clearMonthly();
               }
            });
            this.executeAsync("UPDATE " + this.getTablePrefix() + "_time SET monthly = DATE_ADD(NOW(), INTERVAL 1 MONTH) WHERE id = 1;");
         }
      });
      this.executeAsync("SELECT weekly FROM " + this.getTablePrefix() + "_time where weekly < (SELECT NOW()) LIMIT 1;", preparedStatement2 -> {
         try (ResultSet var2 = preparedStatement2.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager2 : this.engine.getGameManagerRegistry()) {
                  abstractGameManager2.getStorage().getStatisticsRepository().clearWeekly();
               }
            });
            this.executeAsync("UPDATE " + this.getTablePrefix() + "_time SET weekly = DATE_ADD(NOW(), INTERVAL 7 DAY) WHERE id = 1;");
         }
      });
   }

   private boolean hasTable(String text) {
      MutableBoolean mutableBoolean = new MutableBoolean(false);
      this.executeSync("SHOW TABLES LIKE " + text + ";", preparedStatement -> {
         try (ResultSet var2x = preparedStatement.executeQuery()) {
            mutableBoolean.setValue(var2x.next());
         }
      });
      return mutableBoolean.booleanValue();
   }

   @Override
   public boolean hasColumn(String text, String text2) {
      if (!this.hasTable(text)) {
         return false;
      }

      MutableBoolean mutableBoolean = new MutableBoolean(false);
      this.executeSync("SHOW COLUMNS FROM " + text + " LIKE '" + text2 + "';", preparedStatement -> {
         try (ResultSet var2x = preparedStatement.executeQuery()) {
            mutableBoolean.setValue(var2x.next());
         }
      });
      return mutableBoolean.booleanValue();
   }
}
