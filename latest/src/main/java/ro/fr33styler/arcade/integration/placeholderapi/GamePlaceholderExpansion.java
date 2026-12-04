package ro.fr33styler.arcade.integration.placeholderapi;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

public class GamePlaceholderExpansion extends PlaceholderExpansion {
   private final AbstractGameManager a;

   public GamePlaceholderExpansion(AbstractGameManager var1) {
      this.a = var1;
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
      return this.a.getId();
   }

   @Override
   public String getVersion() {
      return this.a.a();
   }

   private String a(OfflinePlayer var1, String var2) {
      if (var1 == null) {
         return null;
      }

      BaseGameStatistics var3 = this.a.getData(var1.getUniqueId());
      return var3 != null ? var3.a(var2) : null;
   }

   @Override
   public String onRequest(OfflinePlayer var1, String var2) {
      return (String)EngineUtils.a((Object)this.a(var1, var2), this.a.a(var2));
   }
}
