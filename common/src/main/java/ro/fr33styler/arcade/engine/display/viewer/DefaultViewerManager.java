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
   private final Map<UUID, List<Viewable>> map = new LinkedHashMap<>();

   public void a(Viewable viewable) {
      World world = viewable.getLocation().getWorld();
      if (world != null) {
         this.map.computeIfAbsent(world.getUID(), uuid -> new ArrayList<>()).add(viewable);
      }
   }

   public void b(Viewable viewable) {
      World world = viewable.getLocation().getWorld();
      if (world != null) {
         this.a(world.getUID(), viewable);
      }
   }

   private void a(UUID uuid, Viewable viewable) {
      List<Viewable> list = this.map.get(uuid);
      if (list != null) {
         this.a(uuid, viewable, list);
      }
   }

   private void a(UUID uuid, Viewable viewable, List<Viewable> list) {
      list.remove(viewable);
      this.c(viewable);
      if (list.isEmpty()) {
         this.map.remove(uuid);
      }
   }

   public void a() {
      for (List<Viewable> list : this.map.values()) {
         for (Viewable viewable : list) {
            this.c(viewable);
         }
      }

      this.map.clear();
   }

   public void c(Viewable viewable) {
      for (UUID uuid : viewable.getSet()) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            viewable.a(player, false);
         }
      }
   }

   public void a(Player player) {
      this.a(player, player.getWorld().getUID());
   }

   public void a(Player player, UUID uuid) {
      List<Viewable> list = this.map.get(uuid);
      if (list != null) {
         this.a(player, list);
      }
   }

   private void a(Player player, List<Viewable> list) {
      for (Viewable viewable : list) {
         this.b(player, viewable);
      }
   }

   private void a(Player player, Viewable viewable) {
      viewable.a(player, true);
      viewable.getSet().add(player.getUniqueId());
   }

   private void b(Player player, Viewable viewable) {
      viewable.a(player, false);
      viewable.getSet().remove(player.getUniqueId());
   }

   public void b(Player player) {
      List<Viewable> list = this.map.get(player.getWorld().getUID());
      if (list != null) {
         this.b(player, list);
      }
   }

   private void b(Player player, List<Viewable> list) {
      Location location = player.getLocation();

      for (Viewable viewable : list) {
         this.a(player, location, viewable);
      }
   }

   private void a(Player player, Location location, Viewable viewable) {
      double doubleVal = location.distanceSquared(viewable.getLocation());
      boolean flag = viewable.getSet().contains(player.getUniqueId());
      if (flag && doubleVal > 3025.0) {
         this.b(player, viewable);
      } else if (!flag && doubleVal <= 3025.0) {
         this.a(player, viewable);
      }
   }
}
