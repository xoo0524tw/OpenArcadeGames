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
   private final InternalPartyManager manager;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public PartyInviteCommand(InternalPartyManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   private TextComponent createInviteComponent(String text) {
      TextComponent textComponent = new TextComponent("[Accept]");
      textComponent.setColor(ChatColor.GREEN);
      textComponent.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/party accept " + text));
      TextComponent textComponent2 = new TextComponent("[Deny]");
      textComponent2.setColor(ChatColor.RED);
      textComponent2.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/party deny " + text));
      TextComponent textComponent3 = new TextComponent("        ");
      textComponent3.addExtra(textComponent);
      textComponent3.addExtra("        ");
      textComponent3.addExtra(textComponent2);
      return textComponent3;
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = Bukkit.getPlayer(texts[index]);
      if (player != null) {
         if (player == sender) {
            sender.sendMessage(this.manager.getMessages().getPartyInvitationYourself());
         } else if (this.manager.getParty(player.getUniqueId()) != null) {
            sender.sendMessage(this.manager.getMessages().getPartyAlreadyInAParty());
         } else {
            Player player2 = (Player)sender;
            InternalParty internalParty = this.manager.getParty(player2.getUniqueId());
            if (internalParty == null) {
               internalParty = new InternalParty(player2.getUniqueId(), this.manager.getSettings().getPurgeOfflinePartiesInSeconds());
               this.manager.registerMember(player2.getUniqueId(), player2.getName(), internalParty);
            }

            if (!internalParty.getLeader().equals(player2.getUniqueId())) {
               sender.sendMessage(this.manager.getMessages().getPartyNotALeader());
            } else {
               internalParty.getList().add(new PartyInvitation(player.getUniqueId()));
               Context context = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("player") ? player.getName() : null);
               sender.sendMessage(this.manager.getMessages().getPartyInvitedSent().render(context));
               Context context2 = Contexts.ofVariables((VariableProvider) text3 -> text3.equals("player") ? player2.getName() : null);
               player.sendMessage(this.manager.getMessages().getPartyInvitedReceived().render(context2));
               player.spigot().sendMessage(this.createInviteComponent(player2.getName()));
            }
         }
      }
   }
}
