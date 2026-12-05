package ro.fr33styler.arcade.engine.spectator.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.PlayerArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class SpectatePlayerCommand implements CommandExecutor {
   private final DefaultEngine engine;
   private final ArgumentSet arguments = new DefaultArgumentSet(new Argument[]{new PlayerArgument()});

   public SpectatePlayerCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getNamespace() + ".spectate.player");
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   private void spectateSession(Player player, Session session) {
      DefaultUser defaultUser = (DefaultUser)this.engine.getUsers().c(player);
      if (defaultUser != null) {
         if (session == null) {
            defaultUser.sendMessage("§cThe player is not in game!");
         } else {
            Result result = session.canSpectate(defaultUser);
            if (result.successful()) {
               session.addSpectator(defaultUser);
            } else {
               defaultUser.sendMessage(result.errorMessage());
            }
         }
      }
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];

      for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
         for (Session session : abstractGameManager.getSessions().getSessions().values()) {
            if (session.getStatus().playersNames().contains(text2)) {
               this.spectateSession((Player)sender, session);
               return;
            }
         }
      }

      sender.sendMessage("§cThe player is not in game!");
   }
}
