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
   public SqliteDatabase(DefaultEngine defaultEngine, File file) throws java.sql.SQLException {
      super(defaultEngine, DriverManager.getConnection("jdbc:sqlite:" + file));
      this.a("CREATE TABLE IF NOT EXISTS " + this.b() + "_id (id INTEGER PRIMARY KEY, uuid CHAR(36) UNIQUE, name VARCHAR(16));");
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
      this.a("INSERT INTO " + this.b() + "_time VALUES (1, DATETIME('now', '+7 day'), DATETIME('now', '+1 month'));");
   }

   private void e() {
      this.a("SELECT monthly FROM " + this.b() + "_time where monthly < (SELECT DATETIME('now')) LIMIT 1;", preparedStatement -> {
         try (ResultSet var2 = preparedStatement.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
                  abstractGameManager.getStorage().e().c();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET monthly = DATETIME('now', '+1 month') WHERE id = 1;");
         }
      });
      this.a("SELECT weekly FROM " + this.b() + "_time where weekly < (SELECT DATETIME('now')) LIMIT 1;", preparedStatement2 -> {
         try (ResultSet var2 = preparedStatement2.executeQuery()) {
            if (!var2.next()) {
               return;
            }

            Bukkit.getScheduler().runTask(this.engine.getPlugin(), () -> {
               for (AbstractGameManager abstractGameManager2 : this.engine.getGameManagerRegistry()) {
                  abstractGameManager2.getStorage().e().d();
               }
            });
            this.a("UPDATE " + this.b() + "_time SET weekly = DATETIME('now', '+7 day') WHERE id = 1;");
         }
      });
   }

   @Override
   public boolean a(String text, String text2) {
      MutableBoolean mutableBoolean = new MutableBoolean(false);
      this.b("PRAGMA table_info(\"" + text + "\");", preparedStatement -> {
         try (ResultSet var3x = preparedStatement.executeQuery()) {
            while (var3x.next()) {
               if (var3x.getString("name").equals(text2)) {
                  mutableBoolean.setValue(true);
                  break;
               }
            }
         }
      });
      return mutableBoolean.booleanValue();
   }
}
