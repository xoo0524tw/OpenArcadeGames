package ro.fr33styler.arcade.game.miniwalls.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsManager;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.setup.MiniWallsSetup;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class MiniWallsCreateCommand implements CommandExecutor {
   private final MiniWallsManager manager;
   private final ArgumentSet arguments = new DefaultArgumentSet(
      new Argument[]{
         new StringArgument("id"),
         new NumericArgument("minimum_players"),
         new NumericArgument("maximum_players"),
         new CollectionArgument("format", null, SetupTarget.getTargetNames())
      }
   );

   public MiniWallsCreateCommand(MiniWallsManager miniWallsManager) {
      this.manager = miniWallsManager;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      if (sender instanceof Player var6) {
         if (this.manager.getSessions().hasGame(text2)) {
            sender.sendMessage("§cThere is already a game using this id!");
         } else {
            DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().c(var6);
            if (defaultUser == null) {
               return;
            }

            if (defaultUser.isInSetup()) {
               sender.sendMessage("§cYou have a setup already!");
            } else {
               int index2 = Integer.parseInt(texts[index + 1]);
               int index3 = Integer.parseInt(texts[index + 2]);
               SetupTarget setupTarget = SetupTarget.fromName(texts[index + 3]);
               MiniWallsMap miniWallsMap = new MiniWallsMap();
               if (index2 < 2 || index2 > index3) {
                  defaultUser.sendMessage("§cThe minimum of players must be between 2 and " + index3);
                  return;
               }

               miniWallsMap.setMinimumPlayers(index2);
               if (index3 % 4 != 0) {
                  defaultUser.sendMessage("§cThe maximum of players must divide equally into 4 teams");
                  return;
               }

               if (!this.manager.hasWorldProvider() && setupTarget == SetupTarget.TEMPLATE) {
                  defaultUser.sendMessage("§cYou cannot create templates at this time because Slime World plugin is missing!");
                  return;
               }

               miniWallsMap.setId(text2);
               miniWallsMap.setMaximumPlayers(index3);
               defaultUser.setArenaSetup(new MiniWallsSetup(defaultUser, miniWallsMap, this.manager, setupTarget));
            }
         }
      } else {
         sender.sendMessage("§cOnly players can execute this!");
      }
   }
}
