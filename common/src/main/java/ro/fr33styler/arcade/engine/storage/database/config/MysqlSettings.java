package ro.fr33styler.arcade.engine.storage.database.config;

import java.util.HashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MysqlSettings implements Configuration {
   @Setting("enabled")
   private boolean enabled;
   @Setting("host")
   private String host = "127.0.0.1";
   @Setting("database")
   private String database = "database";
   @Setting("port")
   private int port = 3306;
   @Setting("user")
   private String user = "Fr33styler";
   @Setting("password")
   private String password = "12345";
   @Setting("properties")
   private Map<String, String> properties = new HashMap<>(Map.of("useSSL", "true", "trustServerCertificate", "true", "autoReconnect", "true"));

   public boolean isEnabled() {
      return this.enabled;
   }

   public String getHost() {
      return this.host;
   }

   public String getDatabase() {
      return this.database;
   }

   public int getPort() {
      return this.port;
   }

   public String getUser() {
      return this.user;
   }

   public String getPassword() {
      return this.password;
   }

   public Map<String, String> getProperties() {
      return this.properties;
   }
}
