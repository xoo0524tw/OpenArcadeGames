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
   private final PartyGamesManager a;
   private final ArgumentSet b;

   public AddPartyRoundCommand(PartyGamesManager var1) {
      this.a = var1;
      this.b = new DefaultArgumentSet(
         new Argument[]{
            new CollectionArgument("id", null, var1.getSessions().d().keySet()),
            new ArrayArgument("party_game", null, PartyRoundType.b()),
            new CollectionArgument("format", null, SetupTarget.a())
         }
      );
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
      PartyRoundType var6 = PartyRoundType.a(var3[var4 + 1]);
      SetupTarget var7 = SetupTarget.a(var3[var4 + 2]);
      if (var7 == SetupTarget.MAP && !this.a.getSessions().a(var5)) {
         var1.sendMessage("§cNo game found under this id!");
      } else if (var7 == SetupTarget.TEMPLATE && !this.a.getSessions().d(var5)) {
         var1.sendMessage("§cNo template found under this id!");
      } else {
         DefaultUser var8 = (DefaultUser)this.a.d().getUsers().a((Entity)var1);
         if (var8 == null) {
            return;
         }

         if (var8.g()) {
            var1.sendMessage("§cYou have a setup already!");
         } else {
            PartyGamesMap var9 = var7 == SetupTarget.MAP
               ? ((PartyGamesGame)this.a.getSessions().b(var5)).getMap()
               : (PartyGamesMap)this.a.getSessions().e(var5).b();
            if (var6 == null) {
               var1.sendMessage("§cInvalid party game!");
            } else if (var6.a(var9) != null) {
               var1.sendMessage("§cParty game already set!");
            } else {
               var8.a(var6.a(var8, this.a, var9, var7));
            }
         }
      }
   }
}
