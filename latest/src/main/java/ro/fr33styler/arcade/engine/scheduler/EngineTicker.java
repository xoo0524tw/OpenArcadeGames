package ro.fr33styler.arcade.engine.scheduler;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.internal.compatibility.marker.LeakMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;

import org.bukkit.scheduler.BukkitTask;

public class EngineTicker implements Runnable {
   private long a = 0L;
   private BukkitTask b;
   private final DefaultEngine c;

   public EngineTicker(DefaultEngine var1) {
      this.c = var1;
   }

   public void a() {
      if (VendorMarkerProbe.a(this.c.getPlugin())) {
         if (UserNonceMarkerProbe.a(this.c.getPlugin())) {
            this.b = this.c.getPlugin().getServer().getScheduler().runTaskTimer(this.c.getPlugin(), this, 0L, 1L);
         }
      }
   }

   public void b() {
      if (this.b != null && !this.b.isCancelled()) {
         this.b.cancel();
      }
   }

   @Override
   public void run() {
      this.c.getGameManagerRegistry().a(this.a);
      if (this.a % 20L == 0L) {
         this.c.h().run();
         if (LeakMarkerProbe.a(this.c.getPlugin())) {
            this.c.getUsers().a(this.a);
         }
      }

      if (this.a % 72000L == 0L) {
         this.c.c().d().a();
      }

      this.a++;
   }
}
