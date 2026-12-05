package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

public class GamePlaceholderExpansion extends PlaceholderExpansion {
   private final AbstractGameManager manager;

   public GamePlaceholderExpansion(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   public boolean persist() {
      return true;
   }

   public boolean canRegister() {
      return true;
   }

   @Override
   public String getAuthor() {
      return "Fr33styler";
   }

   @Override
   public String getIdentifier() {
      return this.manager.getId();
   }

   @Override
   public String getVersion() {
      return this.manager.getVersion();
   }

   private String resolvePlayerPlaceholder(OfflinePlayer offlinePlayer, String text) {
      if (offlinePlayer == null) {
         return null;
      }

      BaseGameStatistics baseGameStatistics = this.manager.getData(offlinePlayer.getUniqueId());
      return baseGameStatistics != null ? baseGameStatistics.resolvePlaceholder(text) : null;
   }

   @Override
   public String onRequest(OfflinePlayer offlinePlayer, String text) {
      return (String)EngineUtils.orElse((Object)this.resolvePlayerPlaceholder(offlinePlayer, text), this.manager.resolvePlaceholder(text));
   }
}
