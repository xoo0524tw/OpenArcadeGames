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
   private final PartyGamesManager a;
   private final ArgumentSet arguments;

   public SkipPartyRoundCommand(PartyGamesManager partyGamesManager) {
      this.a = partyGamesManager;
      this.arguments = new DefaultArgumentSet(new Argument[]{new CollectionArgument("id", null, partyGamesManager.getSessions().d().keySet())});
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.a.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      if (!this.a.getSessions().a(text2)) {
         sender.sendMessage("§cNo game found under this id!");
      } else {
         PartyGamesGame partyGamesGame = (PartyGamesGame)this.a.getSessions().d().get(text2);
         if (partyGamesGame.getPhase() == partyGamesGame.getPhaseLifecycle().getPlaying()) {
            partyGamesGame.clearStandings();
         } else {
            sender.sendMessage("§cThe game must be started!");
         }
      }
   }
}
