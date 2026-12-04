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
   protected final AbstractGameManager a;
   private final Map<String, String> i = new HashMap<>();

   public BaseGameStatistics(AbstractGameManager var1, UUID var2, String var3) {
      this.g = var2;
      this.h = var3;
      this.a = var1;
      this.i.putAll(var1.A());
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

   public void a(int var1) {
      this.b = var1;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int var1) {
      this.c = var1;
   }

   public int getWinStreak() {
      return this.d;
   }

   public void c(int var1) {
      this.d = var1;
   }

   public int getCurrentWinStreak() {
      return this.e;
   }

   public void d(int var1) {
      this.e = var1;
   }

   public boolean a() {
      return this.f;
   }

   public void a(boolean var1) {
      this.f = var1;
   }

   public Map<String, String> b() {
      return this.i;
   }

   public String a(String var1) {
      return switch (var1) {
         case "stats_wins" -> String.valueOf(this.b);
         case "stats_win_streak" -> String.valueOf(this.getWinStreak());
         case "stats_current_win_streak" -> String.valueOf(this.getCurrentWinStreak());
         case "stats_loses" -> String.valueOf(this.c);
         case "stats_played" -> String.valueOf(this.b + this.c);
         default -> null;
      };
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "wins" -> String.valueOf(this.getWins());
         case "win_streak" -> String.valueOf(this.getWinStreak());
         case "current_win_streak" -> String.valueOf(this.getCurrentWinStreak());
         case "loses" -> String.valueOf(this.getLoses());
         case "played" -> String.valueOf(this.getWins() + this.getLoses());
         default -> this.a.getVariable(var1);
      };
   }

   public String c() {
      HashMap var1 = new HashMap<>(this.i);
      this.a.A().forEach(var1::remove);
      return EngineUtils.a.toJson(var1);
   }

   public void b(String var1) {
      if (!var1.startsWith("{")) {
         var1 = Strings.b(var1);
      }

      Map<String, String> var2 = (Map<String, String>)EngineUtils.a.fromJson(var1, this.i.getClass());

      for (Entry var4 : var2.entrySet()) {
         this.i.replace((String)var4.getKey(), (String)var4.getValue());
      }

      Bukkit.getScheduler().runTask(this.a.d().getPlugin(), () -> {
         DefaultUser var1x = (DefaultUser)this.a.d().getUsers().a(this.g);
         if (var1x != null && var1x.getGamer() instanceof BaseGamer var2x && var2x.getGame().getManager() == this.a) {
            var2x.a(this.i);
         }
      });
   }
}
