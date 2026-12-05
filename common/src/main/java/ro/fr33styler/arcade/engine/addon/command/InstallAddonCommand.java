package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class InstallAddonCommand implements CommandExecutor {
   private final ArgumentSet arguments;
   private final DefaultAddonManager manager;

   public InstallAddonCommand(DefaultAddonManager manager2) {
      this.manager = manager2;
      this.arguments = new DefaultArgumentSet(new Argument[]{new CollectionArgument("name", null, manager2.getAddonRepository().getAddonRepository().keySet())});
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getEngine().getPlugin().getName() + ".admin");
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.manager.getAddonRepository().download(sender, texts[index]);
   }
}
