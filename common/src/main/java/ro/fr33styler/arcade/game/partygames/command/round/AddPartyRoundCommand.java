package ro.fr33styler.arcade.game.partygames.command.round;

import ro.fr33styler.arcade.engine.command.argument.ArrayArgument;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddPartyRoundCommand implements CommandExecutor {
   private final PartyGamesManager manager;
   private final ArgumentSet arguments;

   public AddPartyRoundCommand(PartyGamesManager partyGamesManager) {
      this.manager = partyGamesManager;
      this.arguments = new DefaultArgumentSet(
         new Argument[]{
            new CollectionArgument("id", null, partyGamesManager.getSessions().getGames().keySet()),
            new ArrayArgument("party_game", null, PartyRoundType.getIds()),
            new CollectionArgument("format", null, SetupTarget.getTargetNames())
         }
      );
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      PartyRoundType partyRoundType = PartyRoundType.byId(texts[index + 1]);
      SetupTarget setupTarget = SetupTarget.fromName(texts[index + 2]);
      if (setupTarget == SetupTarget.MAP && !this.manager.getSessions().hasGame(text2)) {
         sender.sendMessage("§cNo game found under this id!");
      } else if (setupTarget == SetupTarget.TEMPLATE && !this.manager.getSessions().hasTemplate(text2)) {
         sender.sendMessage("§cNo template found under this id!");
      } else {
         DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a((Entity)sender);
         if (defaultUser == null) {
            return;
         }

         if (defaultUser.isInSetup()) {
            sender.sendMessage("§cYou have a setup already!");
         } else {
            PartyGamesMap partyGamesMap = setupTarget == SetupTarget.MAP
               ? ((PartyGamesGame)this.manager.getSessions().getGame(text2)).getMap()
               : (PartyGamesMap)this.manager.getSessions().getTemplate(text2).getMap();
            if (partyRoundType == null) {
               sender.sendMessage("§cInvalid party game!");
            } else if (partyRoundType.getRoundMap(partyGamesMap) != null) {
               sender.sendMessage("§cParty game already set!");
            } else {
               defaultUser.setArenaSetup(partyRoundType.createSetup(defaultUser, this.manager, partyGamesMap, setupTarget));
            }
         }
      }
   }
}
