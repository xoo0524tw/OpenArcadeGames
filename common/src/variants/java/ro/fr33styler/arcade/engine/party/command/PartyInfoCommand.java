package ro.fr33styler.arcade.engine.party.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.party.internal.InternalParty;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyInfoCommand extends BaseCommandExecutor {
   private final InternalPartyManager b;

   public PartyInfoCommand(InternalPartyManager var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      InternalParty var6 = this.b.getParty(var5.getUniqueId());
      if (var6 == null) {
         var1.sendMessage(this.b.a().G());
      } else {
         Context var7 = Contexts.a((VariableProvider) var1x -> {
            return switch (var1x) {
               case "owner" -> (String)var6.c().get(var6.getLeader());
               case "amount" -> String.valueOf(var6.getMembers().size());
               case "members" -> String.join(", ", var6.c().values());
               default -> null;
            };
         });

         for (Text var9 : this.b.a().X()) {
            var1.sendMessage(var9.a(var7));
         }
      }
   }
}
