package ro.fr33styler.arcade.platform.bukkit.command;

import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class BukkitCommandBridge extends Command {
   private final ro.fr33styler.arcade.api.engine.command.Command a;

   BukkitCommandBridge(ro.fr33styler.arcade.api.engine.command.Command var1) {
      super(var1.getCommand(), "", "/", var1.getAliases());
      this.a = var1;
   }

   public ro.fr33styler.arcade.api.engine.command.Command a() {
      return this.a;
   }

   @Override
   public boolean execute(CommandSender var1, String var2, String[] var3) {
      this.a.onExecute(var1, var2, var3);
      return true;
   }

   @Override
   public List<String> tabComplete(CommandSender var1, String var2, String[] var3) {
      return this.a.onSuggestion(var1, var3);
   }
}
