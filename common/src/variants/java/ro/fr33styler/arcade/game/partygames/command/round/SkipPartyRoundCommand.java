package ro.fr33styler.arcade.game.partygames.command.round;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;

import org.bukkit.command.CommandSender;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class SkipPartyRoundCommand implements CommandExecutor {
   private final PartyGamesManager a;
   private final ArgumentSet b;

   public SkipPartyRoundCommand(PartyGamesManager var1) {
      this.a = var1;
      this.b = new DefaultArgumentSet(new Argument[]{new CollectionArgument("id", null, var1.getSessions().d().keySet())});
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
         if (var6.getPhase() == var6.getPhaseLifecycle().getPlaying()) {
            var6.F();
         } else {
            var1.sendMessage("§cThe game must be started!");
         }
      }
   }
}
