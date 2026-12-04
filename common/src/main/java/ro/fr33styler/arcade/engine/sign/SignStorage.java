package ro.fr33styler.arcade.engine.sign;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.block.Block;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class SignStorage implements Configuration {
   private final File a;
   private final ConfigManager b;
   @Setting("quick-join-signs")
   private List<Block> c = new ArrayList<>();
   @Setting("signs")
   private Map<String, GameSignSettings> d = new HashMap<>();

   public SignStorage(ConfigManager var1, File var2) {
      this.b = var1;
      this.a = new File(var2, "signs.yml");
   }

   public Map<String, GameSignSettings> a() {
      return this.d;
   }

   public void a(Block var1, String var2) {
      this.a(var1);
      int var3 = 0;

      while (this.d.containsKey(String.valueOf(var3))) {
         var3++;
      }

      GameSignSettings var4 = new GameSignSettings();
      var4.a(var1);
      var4.a(var2);
      this.d.put(String.valueOf(var3), var4);
   }

   public boolean a(Block var1) {
      return this.d.values().removeIf(var1x -> var1x.a().equals(var1));
   }

   public List<Block> b() {
      return this.c;
   }

   public void c() {
      this.b.tryLoad(this, this.a);
   }

   public void d() {
      this.b.trySave(this, this.a);
   }
}
