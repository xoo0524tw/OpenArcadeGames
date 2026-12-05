package ro.fr33styler.arcade.platform.bukkit.command;

import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class BukkitCommandBridge extends Command {
   private final ro.fr33styler.arcade.api.engine.command.Command command;

   BukkitCommandBridge(ro.fr33styler.arcade.api.engine.command.Command arcadeCommand) {
      super(arcadeCommand.getCommand(), "", "/", arcadeCommand.getAliases());
      this.command = arcadeCommand;
   }

   public ro.fr33styler.arcade.api.engine.command.Command getArcadeCommand() {
      return this.command;
   }

   @Override
   public boolean execute(CommandSender sender, String label, String[] args) {
      this.command.onExecute(sender, label, args);
      return true;
   }

   @Override
   public List<String> tabComplete(CommandSender sender, String label, String[] args) {
      return this.command.onSuggestion(sender, args);
   }
}
