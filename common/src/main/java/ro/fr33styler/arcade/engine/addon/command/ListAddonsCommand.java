package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import org.bukkit.command.CommandSender;

public class ListAddonsCommand extends BaseCommandExecutor {
   private final DefaultAddonManager manager;

   public ListAddonsCommand(DefaultAddonManager manager2) {
      this.manager = manager2;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getEngine().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      List<ro.fr33styler.arcade.api.engine.addon.Addon> list = this.manager.getAddons();
      String text2 = Strings.join(", ", list, addon -> addon.getDescription().getId());
      sender.sendMessage("§aAddons(§f" + list.size() + "§a): §f" + text2);
   }
}
