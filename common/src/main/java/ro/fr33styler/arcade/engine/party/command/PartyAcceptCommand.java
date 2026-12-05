package ro.fr33styler.arcade.engine.party.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.PlayerArgument;
import ro.fr33styler.arcade.engine.party.internal.InternalParty;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;
import ro.fr33styler.arcade.engine.party.invitation.PartyInvitation;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyAcceptCommand implements CommandExecutor {
   private final InternalPartyManager manager;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyAcceptCommand(InternalPartyManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = Bukkit.getPlayer(texts[index]);
      if (player != null) {
         InternalParty internalParty = this.manager.getParty(player.getUniqueId());
         if (internalParty != null && internalParty.getLeader().equals(player.getUniqueId())) {
            Player player2 = (Player)sender;

            for (PartyInvitation partyInvitation : internalParty.getList()) {
               if (partyInvitation.getTarget().equals(player2.getUniqueId())) {
                  internalParty.getList().remove(partyInvitation);
                  internalParty.getMembers().add(player2.getUniqueId());
                  this.manager.registerMember(player2.getUniqueId(), player2.getName(), internalParty);
                  sender.sendMessage(this.manager.getMessages().getPartyInvitationAccepted());
                  Context context = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("player") ? player2.getName() : null);
                  internalParty.forEachOnline(player3 -> player3.sendMessage(this.manager.getMessages().getPartyInvitationAcceptedByPlayer().render(context)));
                  return;
               }
            }

            sender.sendMessage(this.manager.getMessages().getPartyInvitationNotFound());
         } else {
            sender.sendMessage(this.manager.getMessages().getPartyNotAvailable());
         }
      }
   }
}
