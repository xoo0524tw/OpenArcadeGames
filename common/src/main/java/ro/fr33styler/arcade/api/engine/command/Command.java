package ro.fr33styler.arcade.api.engine.command;

import java.util.List;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.util.Path;

public interface Command {
   String getCommand();

   String getDisplayName();

   List<String> getAliases();

   default void putExecutor(CommandExecutor var1) {
      this.putExecutor(null, var1);
   }

   void putExecutor(Path var1, CommandExecutor var2);

   List<String> onSuggestion(CommandSender var1, String[] var2);

   void onExecute(CommandSender var1, String var2, String[] var3);
}
