package ro.fr33styler.arcade.engine.storage.database.config;

import java.util.HashMap;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class MysqlSettings implements Configuration {
   @Setting("enabled")
   private boolean a;
   @Setting("host")
   private String b = "127.0.0.1";
   @Setting("database")
   private String c = "database";
   @Setting("port")
   private int d = 3306;
   @Setting("user")
   private String e = "Fr33styler";
   @Setting("password")
   private String f = "12345";
   @Setting("properties")
   private Map<String, String> g = new HashMap<>(Map.of("useSSL", "true", "trustServerCertificate", "true", "autoReconnect", "true"));

   public boolean a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public String e() {
      return this.e;
   }

   public String f() {
      return this.f;
   }

   public Map<String, String> g() {
      return this.g;
   }
}
