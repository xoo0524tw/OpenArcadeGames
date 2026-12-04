package ro.fr33styler.arcade.game.blockparty.music;

import ro.fr33styler.arcade.support.random.Randoms;

import com.xxmicloxx.NoteBlockAPI.model.Playlist;
import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import java.io.File;
import java.util.Arrays;

public class BlockPartySong {
   private final Song[] a;

   public BlockPartySong(File var1) {
      File[] var2 = var1.listFiles();
      if (var2 == null) {
         this.a = new Song[0];
      } else {
         int var3 = 0;
         Song[] var4 = new Song[var2.length];

         for (File var8 : var2) {
            if (var8.getName().endsWith(".nbs")) {
               Song var9 = NBSDecoder.parse(var8);
               if (var9 != null) {
                  var4[var3++] = var9;
               }
            }
         }

         this.a = Arrays.copyOf(var4, var3);
      }
   }

   Playlist a() {
      Randoms.b(this.a);
      return new Playlist(this.a);
   }
}
