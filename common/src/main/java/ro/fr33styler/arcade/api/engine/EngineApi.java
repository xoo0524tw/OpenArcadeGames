package ro.fr33styler.arcade.api.engine;

import org.bukkit.plugin.Plugin;
import ro.fr33styler.arcade.api.engine.addon.AddonManager;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.game.GameManagerRegistry;
import ro.fr33styler.arcade.api.engine.party.PartyManager;
import ro.fr33styler.arcade.api.engine.player.UserSet;

public class EngineApi {
   private static Engine engine;

   private EngineApi() {
   }

   public static Engine getEngine() {
      return engine;
   }

   public static Plugin getPlugin() {
      return engine.getPlugin();
   }

   public static UserSet getUsers() {
      return engine.getUsers();
   }

   public static PartyManager getPartyManager() {
      return engine.getPartyManager();
   }

   public static AddonManager getAddonManager() {
      return engine.getAddonManager();
   }

   public static ConfigManager getConfigManager() {
      return engine.getConfigManager();
   }

   public static GameManagerRegistry getGameManagerRegistry() {
      return engine.getGameManagerRegistry();
   }

   public static void setEngine(Engine var0) {
      engine = var0;
   }
}
