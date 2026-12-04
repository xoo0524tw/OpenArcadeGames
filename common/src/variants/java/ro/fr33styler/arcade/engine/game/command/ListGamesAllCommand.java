package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class ListGamesAllCommand extends ListGamesCommand {
   public ListGamesAllCommand(AbstractGameManager var1) {
      super(var1);
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.a;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin") || var1.hasPermission(this.a.getId() + ".moderator");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.a(var1, var2, 1);
   }
}
