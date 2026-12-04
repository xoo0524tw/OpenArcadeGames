package ro.fr33styler.arcade.engine.game.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ReloadGameCommand extends BaseCommandExecutor {
   private final AbstractGameManager b;

   public ReloadGameCommand(AbstractGameManager var1) {
      this.b = var1;
   }

   public boolean hasPermission(CommandSender var1) {
      return var1.hasPermission(this.b.getId() + ".admin");
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      this.b.stop();
      this.b.start();
      Bukkit.getOnlinePlayers().forEach(Player::updateCommands);
      var1.sendMessage("§a" + this.b.getName() + " has been reloaded!");
   }
}
