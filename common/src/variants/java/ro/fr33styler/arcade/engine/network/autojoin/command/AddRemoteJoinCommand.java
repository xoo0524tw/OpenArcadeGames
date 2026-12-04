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
   private final DefaultEngine a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new StringArgument("id"), new StringArgument("ip"), new NumericArgument("port")});

   public AddRemoteJoinCommand(DefaultEngine var1) {
      this.a = var1;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.b() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      if (this.a.i().b() instanceof RemoteJoinController var6) {
         if (var6.e() instanceof GameServerEndpoint var7) {
            String var10 = var3[var4];
            if (var7.a(var10)) {
               var1.sendMessage(ChatColor.RED + "The id is already used!");
            } else {
               RemoteAddress var9 = new RemoteAddress();
               var9.a(var3[var4 + 1]);
               var9.a(Integer.parseInt(var3[var4 + 2]));
               var7.a(var10, var9);
               var1.sendMessage(ChatColor.GREEN + "The hub has been added.");
            }
         } else {
            var1.sendMessage(ChatColor.RED + "Remote Auto Join must be set to Server type.");
         }
      } else {
         var1.sendMessage(ChatColor.RED + "Remote Auto Join not found.");
      }
   }
}
