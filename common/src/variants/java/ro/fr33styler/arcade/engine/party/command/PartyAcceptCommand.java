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
   private final InternalPartyManager a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyAcceptCommand(InternalPartyManager var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = Bukkit.getPlayer(var3[var4]);
      if (var5 != null) {
         InternalParty var6 = this.a.getParty(var5.getUniqueId());
         if (var6 != null && var6.getLeader().equals(var5.getUniqueId())) {
            Player var7 = (Player)var1;

            for (PartyInvitation var9 : var6.d()) {
               if (var9.a().equals(var7.getUniqueId())) {
                  var6.d().remove(var9);
                  var6.getMembers().add(var7.getUniqueId());
                  this.a.a(var7.getUniqueId(), var7.getName(), var6);
                  var1.sendMessage(this.a.a().T());
                  Context var10 = Contexts.a((VariableProvider) var1x -> var1x.equals("player") ? var7.getName() : null);
                  var6.forEachOnline(var2x -> var2x.sendMessage(this.a.a().U().a(var10)));
                  return;
               }
            }

            var1.sendMessage(this.a.a().R());
         } else {
            var1.sendMessage(this.a.a().D());
         }
      }
   }
}
