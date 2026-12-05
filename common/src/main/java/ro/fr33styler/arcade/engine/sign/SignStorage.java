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
   private final File file;
   private final ConfigManager configManager;
   @Setting("quick-join-signs")
   private List<Block> quickJoinSigns = new ArrayList<>();
   @Setting("signs")
   private Map<String, GameSignSettings> signs = new HashMap<>();

   public SignStorage(ConfigManager configManager2, File file2) {
      this.configManager = configManager2;
      this.file = new File(file2, "signs.yml");
   }

   public Map<String, GameSignSettings> getSigns() {
      return this.signs;
   }

   public void addSign(Block block, String text) {
      this.removeSign(block);
      int index = 0;

      while (this.signs.containsKey(String.valueOf(index))) {
         index++;
      }

      GameSignSettings gameSignSettings = new GameSignSettings();
      gameSignSettings.setBlock(block);
      gameSignSettings.setId(text);
      this.signs.put(String.valueOf(index), gameSignSettings);
   }

   public boolean removeSign(Block block) {
      return this.signs.values().removeIf(gameSignSettings -> gameSignSettings.getBlock().equals(block));
   }

   public List<Block> getQuickJoinSigns() {
      return this.quickJoinSigns;
   }

   public void load() {
      this.configManager.tryLoad(this, this.file);
   }

   public void save() {
      this.configManager.trySave(this, this.file);
   }
}
