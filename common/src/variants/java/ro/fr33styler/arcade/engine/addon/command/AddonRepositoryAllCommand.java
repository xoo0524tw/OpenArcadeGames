package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddonRepositoryAllCommand extends AddonRepositoryListCommand {
   public AddonRepositoryAllCommand(DefaultAddonManager var1) {
      super(var1);
   }

   public ArgumentSet getArguments() {
      return BaseCommandExecutor.a;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.a(var1, this.a.getAddonRepository().a().values(), 1);
   }
}
