package ro.fr33styler.arcade.game.blockparty.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;
import ro.fr33styler.arcade.game.blockparty.setup.BlockPartySetup;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class BlockPartyCreateCommand implements CommandExecutor {
   private final BlockPartyManager a;
   private final ArgumentSet b = new DefaultArgumentSet(
      new Argument[]{
         new StringArgument("id"),
         new NumericArgument("minimum_players"),
         new NumericArgument("maximum_players"),
         new CollectionArgument("format", null, SetupTarget.a())
      }
   );

   public BlockPartyCreateCommand(BlockPartyManager var1) {
      this.a = var1;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];
      if (var1 instanceof Player var6) {
         if (this.a.getSessions().a(var5)) {
            var1.sendMessage("§cThere is already a game using this id!");
         } else {
            DefaultUser var7 = (DefaultUser)this.a.d().getUsers().c(var6);
            if (var7 == null) {
               return;
            }

            if (var7.g()) {
               var1.sendMessage("§cYou have a setup already!");
            } else {
               int var8 = Integer.parseInt(var3[var4 + 1]);
               int var9 = Integer.parseInt(var3[var4 + 2]);
               SetupTarget var10 = SetupTarget.a(var3[var4 + 3]);
               BlockPartyMap var11 = new BlockPartyMap();
               if (var8 < 2 || var8 > var9) {
                  var7.sendMessage("§cThe minimum of players must be between 2 and " + var9);
                  return;
               }

               var11.a(var8);
               if (!this.a.g() && var10 == SetupTarget.TEMPLATE) {
                  var7.sendMessage("§cYou cannot create templates at this time because Slime World plugin is missing!");
                  return;
               }

               var11.a(var5);
               var11.b(var9);
               var7.a(new BlockPartySetup(var7, var11, this.a, var10));
            }
         }
      } else {
         var1.sendMessage("§cOnly players can execute this!");
      }
   }
}
