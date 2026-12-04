package ro.fr33styler.arcade.engine.party.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.PlayerArgument;
import ro.fr33styler.arcade.engine.party.internal.InternalParty;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;
import ro.fr33styler.arcade.engine.party.invitation.PartyInvitation;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyInviteCommand implements CommandExecutor {
   private final InternalPartyManager a;
   private final ArgumentSet b = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyInviteCommand(InternalPartyManager var1) {
      this.a = var1;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.b;
   }

   private TextComponent a(String var1) {
      TextComponent var2 = new TextComponent("[Accept]");
      var2.setColor(ChatColor.GREEN);
      var2.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/party accept " + var1));
      TextComponent var3 = new TextComponent("[Deny]");
      var3.setColor(ChatColor.RED);
      var3.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/party deny " + var1));
      TextComponent var4 = new TextComponent();
      var4.addExtra("        ");
      var4.addExtra(var2);
      var4.addExtra("        ");
      var4.addExtra(var3);
      return var4;
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      Player var5 = Bukkit.getPlayer(var3[var4]);
      if (var5 != null) {
         if (var5 == var1) {
            var1.sendMessage(this.a.a().S());
         } else if (this.a.getParty(var5.getUniqueId()) != null) {
            var1.sendMessage(this.a.a().E());
         } else {
            Player var6 = (Player)var1;
            InternalParty var7 = this.a.getParty(var6.getUniqueId());
            if (var7 == null) {
               var7 = new InternalParty(var6.getUniqueId(), this.a.b().c());
               this.a.a(var6.getUniqueId(), var6.getName(), var7);
            }

            if (!var7.getLeader().equals(var6.getUniqueId())) {
               var1.sendMessage(this.a.a().H());
            } else {
               var7.d().add(new PartyInvitation(var5.getUniqueId()));
               Context var8 = Contexts.a((VariableProvider) var1x -> var1x.equals("player") ? var5.getName() : null);
               var1.sendMessage(this.a.a().P().a(var8));
               Context var9 = Contexts.a((VariableProvider) var1x -> var1x.equals("player") ? var6.getName() : null);
               var5.sendMessage(this.a.a().Q().a(var9));
               var5.spigot().sendMessage(this.a(var6.getName()));
            }
         }
      }
   }
}
