package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import org.bukkit.command.CommandSender;

public class ListAddonsCommand extends BaseCommandExecutor {
   private final DefaultAddonManager b;

   public ListAddonsCommand(DefaultAddonManager var1) {
      this.b = var1;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.a().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      List<ro.fr33styler.arcade.api.engine.addon.Addon> var5 = this.b.getAddons();
      String var6 = Strings.a(", ", var5, var0 -> var0.getDescription().getId());
      var1.sendMessage("§aAddons(§f" + var5.size() + "§a): §f" + var6);
   }
}
