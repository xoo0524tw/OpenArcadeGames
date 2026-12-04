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
   public void getSuggestions(String var1, Collection<String> var2) {
      for (Player var4 : Bukkit.getOnlinePlayers()) {
         if (Strings.a(var4.getName(), var1, true)) {
            var2.add(var4.getName());
         }
      }
   }
}
