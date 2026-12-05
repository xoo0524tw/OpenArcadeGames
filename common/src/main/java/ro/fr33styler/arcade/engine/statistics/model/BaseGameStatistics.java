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
   private int b;
   private int c;
   private int d;
   private int e;
   private boolean f;
   private final UUID g;
   private final String h;
   protected final AbstractGameManager manager;
   private final Map<String, String> map = new HashMap<>();

   public BaseGameStatistics(AbstractGameManager manager2, UUID uuid, String text) {
      this.g = uuid;
      this.h = text;
      this.manager = manager2;
      this.map.putAll(manager2.getDefaultProperties());
   }

   public UUID getUUID() {
      return this.g;
   }

   public String getName() {
      return this.h;
   }

   public int getWins() {
      return this.b;
   }

   public void a(int index) {
      this.b = index;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int index) {
      this.c = index;
   }

   public int getWinStreak() {
      return this.d;
   }

   public void c(int index) {
      this.d = index;
   }

   public int getCurrentWinStreak() {
      return this.e;
   }

   public void d(int index) {
      this.e = index;
   }

   public boolean a() {
      return this.f;
   }

   public void a(boolean flag) {
      this.f = flag;
   }

   public Map<String, String> getMap() {
      return this.map;
   }

   public String a(String text) {
      return switch (text) {
         case "stats_wins" -> String.valueOf(this.b);
         case "stats_win_streak" -> String.valueOf(this.getWinStreak());
         case "stats_current_win_streak" -> String.valueOf(this.getCurrentWinStreak());
         case "stats_loses" -> String.valueOf(this.c);
         case "stats_played" -> String.valueOf(this.b + this.c);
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

   public String c() {
      HashMap map2 = new HashMap<>(this.map);
      this.manager.getDefaultProperties().forEach(map2::remove);
      return EngineUtils.gson.toJson(map2);
   }

   public void b(String text) {
      if (!text.startsWith("{")) {
         text = Strings.b(text);
      }

      Map<String, String> map2 = (Map<String, String>)EngineUtils.gson.fromJson(text, this.map.getClass());

      for (Entry entry : map2.entrySet()) {
         this.map.replace((String)entry.getKey(), (String)entry.getValue());
      }

      Bukkit.getScheduler().runTask(this.manager.getEngine().getPlugin(), () -> {
         DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(this.g);
         if (defaultUser != null && defaultUser.getGamer() instanceof BaseGamer var2x && var2x.getGame().getManager() == this.manager) {
            var2x.a(this.map);
         }
      });
   }
}
