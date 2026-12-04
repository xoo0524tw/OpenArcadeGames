package ro.fr33styler.arcade.game.blockparty.floor.hologram;

import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Block;

public record BlockPartyBlockHologram(Block block, Hologram hologram) {
   public static final ChatColor[] a = new ChatColor[]{ChatColor.RED, ChatColor.AQUA, ChatColor.GREEN, ChatColor.LIGHT_PURPLE};

   public void a(ViewerManager var1) {
      this.block.setType(Material.AIR);
      var1.b(this.hologram);
   }
}
