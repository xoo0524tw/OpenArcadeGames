package ro.fr33styler.arcade.engine.command.argument;

import ro.fr33styler.arcade.support.text.Strings;

import java.util.Collection;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PlayerArgument extends StringArgument {
   public PlayerArgument() {
      super("player");
   }

   @Override
   public void getSuggestions(String text, Collection<String> collection) {
      for (Player player : Bukkit.getOnlinePlayers()) {
         if (Strings.startsWith(player.getName(), text, true)) {
            collection.add(player.getName());
         }
      }
   }
}
