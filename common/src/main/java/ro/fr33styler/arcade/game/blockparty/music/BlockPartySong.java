package ro.fr33styler.arcade.game.blockparty.music;

import ro.fr33styler.arcade.support.random.Randoms;

import com.xxmicloxx.NoteBlockAPI.model.Playlist;
import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import java.io.File;
import java.util.Arrays;

public class BlockPartySong {
   private final Song[] a;

   public BlockPartySong(File file) {
      File[] files = file.listFiles();
      if (files == null) {
         this.a = new Song[0];
      } else {
         int index = 0;
         Song[] songs = new Song[files.length];

         for (File file2 : files) {
            if (file2.getName().endsWith(".nbs")) {
               Song song = NBSDecoder.parse(file2);
               if (song != null) {
                  songs[index++] = song;
               }
            }
         }

         this.a = Arrays.copyOf(songs, index);
      }
   }

   Playlist a() {
      Randoms.b(this.a);
      return new Playlist(this.a);
   }
}
