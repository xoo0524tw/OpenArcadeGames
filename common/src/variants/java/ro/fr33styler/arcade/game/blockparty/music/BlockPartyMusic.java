package ro.fr33styler.arcade.game.blockparty.music;

import com.xxmicloxx.NoteBlockAPI.songplayer.RadioSongPlayer;
import org.bukkit.entity.Player;

public class BlockPartyMusic {
   private final RadioSongPlayer a;

   public BlockPartyMusic(BlockPartySong var1) {
      this.a = new RadioSongPlayer(var1.a());
      this.a.setRandom(true);
      this.a.setPlaying(true);
   }

   public void a(Player var1) {
      this.a.addPlayer(var1);
   }

   public void b(Player var1) {
      this.a.removePlayer(var1);
   }

   public void a(boolean var1) {
      this.a.setPlaying(var1);
   }

   public void a() {
      this.a.destroy();
   }
}
