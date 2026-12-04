package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;

import org.bukkit.command.CommandSender;

public class RefreshAddonRepositoryCommand extends BaseCommandExecutor {
   private final DefaultAddonManager b;

   public RefreshAddonRepositoryCommand(DefaultAddonManager var1) {
      this.b = var1;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.a().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.b.getAddonRepository().refresh(var1);
      var1.sendMessage("§aThe repository has been refreshed!");
   }
}
