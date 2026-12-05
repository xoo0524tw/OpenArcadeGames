package ro.fr33styler.arcade.engine.statistics.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.text.Text;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GameStatisticsCommand extends BaseCommandExecutor {
   private final AbstractGameManager manager;

   public GameStatisticsCommand(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public boolean isPlayerOnly() {
      return super.isPlayerOnly();
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      BaseGameStatistics baseGameStatistics = this.manager.getData(((Player)sender).getUniqueId());
      if (baseGameStatistics == null) {
         sender.sendMessage(this.manager.getMessages().getStatisticsNotFound());
      } else {
         for (Text text2 : this.manager.getMessages().getStatisticsView()) {
            sender.sendMessage(text2.render(baseGameStatistics));
         }
      }
   }
}
