package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class InstallAddonCommand implements CommandExecutor {
   private final ArgumentSet a;
   private final DefaultAddonManager b;

   public InstallAddonCommand(DefaultAddonManager var1) {
      this.b = var1;
      this.a = new DefaultArgumentSet(new Argument[]{new CollectionArgument("name", null, var1.getAddonRepository().a().keySet())});
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.a().getPlugin().getName() + ".admin");
   }

   public ArgumentSet getArguments() {
      return this.a;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.b.getAddonRepository().download(var1, var3[var4]);
   }
}
