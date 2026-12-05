package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.display.viewer.ViewDistance;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;

public class AddLeaderboardModeCommand implements CommandExecutor {
   private final AbstractGameManager manager;
   private final ArgumentSet arguments;

   public AddLeaderboardModeCommand(AbstractGameManager manager2) {
      this.manager = manager2;
      CollectionArgument collectionArgument = new CollectionArgument("type", null, manager2.getLeaderboardSources().keySet());
      if (manager2.getLeaderboardTitles().isEmpty()) {
         this.arguments = new DefaultArgumentSet(new Argument[]{collectionArgument});
      } else {
         this.arguments = new DefaultArgumentSet(new Argument[]{collectionArgument, new CollectionArgument("mode", null, manager2.getLeaderboardTitles().keySet())});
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
      String text2 = texts[index];
      String text3 = this.manager.getLeaderboardTitles().isEmpty() ? this.manager.getName() : texts[index + 1];
      Collection collection = this.manager.getEngine().getDisplayManager().getLeaderboardGroups().values();
      LeaderboardGroup leaderboardGroup = (LeaderboardGroup)ViewDistance.findTarget(location, collection, LeaderboardGroup::getLocation);
      if (leaderboardGroup == null) {
         player.sendMessage("§cYou must look at the leaderboard!");
      } else if (leaderboardGroup.getMap().containsKey(text3)) {
         player.sendMessage("§cThe leaderboard already has this mode!");
      } else {
         GameLeaderboardSettings gameLeaderboardSettings = new GameLeaderboardSettings();
         gameLeaderboardSettings.setId(leaderboardGroup.getId());
         gameLeaderboardSettings.setMode(text3);
         gameLeaderboardSettings.setColumn(text2);
         gameLeaderboardSettings.setLocation(leaderboardGroup.getLocation());
         LeaderboardSource leaderboardSource = this.manager.createLeaderboardSource(gameLeaderboardSettings);
         leaderboardGroup.getMap().put(text3, leaderboardSource);
         leaderboardSource.refreshCache();
         int index2 = 0;

         while (this.manager.getStorage().getLeaderboardStorage().getLeaderboards().containsKey(String.valueOf(index2))) {
            index2++;
         }

         this.manager.getStorage().getLeaderboardStorage().getLeaderboards().put(String.valueOf(index2), gameLeaderboardSettings);
         this.manager.getStorage().getLeaderboardStorage().save();
         this.manager.getEngine().getDisplayManager().updateLeaderboardGroup(leaderboardGroup);
         sender.sendMessage("§aThe mode has been added!");
      }
   }
}
