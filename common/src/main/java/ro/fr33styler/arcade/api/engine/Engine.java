package ro.fr33styler.arcade.api.engine;

import java.io.File;
import org.bukkit.plugin.Plugin;
import ro.fr33styler.arcade.api.engine.addon.AddonManager;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.game.GameManagerRegistry;
import ro.fr33styler.arcade.api.engine.party.PartyManager;
import ro.fr33styler.arcade.api.engine.player.UserSet;
import ro.fr33styler.arcade.api.engine.util.BasicLogger;

public interface Engine {
   void start();

   void stop();

   Plugin getPlugin();

   BasicLogger getLogger();

   File getDataFolder();

   UserSet getUsers();

   PartyManager getPartyManager();

   AddonManager getAddonManager();

   ConfigManager getConfigManager();

   GameManagerRegistry getGameManagerRegistry();
}
