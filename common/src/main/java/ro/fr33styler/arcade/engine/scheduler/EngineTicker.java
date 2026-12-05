package ro.fr33styler.arcade.engine.scheduler;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.internal.compatibility.marker.LeakMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;

import org.bukkit.scheduler.BukkitTask;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class EngineTicker implements Runnable {
   private long a = 0L;
   private BukkitTask task;
   private final DefaultEngine engine;

   public EngineTicker(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public void a() {
      if (VendorMarkerProbe.a(this.engine.getPlugin())) {
         if (UserNonceMarkerProbe.a(this.engine.getPlugin())) {
            this.task = this.engine.getPlugin().getServer().getScheduler().runTaskTimer(this.engine.getPlugin(), this, 0L, 1L);
         }
      }
   }

   public void b() {
      if (this.task != null && !VersionAdapters.get().isTaskCancelled(this.task)) {
         this.task.cancel();
      }
   }

   @Override
   public void run() {
      this.engine.getGameManagerRegistry().a(this.a);
      if (this.a % 20L == 0L) {
         this.engine.getDisplayManager().run();
         if (LeakMarkerProbe.a(this.engine.getPlugin())) {
            this.engine.getUsers().a(this.a);
         }
      }

      if (this.a % 72000L == 0L) {
         this.engine.getDatabaseManager().getSqlDatabase().a();
      }

      this.a++;
   }
}
