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
   private final InternalPartyManager a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyKickCommand(InternalPartyManager var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = (Player)var1;
      InternalParty var6 = this.a.getParty(var5.getUniqueId());
      if (var6 == null) {
         var1.sendMessage(this.a.a().G());
      } else {
         UUID var7 = null;

         for (Entry var9 : var6.c().entrySet()) {
            if (((String)var9.getValue()).equalsIgnoreCase(var3[var4])) {
               var7 = (UUID)var9.getKey();
               break;
            }
         }

         if (var7 == null) {
            var1.sendMessage(this.a.a().F());
         } else if (!var6.getLeader().equals(var5.getUniqueId())) {
            var1.sendMessage(this.a.a().H());
         } else if (var6.getLeader().equals(var7)) {
            var1.sendMessage(this.a.a().I());
         } else {
            this.a.b(var7);
            var6.getMembers().remove(var7);
            var1.sendMessage(this.a.a().N());
            Player var10 = Bukkit.getPlayer(var7);
            if (var10 == null) {
               return;
            }

            var10.sendMessage(this.a.a().O());
         }
      }
   }
}
