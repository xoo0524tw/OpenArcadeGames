package ro.fr33styler.arcade.engine.display.npc.storage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class NpcStorage implements Configuration {
   private final File file;
   private final ConfigManager configManager;
   @Setting("npcs")
   private List<Location> npcs = new ArrayList<>();

   public NpcStorage(ConfigManager configManager2, File file2) {
      this.configManager = configManager2;
      this.file = new File(file2, "npcs.yml");
   }

   public List<Location> getNpcs() {
      return this.npcs;
   }

   public void load() {
      this.configManager.tryLoad(this, this.file);
   }

   public void save() {
      this.configManager.trySave(this, this.file);
   }
}
