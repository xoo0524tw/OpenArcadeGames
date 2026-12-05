package ro.fr33styler.arcade.game.bomblobbers.team;

import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;
import ro.fr33styler.arcade.game.bomblobbers.config.message.BombLobbersMessages;
import ro.fr33styler.arcade.game.bomblobbers.map.BombLobbersMap;

import org.bukkit.ChatColor;
import org.bukkit.Color;

public enum BombLobbersTeamColor {
   RED(ChatColor.RED, Color.RED),
   BLUE(ChatColor.BLUE, Color.BLUE);

   private final ChatColor chatColor;
   private final Color color;
   private static final BombLobbersTeamColor[] VALUES = {RED, BLUE};

   BombLobbersTeamColor(ChatColor chatColor2, Color color2) {
      this.chatColor = chatColor2;
      this.color = color2;
   }

   public String getDisplayName(BombLobbersMessages bombLobbersMessages) {
      return this == RED ? bombLobbersMessages.getTeamRed() : bombLobbersMessages.getTeamBlue();
   }

   public BombLobbersTeamSettings getTeamSettings(BombLobbersMap bombLobbersMap) {
      return this == RED ? bombLobbersMap.getRedTeam() : bombLobbersMap.getBlueTeam();
   }

   public ChatColor getChatColor() {
      return this.chatColor;
   }

   public Color getColor() {
      return this.color;
   }
}
