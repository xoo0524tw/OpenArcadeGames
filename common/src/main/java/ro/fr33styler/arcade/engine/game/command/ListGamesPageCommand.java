package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class ListGamesPageCommand extends ListGamesCommand {
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new NumericArgument("page")});

   public ListGamesPageCommand(AbstractGameManager abstractGameManager) {
      super(abstractGameManager);
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin") || sender.hasPermission(this.manager.getId() + ".moderator");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      int index2 = Integer.parseInt(texts[index]);
      this.sendList(sender, text, index2);
   }
}
