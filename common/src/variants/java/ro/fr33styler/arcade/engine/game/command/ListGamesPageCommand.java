package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class ListGamesPageCommand extends ListGamesCommand {
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new NumericArgument("page")});

   public ListGamesPageCommand(AbstractGameManager var1) {
      super(var1);
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin") || var1.hasPermission(this.a.getId() + ".moderator");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      int var5 = Integer.parseInt(var3[var4]);
      this.a(var1, var2, var5);
   }
}
