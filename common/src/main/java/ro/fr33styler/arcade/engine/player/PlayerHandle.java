package ro.fr33styler.arcade.engine.player;

import java.util.List;
import java.util.UUID;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class PlayerHandle {
   protected final Player player;

   public PlayerHandle(Player player) {
      this.player = player;
   }

   public final UUID getUUID() {
      return this.player.getUniqueId();
   }

   public final Player toPlayer() {
      return this.player;
   }

   public String getName() {
      return this.player.getName();
   }

   public void playSound(ArcadeSound sound, float volume, float pitch) {
      VersionAdapters.get().playSound(this.player, sound, volume, pitch);
   }

   public void sendMessage(String text) {
      if (!text.isEmpty()) {
         this.player.sendMessage(text);
      }
   }

   public void sendMessage(Text text, Context context) {
      this.sendMessage(text.render(context));
   }

   public void sendMessages(List<Text> list, Context context) {
      for (Text text : list) {
         this.sendMessage(text, context);
      }
   }

   public void sendActionBar(ServerPlatform serverPlatform, String text) {
      VersionAdapters.get().sendActionBar(serverPlatform, this.player, text);
   }

   public void sendActionBar(ServerPlatform serverPlatform, Text text, Context context) {
      this.sendActionBar(serverPlatform, text.render(context));
   }

   public void sendHeaderAndFooter(ServerPlatform serverPlatform, String header, String footer) {
      VersionAdapters.get().sendHeaderAndFooter(serverPlatform, this.player, header, footer);
   }

   public void sendTitle(ServerPlatform serverPlatform, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
      VersionAdapters.get().sendTitle(serverPlatform, this.player, title, subtitle, fadeIn, stay, fadeOut);
   }

   public void sendTitle(ServerPlatform serverPlatform, Text title, Text subtitle, Context context, int fadeIn, int stay, int fadeOut) {
      String resolvedTitle = title == null ? null : title.render(context);
      String resolvedSubtitle = subtitle == null ? null : subtitle.render(context);
      this.sendTitle(serverPlatform, resolvedTitle, resolvedSubtitle, fadeIn, stay, fadeOut);
   }
}
