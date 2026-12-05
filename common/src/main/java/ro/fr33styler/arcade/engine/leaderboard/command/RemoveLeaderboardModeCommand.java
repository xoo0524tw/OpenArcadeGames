package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class RemoveLeaderboardModeCommand implements CommandExecutor {
   private final AbstractGameManager manager;
   private final ArgumentSet arguments;

   public RemoveLeaderboardModeCommand(AbstractGameManager manager2) {
      this.manager = manager2;
      if (manager2.getLeaderboardTitles().isEmpty()) {
         this.arguments = BaseCommandExecutor.arguments;
      } else {
         this.arguments = new DefaultArgumentSet(new Argument[]{new CollectionArgument("mode", null, manager2.getLeaderboardTitles().keySet())});
      }
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public ArgumentSet getArguments() {
      return this.arguments;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.manager.getId() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      Location location = player.getEyeLocation();
      Collection collection = this.manager.getEngine().getDisplayManager().getLeaderboardGroups().values();
      LeaderboardGroup leaderboardGroup = (LeaderboardGroup)ViewDistance.findTarget(location, collection, LeaderboardGroup::getLocation);
      if (leaderboardGroup == null) {
         player.sendMessage("§cYou must look at the leaderboard!");
      } else {
         LeaderboardSource leaderboardSource = (LeaderboardSource)leaderboardGroup.getMap().remove(this.manager.getLeaderboardTitles().isEmpty() ? this.manager.getName() : texts[index]);
         if (leaderboardSource == null) {
            player.sendMessage("§cThe leaderboard doesn't have this mode!");
         } else {
            this.manager.getStorage().getLeaderboardStorage().getLeaderboards().entrySet().removeIf(entry -> entry.getValue() == leaderboardSource.getSettings());
            this.manager.getStorage().getLeaderboardStorage().save();
            this.manager.getEngine().getDisplayManager().updateLeaderboardGroup(leaderboardGroup);
            player.sendMessage("§aThe mode has been removed!");
         }
      }
   }
}
