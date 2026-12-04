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
   private final ArgumentSet b;

   public RemovePartyRoundCommand(PartyGamesManager var1) {
      this.a = var1;
      this.b = new DefaultArgumentSet(
         new Argument[]{new CollectionArgument("id", null, var1.getSessions().d().keySet()), new ArrayArgument("party_game", null, PartyRoundType.b())}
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
      if (!this.a.getSessions().a(var5)) {
         var1.sendMessage("§cNo game found under this id!");
      } else {
         PartyGamesGame var6 = (PartyGamesGame)this.a.getSessions().d().get(var5);
         PartyRoundType var7 = PartyRoundType.a(var3[var4 + 1]);
         if (var7 != null) {
            for (PartyRound var9 : var6.x()) {
               if (var9.b().a() == var7) {
                  var6.x().remove(var9);
                  var6.getMap().a(var7);
                  var6.getManager().BAsBombLobbersStorage().a().a(var6.getMap());
                  var1.sendMessage("§aParty game has been removed!");
                  return;
               }
            }
         }

         var1.sendMessage("§cParty game not found!");
      }
   }
}
