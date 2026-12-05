package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddonRepositoryAllCommand extends AddonRepositoryListCommand {
   public AddonRepositoryAllCommand(DefaultAddonManager defaultAddonManager) {
      super(defaultAddonManager);
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.sendPage(sender, this.manager.getAddonRepository().getAddonRepository().values(), 1);
   }
}
