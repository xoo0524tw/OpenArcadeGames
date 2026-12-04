package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class StartGameCommand implements CommandExecutor {
   private final AbstractGameManager a;
   private final ArgumentSet b;

   public StartGameCommand(AbstractGameManager var1) {
      this.a = var1;
      this.b = new DefaultArgumentSet(new Argument[]{new CollectionArgument("id", null, var1.getSessions().d().keySet())});
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin") || var1.hasPermission(this.a.getId() + ".moderator");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];
      ((AbstractGame)this.a.getSessions().d().get(var5)).a(var1);
   }
}
