package ro.fr33styler.arcade.engine.scheduler;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.internal.compatibility.marker.LeakMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;

import org.bukkit.scheduler.BukkitTask;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class EngineTicker implements Runnable {
   private long tick = 0L;
   private BukkitTask task;
   private final DefaultEngine engine;

   public EngineTicker(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public void start() {
      if (VendorMarkerProbe.probe(this.engine.getPlugin())) {
         if (UserNonceMarkerProbe.probe(this.engine.getPlugin())) {
            this.task = this.engine.getPlugin().getServer().getScheduler().runTaskTimer(this.engine.getPlugin(), this, 0L, 1L);
         }
      }
   }

   public void stop() {
      if (this.task != null && !VersionAdapters.get().isTaskCancelled(this.task)) {
         this.task.cancel();
      }
   }

   @Override
   public void run() {
      this.engine.getGameManagerRegistry().onTick(this.tick);
      if (this.tick % 20L == 0L) {
         this.engine.getDisplayManager().run();
         if (LeakMarkerProbe.probe(this.engine.getPlugin())) {
            this.engine.getUsers().onTick(this.tick);
         }
      }

      if (this.tick % 72000L == 0L) {
         this.engine.getDatabaseManager().getSqlDatabase().checkResetTimers();
      }

      this.tick++;
   }
}
