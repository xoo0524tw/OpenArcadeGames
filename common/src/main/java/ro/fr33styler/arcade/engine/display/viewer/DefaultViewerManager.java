package ro.fr33styler.arcade.engine.display.viewer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class DefaultViewerManager implements ViewerManager {
   private final Map<UUID, List<Viewable>> a = new LinkedHashMap<>();

   public void a(Viewable var1) {
      World var2 = var1.c().getWorld();
      if (var2 != null) {
         this.a.computeIfAbsent(var2.getUID(), var0 -> new ArrayList<>()).add(var1);
      }
   }

   public void b(Viewable var1) {
      World var2 = var1.c().getWorld();
      if (var2 != null) {
         this.a(var2.getUID(), var1);
      }
   }

   private void a(UUID var1, Viewable var2) {
      List<Viewable> var3 = this.a.get(var1);
      if (var3 != null) {
         this.a(var1, var2, var3);
      }
   }

   private void a(UUID var1, Viewable var2, List<Viewable> var3) {
      var3.remove(var2);
      this.c(var2);
      if (var3.isEmpty()) {
         this.a.remove(var1);
      }
   }

   public void a() {
      for (List<Viewable> var2 : this.a.values()) {
         for (Viewable var4 : var2) {
            this.c(var4);
         }
      }

      this.a.clear();
   }

   public void c(Viewable var1) {
      for (UUID var3 : var1.d()) {
         Player var4 = Bukkit.getPlayer(var3);
         if (var4 != null) {
            var1.a(var4, false);
         }
      }
   }

   public void a(Player var1) {
      this.a(var1, var1.getWorld().getUID());
   }

   public void a(Player var1, UUID var2) {
      List<Viewable> var3 = this.a.get(var2);
      if (var3 != null) {
         this.a(var1, var3);
      }
   }

   private void a(Player var1, List<Viewable> var2) {
      for (Viewable var4 : var2) {
         this.b(var1, var4);
      }
   }

   private void a(Player var1, Viewable var2) {
      var2.a(var1, true);
      var2.d().add(var1.getUniqueId());
   }

   private void b(Player var1, Viewable var2) {
      var2.a(var1, false);
      var2.d().remove(var1.getUniqueId());
   }

   public void b(Player var1) {
      List<Viewable> var2 = this.a.get(var1.getWorld().getUID());
      if (var2 != null) {
         this.b(var1, var2);
      }
   }

   private void b(Player var1, List<Viewable> var2) {
      Location var3 = var1.getLocation();

      for (Viewable var5 : var2) {
         this.a(var1, var3, var5);
      }
   }

   private void a(Player var1, Location var2, Viewable var3) {
      double var4 = var2.distanceSquared(var3.c());
      boolean var6 = var3.d().contains(var1.getUniqueId());
      if (var6 && var4 > 3025.0) {
         this.b(var1, var3);
      } else if (!var6 && var4 <= 3025.0) {
         this.a(var1, var3);
      }
   }
}
