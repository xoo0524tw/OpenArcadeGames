package ro.fr33styler.arcade.game.blockparty.floor.hologram;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Block;

public record BlockPartyBlockHologram(Block block, Hologram hologram) {
   public static final ChatColor[] chatColors = new ChatColor[]{ChatColor.RED, ChatColor.AQUA, ChatColor.GREEN, ChatColor.LIGHT_PURPLE};

   public void remove(ViewerManager viewerManager) {
      this.block.setType(Material.AIR);
      viewerManager.unregister(this.hologram);
   }
}
