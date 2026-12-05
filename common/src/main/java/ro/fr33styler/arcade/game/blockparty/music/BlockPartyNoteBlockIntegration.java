package ro.fr33styler.arcade.game.blockparty.music;

import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.integration.PluginIntegration;

import java.io.File;
import org.bukkit.Bukkit;

public class BlockPartyNoteBlockIntegration extends PluginIntegration {
   private final BlockPartyManager manager;

   public BlockPartyNoteBlockIntegration(BlockPartyManager manager2) {
      this.manager = manager2;
   }

   @Override
   public boolean canEnable() {
      return Bukkit.getPluginManager().getPlugin("NoteBlockAPI") != null;
   }

   @Override
   public void onEnable() {
      this.manager.setBlockPartySong(new BlockPartySong(new File(this.manager.getDataFolder(), "songs")));
   }

   @Override
   public void onDisable() {
      this.manager.setBlockPartySong((ro.fr33styler.arcade.game.blockparty.music.BlockPartySong)null);
   }
}
