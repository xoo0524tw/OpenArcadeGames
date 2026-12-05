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

   public void register(Viewable viewable) {
      World world = viewable.getLocation().getWorld();
      if (world != null) {
         this.map.computeIfAbsent(world.getUID(), uuid -> new ArrayList<>()).add(viewable);
      }
   }

   public void unregister(Viewable viewable) {
      World world = viewable.getLocation().getWorld();
      if (world != null) {
         this.unregisterFromWorld(world.getUID(), viewable);
      }
   }

   private void unregisterFromWorld(UUID uuid, Viewable viewable) {
      List<Viewable> list = this.map.get(uuid);
      if (list != null) {
         this.removeFromWorldList(uuid, viewable, list);
      }
   }

   private void removeFromWorldList(UUID uuid, Viewable viewable, List<Viewable> list) {
      list.remove(viewable);
      this.hideFromAll(viewable);
      if (list.isEmpty()) {
         this.map.remove(uuid);
      }
   }

   public void clear() {
      for (List<Viewable> list : this.map.values()) {
         for (Viewable viewable : list) {
            this.hideFromAll(viewable);
         }
      }

      this.map.clear();
   }

   public void hideFromAll(Viewable viewable) {
      for (UUID uuid : viewable.getSet()) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            viewable.setVisible(player, false);
         }
      }
   }

   public void hideWorld(Player player) {
      this.hideWorld(player, player.getWorld().getUID());
   }

   public void hideWorld(Player player, UUID uuid) {
      List<Viewable> list = this.map.get(uuid);
      if (list != null) {
         this.hideAll(player, list);
      }
   }

   private void hideAll(Player player, List<Viewable> list) {
      for (Viewable viewable : list) {
         this.hide(player, viewable);
      }
   }

   private void show(Player player, Viewable viewable) {
      viewable.setVisible(player, true);
      viewable.getSet().add(player.getUniqueId());
   }

   private void hide(Player player, Viewable viewable) {
      viewable.setVisible(player, false);
      viewable.getSet().remove(player.getUniqueId());
   }

   public void update(Player player) {
      List<Viewable> list = this.map.get(player.getWorld().getUID());
      if (list != null) {
         this.updateAll(player, list);
      }
   }

   private void updateAll(Player player, List<Viewable> list) {
      Location location = player.getLocation();

      for (Viewable viewable : list) {
         this.updateVisibility(player, location, viewable);
      }
   }

   private void updateVisibility(Player player, Location location, Viewable viewable) {
      double doubleVal = location.distanceSquared(viewable.getLocation());
      boolean flag = viewable.getSet().contains(player.getUniqueId());
      if (flag && doubleVal > 3025.0) {
         this.hide(player, viewable);
      } else if (!flag && doubleVal <= 3025.0) {
         this.show(player, viewable);
      }
   }
}
