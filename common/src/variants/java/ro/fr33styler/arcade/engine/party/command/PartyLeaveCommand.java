package ro.fr33styler.arcade.engine.party.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.party.internal.InternalParty;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;

import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyLeaveCommand extends BaseCommandExecutor {
   private final InternalPartyManager b;

   public PartyLeaveCommand(InternalPartyManager var1) {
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
         this.b.b(var5.getUniqueId());
         if (var6.getLeader().equals(var5.getUniqueId())) {
            var6.forEachOnline(var1x -> var1x.sendMessage(this.b.a().J()));

            for (UUID var8 : var6.getMembers()) {
               this.b.b(var8);
            }
         } else {
            var6.getMembers().remove(var5.getUniqueId());
            Context var9 = Contexts.a((VariableProvider) var1x -> var1x.equals("player") ? var5.getName() : null);
            var6.forEachOnline(var2x -> var2x.sendMessage(this.b.a().L().a(var9)));
            var1.sendMessage(this.b.a().K());
         }
      }
   }
}
