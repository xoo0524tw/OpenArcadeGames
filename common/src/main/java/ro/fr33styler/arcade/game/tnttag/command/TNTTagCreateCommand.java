package ro.fr33styler.arcade.game.tnttag.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.map.TNTTagMap;
import ro.fr33styler.arcade.game.tnttag.setup.TNTTagSetup;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class TNTTagCreateCommand implements CommandExecutor {
   private final TNTTagManager a;
   private final ArgumentSet arguments = new DefaultArgumentSet(
      new Argument[]{
         new StringArgument("id"),
         new NumericArgument("minimum_players"),
         new NumericArgument("maximum_players"),
         new CollectionArgument("format", null, SetupTarget.a())
      }
   );

   public TNTTagCreateCommand(TNTTagManager tNTTagManager) {
      this.a = tNTTagManager;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.a.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      if (sender instanceof Player var6) {
         if (this.a.getSessions().a(text2)) {
            sender.sendMessage("§cThere is already a game using this id!");
         } else {
            DefaultUser defaultUser = (DefaultUser)this.a.getEngine().getUsers().c(var6);
            if (defaultUser == null) {
               return;
            }

            if (defaultUser.g()) {
               sender.sendMessage("§cYou have a setup already!");
            } else {
               int index2 = Integer.parseInt(texts[index + 1]);
               int index3 = Integer.parseInt(texts[index + 2]);
               SetupTarget setupTarget = SetupTarget.a(texts[index + 3]);
               TNTTagMap tNTTagMap = new TNTTagMap();
               if (index2 < 2 || index2 > index3) {
                  defaultUser.sendMessage("§cThe minimum of players must be between 2 and " + index3);
                  return;
               }

               tNTTagMap.setMinimumPlayers(index2);
               if (!this.a.hasWorldProvider() && setupTarget == SetupTarget.TEMPLATE) {
                  defaultUser.sendMessage("§cYou cannot create templates at this time because Slime World plugin is missing!");
                  return;
               }

               tNTTagMap.setId(text2);
               tNTTagMap.setMaximumPlayers(index3);
               defaultUser.a(new TNTTagSetup(defaultUser, tNTTagMap, this.a, setupTarget));
            }
         }
      } else {
         sender.sendMessage("§cOnly players can execute this!");
      }
   }
}
