package ro.fr33styler.arcade.engine.party.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.PlayerArgument;
import ro.fr33styler.arcade.engine.party.internal.InternalParty;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;

import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class PartyKickCommand implements CommandExecutor {
   private final InternalPartyManager manager;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyKickCommand(InternalPartyManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      InternalParty internalParty = this.manager.getParty(player.getUniqueId());
      if (internalParty == null) {
         sender.sendMessage(this.manager.getMessages().getPartyNotInAParty());
      } else {
         UUID uuid = null;

         for (Entry entry : internalParty.getMap().entrySet()) {
            if (((String)entry.getValue()).equalsIgnoreCase(texts[index])) {
               uuid = (UUID)entry.getKey();
               break;
            }
         }

         if (uuid == null) {
            sender.sendMessage(this.manager.getMessages().getPartyNotInYourParty());
         } else if (!internalParty.getLeader().equals(player.getUniqueId())) {
            sender.sendMessage(this.manager.getMessages().getPartyNotALeader());
         } else if (internalParty.getLeader().equals(uuid)) {
            sender.sendMessage(this.manager.getMessages().getPartyKickLeaderDenied());
         } else {
            this.manager.removeMember(uuid);
            internalParty.getMembers().remove(uuid);
            sender.sendMessage(this.manager.getMessages().getPartyKickByYou());
            Player player2 = Bukkit.getPlayer(uuid);
            if (player2 == null) {
               return;
            }

            player2.sendMessage(this.manager.getMessages().getPartyKickReceived());
         }
      }
   }
}
