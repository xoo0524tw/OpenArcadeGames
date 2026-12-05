package ro.fr33styler.arcade.game.partygames.command.round;

import ro.fr33styler.arcade.engine.command.argument.ArrayArgument;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class RemovePartyRoundCommand implements CommandExecutor {
   private final PartyGamesManager a;
   private final ArgumentSet arguments;

   public RemovePartyRoundCommand(PartyGamesManager partyGamesManager) {
      this.a = partyGamesManager;
      this.arguments = new DefaultArgumentSet(
         new Argument[]{new CollectionArgument("id", null, partyGamesManager.getSessions().d().keySet()), new ArrayArgument("party_game", null, PartyRoundType.b())}
      );
   }

   public boolean isPlayerOnly() {
      return true;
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
         PartyRoundType partyRoundType = PartyRoundType.a(texts[index + 1]);
         if (partyRoundType != null) {
            for (PartyRound partyRound : partyGamesGame.getRoundQueue()) {
               if (partyRound.b().getPartyRoundType() == partyRoundType) {
                  partyGamesGame.getRoundQueue().remove(partyRound);
                  partyGamesGame.getMap().a(partyRoundType);
                  partyGamesGame.getManager().getStorage().getStorage().a(partyGamesGame.getMap());
                  sender.sendMessage("§aParty game has been removed!");
                  return;
               }
            }
         }

         sender.sendMessage("§cParty game not found!");
      }
   }
}
