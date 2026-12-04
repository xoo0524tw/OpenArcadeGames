package ro.fr33styler.arcade.api.engine.command;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public interface CommandExecutor extends Comparable<CommandExecutor> {
   ArgumentSet getArguments();

   default boolean isPlayerOnly() {
      return false;
   }

   default boolean hasPermission(CommandSender var1) {
      return true;
   }

   void execute(CommandSender var1, String var2, String[] var3, int var4);

   default int compareTo(CommandExecutor var1) {
      return Integer.compare(this.getArguments().size(), var1.getArguments().size());
   }
}
