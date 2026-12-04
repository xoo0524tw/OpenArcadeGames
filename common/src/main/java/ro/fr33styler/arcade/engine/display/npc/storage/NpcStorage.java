package ro.fr33styler.arcade.engine.display.npc.storage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class NpcStorage implements Configuration {
   private final File a;
   private final ConfigManager b;
   @Setting("npcs")
   private List<Location> c = new ArrayList<>();

   public NpcStorage(ConfigManager var1, File var2) {
      this.b = var1;
      this.a = new File(var2, "npcs.yml");
   }

   public List<Location> a() {
      return this.c;
   }

   public void b() {
      this.b.tryLoad(this, this.a);
   }

   public void c() {
      this.b.trySave(this, this.a);
   }
}
