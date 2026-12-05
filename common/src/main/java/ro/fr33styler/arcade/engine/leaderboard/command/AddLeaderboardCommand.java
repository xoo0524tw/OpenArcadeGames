package ro.fr33styler.arcade.engine.leaderboard.command;

import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.command.argument.StringArgument;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;

import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;

public class AddLeaderboardCommand implements CommandExecutor {
   private final DefaultEngine engine;
   private final DefaultArgumentSet defaultArgumentSet = new DefaultArgumentSet(new Argument[]{new StringArgument("id")});

   public AddLeaderboardCommand(DefaultEngine engine2) {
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
      if (this.engine.getDatabaseManager().getLeaderboards().containsKey(text2)) {
         player.sendMessage("§cThe id is already in use!");
      } else {
         Location location = player.getLocation();
         this.engine.getDisplayManager().addLeaderboardGroup(text2, location);
         LeaderboardGroup leaderboardGroup = (LeaderboardGroup)this.engine.getDisplayManager().getLeaderboardGroups().get(text2);

         for (AbstractGameManager abstractGameManager : this.engine.getGameManagerRegistry()) {
            for (GameLeaderboardSettings gameLeaderboardSettings : abstractGameManager.getStorage().getLeaderboardStorage().getLeaderboards().values()) {
               if (gameLeaderboardSettings.getId().equals(leaderboardGroup.getId()) && abstractGameManager.getLeaderboardSources().containsKey(gameLeaderboardSettings.getColumn())) {
                  LeaderboardSource leaderboardSource = abstractGameManager.createLeaderboardSource(gameLeaderboardSettings);
                  leaderboardGroup.getMap().put(leaderboardSource.getSettings().getMode(), leaderboardSource);
                  leaderboardSource.refreshCache();
               }
            }
         }

         this.engine.getDisplayManager().refreshLeaderboardToggles();
         this.engine.getUsers().refreshLeaderboardGroup(leaderboardGroup);
         this.engine.getDatabaseManager().getLeaderboards().put(text2, location);
         this.engine.getDatabaseManager().saveConfig();
         player.sendMessage("§aLeaderboard added!");
      }
   }
}
