package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.addon.repository.AddonRepositoryEntry;

import java.util.Collection;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;

public abstract class AddonRepositoryListCommand implements CommandExecutor {
   protected final DefaultAddonManager a;

   public AddonRepositoryListCommand(DefaultAddonManager var1) {
      this.a = var1;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.a().getPlugin().getName() + ".admin");
   }

   protected void a(CommandSender var1, Collection<AddonRepositoryEntry> var2, int var3) {
      int var4 = (var3 - 1) * 7;
      if (var3 >= 1 && var4 <= var2.size()) {
         var1.sendMessage("§8[§cAddon Repository§8] §7- §dList.");
         int var5 = 0;
         int var6 = Math.min(var4 + 7, var2.size());

         for (AddonRepositoryEntry var8 : var2) {
            if (var5 >= var4) {
               var1.sendMessage(" - " + var8.a() + " §aby §f" + var8.b() + " §aversion §f" + var8.c());
            }

            if (++var5 >= var6) {
               break;
            }
         }

         int var9 = Math.max(1, (var2.size() + 7 - 1) / 7);
         if (var9 > 1) {
            var1.sendMessage("§3Page " + var3 + " out of " + var9);
         }
      } else {
         var1.sendMessage("§cThe page doesn't exists!");
      }
   }
}
