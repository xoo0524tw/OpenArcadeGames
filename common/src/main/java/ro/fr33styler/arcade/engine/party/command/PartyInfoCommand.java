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
   private final InternalPartyManager manager;

   public PartyInfoCommand(InternalPartyManager manager2) {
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
         Context context = Contexts.ofVariables((VariableProvider) text2 -> {
            return switch (text2) {
               case "owner" -> (String)internalParty.getMap().get(internalParty.getLeader());
               case "amount" -> String.valueOf(internalParty.getMembers().size());
               case "members" -> String.join(", ", internalParty.getMap().values());
               default -> null;
            };
         });

         for (Text text3 : this.manager.getMessages().getPartyInfo()) {
            sender.sendMessage(text3.render(context));
         }
      }
   }
}
