package ro.fr33styler.arcade.engine.statistics.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.text.Text;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GameStatisticsCommand extends BaseCommandExecutor {
   private final AbstractGameManager b;

   public GameStatisticsCommand(AbstractGameManager var1) {
      this.b = var1;
   }

   public boolean isPlayerOnly() {
      return super.isPlayerOnly();
   }

   public void execute(CommandSender var1, String var2, String[] var3, int var4) {
      BaseGameStatistics var5 = this.b.getData(((Player)var1).getUniqueId());
      if (var5 == null) {
         var1.sendMessage(this.b.F().D());
      } else {
         for (Text var7 : this.b.F().E()) {
            var1.sendMessage(var7.a(var5));
         }
      }
   }
}
