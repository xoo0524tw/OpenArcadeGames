package ro.fr33styler.arcade.game.blockparty.music;

import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.integration.PluginIntegration;

import java.io.File;
import org.bukkit.Bukkit;

public class BlockPartyNoteBlockIntegration extends PluginIntegration {
   private final BlockPartyManager a;

   public BlockPartyNoteBlockIntegration(BlockPartyManager var1) {
      this.a = var1;
   }

   @Override
   public boolean a() {
      return Bukkit.getPluginManager().getPlugin("NoteBlockAPI") != null;
   }

   @Override
   public void b() {
      this.a.a(new BlockPartySong(new File(this.a.c(), "songs")));
   }

   @Override
   public void c() {
      this.a.a((ro.fr33styler.arcade.game.blockparty.music.BlockPartySong)null);
   }
}
