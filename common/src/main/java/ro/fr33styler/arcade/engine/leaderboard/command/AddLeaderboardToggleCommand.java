package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;

import java.util.Arrays;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class AddLeaderboardToggleCommand implements CommandExecutor {
   private final DefaultEngine engine;
   private final DefaultArgumentSet defaultArgumentSet = new DefaultArgumentSet(new Argument[]{new StringArgument("id1,id2,id3,...")});

   public AddLeaderboardToggleCommand(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public boolean isPlayerOnly() {
      return true;
   }

   public DefaultArgumentSet getArguments() {
      return this.defaultArgumentSet;
   }

   public boolean hasPermission(CommandSender sender) {
      return sender.hasPermission(this.engine.getPlugin().getName() + ".admin");
   }

   public void execute(CommandSender sender, String text, String[] texts, int index) {
      String text2 = texts[index];
      Player player = (Player)sender;
      Location location = player.getLocation();
      int index2 = 0;

      String text3;
      while (this.engine.getDatabaseManager().getTogglersData().containsKey(text3 = String.valueOf(index2))) {
         index2++;
      }

      LeaderboardToggleSettings leaderboardToggleSettings = new LeaderboardToggleSettings();
      leaderboardToggleSettings.setLocation(location);
      leaderboardToggleSettings.getLeaderboardIds().addAll(Arrays.asList(text2.split(",")));
      this.engine.getDisplayManager().addLeaderboardToggle(text3, leaderboardToggleSettings);
      this.engine.getDatabaseManager().getTogglersData().put(text3, leaderboardToggleSettings);
      this.engine.getDatabaseManager().saveConfig();
      player.sendMessage("§aToggler added!");
   }
}
