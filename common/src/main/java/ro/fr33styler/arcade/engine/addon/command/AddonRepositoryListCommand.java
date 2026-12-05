package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.addon.repository.AddonRepositoryEntry;

import java.util.Collection;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;

public abstract class AddonRepositoryListCommand implements CommandExecutor {
   protected final DefaultAddonManager manager;

   public AddonRepositoryListCommand(DefaultAddonManager manager2) {
      this.manager = manager2;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getEngine().getPlugin().getName() + ".admin");
   }

   protected void sendPage(CommandSender sender, Collection<AddonRepositoryEntry> collection, int index) {
      int index2 = (index - 1) * 7;
      if (index >= 1 && index2 <= collection.size()) {
         sender.sendMessage("§8[§cAddon Repository§8] §7- §dList.");
         int index3 = 0;
         int index4 = Math.min(index2 + 7, collection.size());

         for (AddonRepositoryEntry addonRepositoryEntry : collection) {
            if (index3 >= index2) {
               sender.sendMessage(" - " + addonRepositoryEntry.getName() + " §aby §f" + addonRepositoryEntry.getAuthor() + " §aversion §f" + addonRepositoryEntry.getVersion());
            }

            if (++index3 >= index4) {
               break;
            }
         }

         int index5 = Math.max(1, (collection.size() + 7 - 1) / 7);
         if (index5 > 1) {
            sender.sendMessage("§3Page " + index + " out of " + index5);
         }
      } else {
         sender.sendMessage("§cThe page doesn't exists!");
      }
   }
}
