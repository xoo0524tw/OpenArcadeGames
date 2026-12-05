package ro.fr33styler.arcade.engine.statistics.model;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import ro.fr33styler.arcade.api.engine.game.gamer.GameStatistics;
import ro.fr33styler.arcade.api.engine.text.Context;

public abstract class BaseGameStatistics implements GameStatistics, Context {
   private int wins;
   private int loses;
   private int winStreak;
   private int currentWinStreak;
   private boolean loaded;
   private final UUID uuid;
   private final String name;
   protected final AbstractGameManager manager;
   private final Map<String, String> map = new HashMap<>();

   public BaseGameStatistics(AbstractGameManager manager2, UUID uuid, String text) {
      this.uuid = uuid;
      this.name = text;
      this.manager = manager2;
      this.map.putAll(manager2.getDefaultProperties());
   }

   public UUID getUUID() {
      return this.uuid;
   }

   public String getName() {
      return this.name;
   }

   public int getWins() {
      return this.wins;
   }

   public void setWins(int index) {
      this.wins = index;
   }

   public int getLoses() {
      return this.loses;
   }

   public void setLoses(int index) {
      this.loses = index;
   }

   public int getWinStreak() {
      return this.winStreak;
   }

   public void setWinStreak(int index) {
      this.winStreak = index;
   }

   public int getCurrentWinStreak() {
      return this.currentWinStreak;
   }

   public void setCurrentWinStreak(int index) {
      this.currentWinStreak = index;
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   public void setLoaded(boolean flag) {
      this.loaded = flag;
   }

   public Map<String, String> getMap() {
      return this.map;
   }

   public String resolvePlaceholder(String text) {
      return switch (text) {
         case "stats_wins" -> String.valueOf(this.wins);
         case "stats_win_streak" -> String.valueOf(this.getWinStreak());
         case "stats_current_win_streak" -> String.valueOf(this.getCurrentWinStreak());
         case "stats_loses" -> String.valueOf(this.loses);
         case "stats_played" -> String.valueOf(this.wins + this.loses);
         default -> null;
      };
   }

   public String getVariable(String text) {
      return switch (text) {
         case "wins" -> String.valueOf(this.getWins());
         case "win_streak" -> String.valueOf(this.getWinStreak());
         case "current_win_streak" -> String.valueOf(this.getCurrentWinStreak());
         case "loses" -> String.valueOf(this.getLoses());
         case "played" -> String.valueOf(this.getWins() + this.getLoses());
         default -> this.manager.getVariable(text);
      };
   }

   public String serializeProperties() {
      HashMap map2 = new HashMap<>(this.map);
      this.manager.getDefaultProperties().forEach(map2::remove);
      return EngineUtils.gson.toJson(map2);
   }

   public void deserializeProperties(String text) {
      if (!text.startsWith("{")) {
         text = Strings.decodeBase64(text);
      }

      Map<String, String> map2 = (Map<String, String>)EngineUtils.gson.fromJson(text, this.map.getClass());

      for (Entry entry : map2.entrySet()) {
         this.map.replace((String)entry.getKey(), (String)entry.getValue());
      }

      Bukkit.getScheduler().runTask(this.manager.getEngine().getPlugin(), () -> {
         DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.uuid);
         if (defaultUser != null && defaultUser.getGamer() instanceof BaseGamer var2x && var2x.getGame().getManager() == this.manager) {
            var2x.loadProperties(this.map);
         }
      });
   }
}
