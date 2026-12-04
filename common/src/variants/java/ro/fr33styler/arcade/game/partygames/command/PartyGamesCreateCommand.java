package ro.fr33styler.arcade.game.partygames.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.NumericArgument;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.setup.PartyGamesSetup;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class PartyGamesCreateCommand implements CommandExecutor {
   private final PartyGamesManager a;
   private final ArgumentSet b = new DefaultArgumentSet(
      new Argument[]{
         new StringArgument("id"),
         new NumericArgument("minimum_players"),
         new NumericArgument("maximum_players"),
         new CollectionArgument("format", null, SetupTarget.a())
      }
   );

   public PartyGamesCreateCommand(PartyGamesManager var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.a.getId() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      String var5 = var3[var4];
      if (this.a.getSessions().a(var5)) {
         var1.sendMessage("§cThere is already a game using this id!");
      } else {
         DefaultUser var6 = (DefaultUser)this.a.d().getUsers().a((Entity)var1);
         if (var6 == null) {
            return;
         }

         if (var6.g()) {
            var1.sendMessage("§cYou have a setup already!");
         } else {
            int var7 = Integer.parseInt(var3[var4 + 1]);
            int var8 = Integer.parseInt(var3[var4 + 2]);
            SetupTarget var9 = SetupTarget.a(var3[var4 + 3]);
            PartyGamesMap var10 = new PartyGamesMap();
            if (var8 > 16) {
               var6.sendMessage("§cThe maximum must be less than 16!");
               return;
            }

            if (var7 < 2 || var7 > var8) {
               var6.sendMessage("§cThe minimum of players must be between 2 and " + var8);
               return;
            }

            var10.a(var7);
            if (!this.a.g() && var9 == SetupTarget.TEMPLATE) {
               var6.sendMessage("§cYou cannot create templates at this time because Slime World plugin is missing!");
               return;
            }

            var10.a(var5);
            var10.b(var8);
            var6.a(new PartyGamesSetup(var6, var10, this.a, var9));
         }
      }
   }
}
