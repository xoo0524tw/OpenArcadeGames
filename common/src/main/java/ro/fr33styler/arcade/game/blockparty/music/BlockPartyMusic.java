package ro.fr33styler.arcade.game.blockparty.music;

import com.xxmicloxx.NoteBlockAPI.songplayer.RadioSongPlayer;
import org.bukkit.entity.Player;

public class BlockPartyMusic {
   private final RadioSongPlayer a;

   public BlockPartyMusic(BlockPartySong blockPartySong) {
      this.a = new RadioSongPlayer(blockPartySong.a());
      this.a.setRandom(true);
      this.a.setPlaying(true);
   }

   public void a(Player player) {
      this.a.addPlayer(player);
   }

   public void b(Player player) {
      this.a.removePlayer(player);
   }

   public void a(boolean flag) {
      this.a.setPlaying(flag);
   }

   public void a() {
      this.a.destroy();
   }
}
