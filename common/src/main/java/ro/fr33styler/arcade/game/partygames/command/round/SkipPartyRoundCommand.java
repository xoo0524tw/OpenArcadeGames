package ro.fr33styler.arcade.game.partygames.command.round;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class SkipPartyRoundCommand implements CommandExecutor {
   private final PartyGamesManager manager;
   private final ArgumentSet arguments;

   public SkipPartyRoundCommand(PartyGamesManager partyGamesManager) {
      this.manager = partyGamesManager;
      this.arguments = new DefaultArgumentSet(new Argument[]{new CollectionArgument("id", null, partyGamesManager.getSessions().getGames().keySet())});
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      if (!this.manager.getSessions().hasGame(text2)) {
         sender.sendMessage("§cNo game found under this id!");
      } else {
         PartyGamesGame partyGamesGame = (PartyGamesGame)this.manager.getSessions().getGames().get(text2);
         if (partyGamesGame.getPhase() == partyGamesGame.getPhaseLifecycle().getPlaying()) {
            partyGamesGame.clearStandings();
         } else {
            sender.sendMessage("§cThe game must be started!");
         }
      }
   }
}
