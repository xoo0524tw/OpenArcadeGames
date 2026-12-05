package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class StartGameCommand implements CommandExecutor {
   private final AbstractGameManager manager;
   private final ArgumentSet arguments;

   public StartGameCommand(AbstractGameManager manager2) {
      this.manager = manager2;
      this.arguments = new DefaultArgumentSet(new Argument[]{new CollectionArgument("id", null, manager2.getSessions().getGames().keySet())});
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin") || sender.hasPermission(this.manager.getId() + ".moderator");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      ((AbstractGame)this.manager.getSessions().getGames().get(text2)).handleStartCommand(sender);
   }
}
