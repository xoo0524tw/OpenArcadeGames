package ro.fr33styler.arcade.engine.network.autojoin.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.config.RemoteAddress;
import ro.fr33styler.arcade.engine.network.gameserver.GameServerEndpoint;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddRemoteJoinCommand implements CommandExecutor {
   private final DefaultEngine engine;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new StringArgument("id"), new StringArgument("ip"), new NumericArgument("port")});

   public AddRemoteJoinCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getNamespace() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      if (this.engine.getNetworkManager().getNetworkFeature() instanceof RemoteJoinController var6) {
         if (var6.getNetworkEndpoint() instanceof GameServerEndpoint var7) {
            String text2 = texts[index];
            if (var7.hasHubServer(text2)) {
               sender.sendMessage(ChatColor.RED + "The id is already used!");
            } else {
               RemoteAddress remoteAddress = new RemoteAddress();
               remoteAddress.setHost(texts[index + 1]);
               remoteAddress.setPort(Integer.parseInt(texts[index + 2]));
               var7.addHubServer(text2, remoteAddress);
               sender.sendMessage(ChatColor.GREEN + "The hub has been added.");
            }
         } else {
            sender.sendMessage(ChatColor.RED + "Remote Auto Join must be set to Server type.");
         }
      } else {
         sender.sendMessage(ChatColor.RED + "Remote Auto Join not found.");
      }
   }
}
