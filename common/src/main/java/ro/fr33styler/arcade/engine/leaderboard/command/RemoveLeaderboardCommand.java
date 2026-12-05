package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RemoveLeaderboardCommand extends BaseCommandExecutor {
   private final DefaultEngine engine;

   public RemoveLeaderboardCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      Player player = (Player)sender;
      Location location = player.getEyeLocation();
      Collection collection = this.engine.getDisplayManager().getLeaderboardGroups().values();
      LeaderboardGroup leaderboardGroup = (LeaderboardGroup)ViewDistance.findTarget(location, collection, LeaderboardGroup::getLocation);
      if (leaderboardGroup == null) {
         player.sendMessage("§cYou must look at the leaderboard!");
      } else {
         collection.remove(leaderboardGroup);

         for (DefaultUser defaultUser : this.engine.getUsers()) {
            defaultUser.removeLeaderboardDisplay(leaderboardGroup);
         }

         this.engine.getDatabaseManager().getLeaderboards().remove(leaderboardGroup.getId());
         this.engine.getDatabaseManager().saveConfig();
         this.engine.getDisplayManager().refreshLeaderboardToggles();
         this.engine.getUsers().refreshLeaderboardGroup(leaderboardGroup);
         player.sendMessage("§aThe leaderboard has been removed!");
      }
   }
}
