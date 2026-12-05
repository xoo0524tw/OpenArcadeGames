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
   private final InternalPartyManager manager;

   public PartyLeaveCommand(InternalPartyManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      InternalParty internalParty = this.manager.getParty(player.getUniqueId());
      if (internalParty == null) {
         sender.sendMessage(this.manager.getMessages().getPartyNotInAParty());
      } else {
         this.manager.removeMember(player.getUniqueId());
         if (internalParty.getLeader().equals(player.getUniqueId())) {
            internalParty.forEachOnline(player2 -> player2.sendMessage(this.manager.getMessages().getPartyDisbanded()));

            for (UUID uuid : internalParty.getMembers()) {
               this.manager.removeMember(uuid);
            }
         } else {
            internalParty.getMembers().remove(player.getUniqueId());
            Context context = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("player") ? player.getName() : null);
            internalParty.forEachOnline(player3 -> player3.sendMessage(this.manager.getMessages().getPartyPlayerLeft().render(context)));
            sender.sendMessage(this.manager.getMessages().getPartyLeft());
         }
      }
   }
}
