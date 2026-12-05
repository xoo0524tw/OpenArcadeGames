package ro.fr33styler.arcade.game.blockparty.music;

import com.xxmicloxx.NoteBlockAPI.songplayer.RadioSongPlayer;
import org.bukkit.entity.Player;

public class BlockPartyMusic {
   private final RadioSongPlayer songPlayer;

   public BlockPartyMusic(BlockPartySong blockPartySong) {
      this.songPlayer = new RadioSongPlayer(blockPartySong.createShuffledPlaylist());
      this.songPlayer.setRandom(true);
      this.songPlayer.setPlaying(true);
   }

   public void addPlayer(Player player) {
      this.songPlayer.addPlayer(player);
   }

   public void removePlayer(Player player) {
      this.songPlayer.removePlayer(player);
   }

   public void setPlaying(boolean flag) {
      this.songPlayer.setPlaying(flag);
   }

   public void destroy() {
      this.songPlayer.destroy();
   }
}
