package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.player.DefaultUser;

import java.util.List;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RemoveLeaderboardToggleCommand extends BaseCommandExecutor {
   private final DefaultEngine engine;

   public RemoveLeaderboardToggleCommand(DefaultEngine engine2) {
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
      List list = this.engine.getDisplayManager().getLeaderboardToggles();
      LeaderboardToggle leaderboardToggle = (LeaderboardToggle)ViewDistance.findTarget(location, list, LeaderboardToggle::getLocation);
      if (leaderboardToggle == null) {
         player.sendMessage("§cYou must look at the toggler!");
      } else {
         list.remove(leaderboardToggle);

         for (DefaultUser defaultUser : this.engine.getUsers()) {
            defaultUser.removeLeaderboardToggle(leaderboardToggle);
         }

         for (String text2 : leaderboardToggle.getSettings().getLeaderboardIds()) {
            LeaderboardGroup leaderboardGroup = (LeaderboardGroup)this.engine.getDisplayManager().getLeaderboardGroups().get(text2);
            if (leaderboardGroup != null) {
               this.engine.getUsers().refreshLeaderboardGroup(leaderboardGroup);
            }
         }

         this.engine.getDatabaseManager().getTogglersData().remove(leaderboardToggle.getId());
         this.engine.getDatabaseManager().saveConfig();
         player.sendMessage("§aThe toggler has been removed!");
      }
   }
}
