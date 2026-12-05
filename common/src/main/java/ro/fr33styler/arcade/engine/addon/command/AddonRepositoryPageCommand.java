package ro.fr33styler.arcade.engine.addon.command;

import ro.fr33styler.arcade.engine.addon.DefaultAddonManager;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddonRepositoryPageCommand extends AddonRepositoryListCommand {
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new StringArgument("page")});

   public AddonRepositoryPageCommand(DefaultAddonManager defaultAddonManager) {
      super(defaultAddonManager);
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      try {
         int index2 = Integer.parseInt(texts[index]);
         this.sendPage(sender, this.manager.getAddonRepository().getAddonRepository().values(), index2);
      } catch (NumberFormatException ex) {
         sender.sendMessage("§cThe page must be a number!");
      }
   }
}
