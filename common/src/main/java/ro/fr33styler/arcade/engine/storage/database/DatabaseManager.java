package ro.fr33styler.arcade.engine.storage.database;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;
import ro.fr33styler.arcade.engine.storage.database.config.MysqlSettings;
import ro.fr33styler.arcade.engine.storage.database.mysql.MysqlDatabase;
import ro.fr33styler.arcade.engine.storage.database.sql.SqlDatabase;
import ro.fr33styler.arcade.engine.storage.database.sqlite.SqliteDatabase;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;

import java.io.File;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class DatabaseManager implements Configuration {
   private File file;
   private SqlDatabase sqlDatabase;
   private final DefaultEngine engine;
   @Setting("lobby")
   private Location lobby;
   @Setting("leaderboards")
   private Map<String, Location> leaderboards = new HashMap<>();
   @Setting("togglers-data")
   private Map<String, LeaderboardToggleSettings> togglersData = new HashMap<>();

   public DatabaseManager(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public Location getLobby() {
      return this.lobby;
   }

   public void setLobby(Location lobby2) {
      this.lobby = lobby2;
   }

   public Map<String, Location> getLeaderboards() {
      return this.leaderboards;
   }

   public Map<String, LeaderboardToggleSettings> getTogglersData() {
      return this.togglersData;
   }

   public SqlDatabase getSqlDatabase() {
      return this.sqlDatabase;
   }

   public void e() {
      this.file = new File(this.engine.getDataFolder(), "database");
      this.engine.getConfigManager().tryLoad(this, new File(this.file, "database.yml"));
   }

   public void f() {
      this.engine.getConfigManager().trySave(this, new File(this.file, "database.yml"));
   }

   public void g() {
      if (VendorMarkerProbe.a(this.engine.getPlugin()) && UserNonceMarkerProbe.a(this.engine.getPlugin())) {
         this.e();
         this.h();
         this.j();
      }

      this.m();
   }

   public void h() {
      for (Entry entry : this.getLeaderboards().entrySet()) {
         this.engine.getDisplayManager().a((String)entry.getKey(), (Location)entry.getValue());
      }
   }

   public void i() {
      this.engine.getDisplayManager().d();
   }

   public void j() {
      for (Entry entry : this.getTogglersData().entrySet()) {
         this.engine.getDisplayManager().a((String)entry.getKey(), (LeaderboardToggleSettings)entry.getValue());
      }
   }

   public void k() {
      this.engine.getDisplayManager().f();
   }

   private void m() {
      try {
         MysqlSettings mysqlSettings = new MysqlSettings();
         this.engine.getConfigManager().tryLoad(mysqlSettings, new File(this.file, "mysql.yml"));
         if (mysqlSettings.isEnabled()) {
            VersionAdapters.get().ensureJdbcDriverLoaded("com.mysql.jdbc.Driver");
            this.sqlDatabase = this.a(mysqlSettings);
         } else {
            File file2 = new File(this.file, "playerdata.db");
            File file3 = new File(this.file, "playerdata.sql");
            if (file3.exists() && !file2.exists()) {
               file3.renameTo(file2);
            }

            VersionAdapters.get().ensureJdbcDriverLoaded("org.sqlite.JDBC");
            this.sqlDatabase = new SqliteDatabase(this.engine, file2);
         }
      } catch (SQLException | ClassNotFoundException ex) {
         this.engine.getLogger().sendError(ex.getMessage());
         Bukkit.getPluginManager().disablePlugin(this.engine.getPlugin());
      }
   }

   private MysqlDatabase a(MysqlSettings mysqlSettings) throws SQLException {
      Properties properties = new Properties();
      properties.setProperty("user", mysqlSettings.getUser());
      properties.setProperty("password", mysqlSettings.getPassword());
      properties.putAll(mysqlSettings.getProperties());
      return new MysqlDatabase(this.engine, mysqlSettings, properties);
   }

   public void l() {
      if (this.sqlDatabase != null) {
         this.sqlDatabase.c();
      }

      this.i();
      this.k();
   }
}
