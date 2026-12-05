package ro.fr33styler.arcade.game.prophunt.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.prophunt.PropHuntManager;
import ro.fr33styler.arcade.game.prophunt.map.PropHuntMap;
import ro.fr33styler.arcade.game.prophunt.setup.PropHuntSetup;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class PropHuntCreateCommand implements CommandExecutor {
   private final PropHuntManager manager;
   private final ArgumentSet arguments = new DefaultArgumentSet(
      new Argument[]{
         new StringArgument("id"),
         new NumericArgument("minimum_players"),
         new NumericArgument("maximum_players"),
         new CollectionArgument("format", null, SetupTarget.getTargetNames())
      }
   );

   public PropHuntCreateCommand(PropHuntManager propHuntManager) {
      this.manager = propHuntManager;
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
               PropHuntMap propHuntMap = new PropHuntMap();
               if (index2 < 2 || index2 > index3) {
                  defaultUser.sendMessage("§cThe minimum of players must be between 2 and " + index3);
                  return;
               }

               propHuntMap.setMinimumPlayers(index2);
               if (!this.manager.hasWorldProvider() && setupTarget == SetupTarget.TEMPLATE) {
                  defaultUser.sendMessage("§cYou cannot create templates at this time because Slime World plugin is missing!");
                  return;
               }

               propHuntMap.setId(text2);
               propHuntMap.setMaximumPlayers(index3);
               defaultUser.setArenaSetup(new PropHuntSetup(defaultUser, propHuntMap, this.manager, setupTarget));
            }
         }
      } else {
         sender.sendMessage("§cOnly players can execute this!");
      }
   }
}
