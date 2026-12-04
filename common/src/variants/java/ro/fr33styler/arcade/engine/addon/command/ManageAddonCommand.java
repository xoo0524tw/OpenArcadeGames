package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.SuggestedArgument;

import java.io.File;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.addon.Addon;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class ManageAddonCommand implements CommandExecutor {
   private final ArgumentSet a;
   private final DefaultAddonManager b;

   public ManageAddonCommand(DefaultAddonManager var1) {
      this.b = var1;
      this.a = new DefaultArgumentSet(new Argument[]{new SuggestedArgument("name", var1x -> {
         for (Addon var3 : var1.getAddons()) {
            var1x.accept(var3.getDescription().getId());
         }
      })});
   }

   public ArgumentSet getArguments() {
      return this.a;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.a().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];
      Addon var6 = this.b.getAddon(var5);
      if (var6 == null) {
         var1.sendMessage("§cThere is no addon with such name!");
      } else {
         this.b.a(var6);
         File var7 = var6.getFile();
         if (var7 != null) {
            var7.delete();
         }

         var1.sendMessage("§aThe addon has been deleted!");
      }
   }
}
