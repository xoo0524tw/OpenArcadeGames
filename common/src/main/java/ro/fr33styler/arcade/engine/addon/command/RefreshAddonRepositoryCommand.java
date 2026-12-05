package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;

import org.bukkit.command.CommandSender;

public class RefreshAddonRepositoryCommand extends BaseCommandExecutor {
   private final DefaultAddonManager manager;

   public RefreshAddonRepositoryCommand(DefaultAddonManager manager2) {
      this.manager = manager2;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getEngine().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      this.manager.getAddonRepository().refresh(sender);
      sender.sendMessage("§aThe repository has been refreshed!");
   }
}
