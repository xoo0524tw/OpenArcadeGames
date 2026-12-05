package ro.fr33styler.arcade.platform.api.bossbar;

import org.bukkit.entity.Player;

public interface LegacyBossBar {
   void addPlayer(Player player);

   void setTitle(String title);

   void setVisible(boolean visible);

   void removePlayer(Player player);

   void removeAll();
}
