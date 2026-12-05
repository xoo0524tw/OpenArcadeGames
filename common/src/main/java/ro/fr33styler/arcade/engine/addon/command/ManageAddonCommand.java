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
   private final ArgumentSet arguments;
   private final DefaultAddonManager manager;

   public ManageAddonCommand(DefaultAddonManager manager2) {
      this.manager = manager2;
      this.arguments = new DefaultArgumentSet(new Argument[]{new SuggestedArgument("name", consumer -> {
         for (Addon addon : manager2.getAddons()) {
            consumer.accept(addon.getDescription().getId());
         }
      })});
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getEngine().getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      Addon addon = this.manager.getAddon(text2);
      if (addon == null) {
         sender.sendMessage("§cThere is no addon with such name!");
      } else {
         this.manager.unloadAddon(addon);
         File file = addon.getFile();
         if (file != null) {
            file.delete();
         }

         sender.sendMessage("§aThe addon has been deleted!");
      }
   }
}
