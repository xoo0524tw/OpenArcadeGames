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
   private final Location location;
   private HologramEntity[] hologramEntitys = new HologramEntity[0];
   private String[] c = new String[0];
   private final Set<UUID> set;

   public Hologram(Location location2) {
      this(location2, new HashSet<>());
   }

   public Hologram(Location location2, Set<UUID> set2) {
      this.location = location2;
      this.set = set2;
   }

   public Location getLocation() {
      return this.location;
   }

   public Set<UUID> getSet() {
      return this.set;
   }

   public boolean a(int index) {
      for (HologramEntity hologramEntity : this.hologramEntitys) {
         if (hologramEntity.getEntity().getEntityId() == index) {
            return true;
         }
      }

      return false;
   }

   public void a(Player player, boolean flag) {
      for (HologramEntity hologramEntity : this.hologramEntitys) {
         hologramEntity.setVisible(player, flag);
      }
   }

   private void a(HologramEntity hologramEntity) {
      for (UUID uuid : this.set) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            hologramEntity.updateMetadata(player);
         }
      }
   }

   public void a(ServerPlatform serverPlatform, String... texts) {
      this.a(serverPlatform, Arrays.asList(texts));
   }

   public void a(ServerPlatform serverPlatform, List<String> list) {
      if (list.size() != this.hologramEntitys.length) {
         this.a(serverPlatform, list.size());
      }

      for (int index = list.size() - 1; index >= 0; index--) {
         int index2 = list.size() - index - 1;
         HologramEntity hologramEntity = this.hologramEntitys[index2];
         String text = (String)list.get(index);
         String text2 = this.c[index2];
         if (text2 == null || !text2.equals(text)) {
            hologramEntity.setText(text);
            this.c[index2] = text;
            this.a(hologramEntity);
         }
      }
   }

   private void a(HologramEntity[] hologramEntitys2, String[] texts, int index) {
      for (int index2 = index; index2 < this.hologramEntitys.length; index2++) {
         this.a(this.hologramEntitys[index2], false);
      }

      System.arraycopy(this.hologramEntitys, 0, hologramEntitys2, 0, index);
      System.arraycopy(this.c, 0, texts, 0, index);
   }

   private void a(HologramEntity[] hologramEntitys2, String[] texts, ServerPlatform serverPlatform, int index) {
      World world = this.location.getWorld();
      double doubleVal = this.location.getY() + this.hologramEntitys.length * 0.3;

      for (int index2 = this.hologramEntitys.length; index2 < index; index2++) {
         hologramEntitys2[index2] = serverPlatform.createHologram(world, this.location.getX(), doubleVal, this.location.getZ());
         this.a(hologramEntitys2[index2], true);
         doubleVal += 0.3;
      }

      System.arraycopy(this.hologramEntitys, 0, hologramEntitys2, 0, this.hologramEntitys.length);
      System.arraycopy(this.c, 0, texts, 0, this.hologramEntitys.length);
   }

   private void a(ServerPlatform serverPlatform, int index) {
      HologramEntity[] hologramEntitys2 = new HologramEntity[index];
      String[] texts = new String[index];
      if (this.hologramEntitys.length < index) {
         this.a(hologramEntitys2, texts, serverPlatform, index);
      } else {
         this.a(hologramEntitys2, texts, index);
      }

      this.hologramEntitys = hologramEntitys2;
      this.c = texts;
   }

   private void a(HologramEntity hologramEntity, boolean flag) {
      for (UUID uuid : this.set) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            hologramEntity.setVisible(player, flag);
         }
      }
   }
}
