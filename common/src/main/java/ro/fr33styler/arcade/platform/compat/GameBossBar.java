package ro.fr33styler.arcade.platform.compat;

import org.bukkit.entity.Player;

public interface GameBossBar {
   void setTitle(String title);

   void setColor(BossBarColor color);

   void setProgress(double progress);

   void setVisible(boolean visible);

   void addPlayer(Player player);

   void removePlayer(Player player);

   void removeAll();
}
