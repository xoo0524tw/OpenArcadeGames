package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.support.text.Strings;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;

public class PlaceholderApiResolver {
   public String resolve(OfflinePlayer offlinePlayer, String text) {
      return Strings.colorize(PlaceholderAPI.setPlaceholders(offlinePlayer, text));
   }
}
