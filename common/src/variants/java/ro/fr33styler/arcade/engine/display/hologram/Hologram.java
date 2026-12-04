package ro.fr33styler.arcade.engine.display.hologram;

import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class Hologram implements Viewable {
   private final Location a;
   private HologramEntity[] b = new HologramEntity[0];
   private String[] c = new String[0];
   private final Set<UUID> d;

   public Hologram(Location var1) {
      this(var1, new HashSet<>());
   }

   public Hologram(Location var1, Set<UUID> var2) {
      this.a = var1;
      this.d = var2;
   }

   public Location c() {
      return this.a;
   }

   public Set<UUID> d() {
      return this.d;
   }

   public boolean a(int var1) {
      for (HologramEntity var5 : this.b) {
         if (var5.a().getEntityId() == var1) {
            return true;
         }
      }

      return false;
   }

   public void a(Player var1, boolean var2) {
      for (HologramEntity var6 : this.b) {
         var6.a(var1, var2);
      }
   }

   private void a(HologramEntity var1) {
      for (UUID var3 : this.d) {
         Player var4 = Bukkit.getPlayer(var3);
         if (var4 != null) {
            var1.a(var4);
         }
      }
   }

   public void a(ServerPlatform var1, String... var2) {
      this.a(var1, Arrays.asList(var2));
   }

   public void a(ServerPlatform var1, List<String> var2) {
      if (var2.size() != this.b.length) {
         this.a(var1, var2.size());
      }

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         int var4 = var2.size() - var3 - 1;
         HologramEntity var5 = this.b[var4];
         String var6 = (String)var2.get(var3);
         String var7 = this.c[var4];
         if (var7 == null || !var7.equals(var6)) {
            var5.a(var6);
            this.c[var4] = var6;
            this.a(var5);
         }
      }
   }

   private void a(HologramEntity[] var1, String[] var2, int var3) {
      for (int var4 = var3; var4 < this.b.length; var4++) {
         this.a(this.b[var4], false);
      }

      System.arraycopy(this.b, 0, var1, 0, var3);
      System.arraycopy(this.c, 0, var2, 0, var3);
   }

   private void a(HologramEntity[] var1, String[] var2, ServerPlatform var3, int var4) {
      World var5 = this.a.getWorld();
      double var6 = this.a.getY() + this.b.length * 0.3;

      for (int var8 = this.b.length; var8 < var4; var8++) {
         var1[var8] = var3.a(var5, this.a.getX(), var6, this.a.getZ());
         this.a(var1[var8], true);
         var6 += 0.3;
      }

      System.arraycopy(this.b, 0, var1, 0, this.b.length);
      System.arraycopy(this.c, 0, var2, 0, this.b.length);
   }

   private void a(ServerPlatform var1, int var2) {
      HologramEntity[] var3 = new HologramEntity[var2];
      String[] var4 = new String[var2];
      if (this.b.length < var2) {
         this.a(var3, var4, var1, var2);
      } else {
         this.a(var3, var4, var2);
      }

      this.b = var3;
      this.c = var4;
   }

   private void a(HologramEntity var1, boolean var2) {
      for (UUID var4 : this.d) {
         Player var5 = Bukkit.getPlayer(var4);
         if (var5 != null) {
            var1.a(var5, var2);
         }
      }
   }
}
