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
   private String[] lines = new String[0];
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

   public boolean hasEntityId(int index) {
      for (HologramEntity hologramEntity : this.hologramEntitys) {
         if (hologramEntity.getEntity().getEntityId() == index) {
            return true;
         }
      }

      return false;
   }

   public void setVisible(Player player, boolean flag) {
      for (HologramEntity hologramEntity : this.hologramEntitys) {
         hologramEntity.setVisible(player, flag);
      }
   }

   private void updateMetadata(HologramEntity hologramEntity) {
      for (UUID uuid : this.set) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            hologramEntity.updateMetadata(player);
         }
      }
   }

   public void setLines(ServerPlatform serverPlatform, String... texts) {
      this.setLines(serverPlatform, Arrays.asList(texts));
   }

   public void setLines(ServerPlatform serverPlatform, List<String> list) {
      if (list.size() != this.hologramEntitys.length) {
         this.resize(serverPlatform, list.size());
      }

      for (int index = list.size() - 1; index >= 0; index--) {
         int index2 = list.size() - index - 1;
         HologramEntity hologramEntity = this.hologramEntitys[index2];
         String text = (String)list.get(index);
         String text2 = this.lines[index2];
         if (text2 == null || !text2.equals(text)) {
            hologramEntity.setText(text);
            this.lines[index2] = text;
            this.updateMetadata(hologramEntity);
         }
      }
   }

   private void shrink(HologramEntity[] hologramEntitys2, String[] texts, int index) {
      for (int index2 = index; index2 < this.hologramEntitys.length; index2++) {
         this.setEntityVisible(this.hologramEntitys[index2], false);
      }

      System.arraycopy(this.hologramEntitys, 0, hologramEntitys2, 0, index);
      System.arraycopy(this.lines, 0, texts, 0, index);
   }

   private void grow(HologramEntity[] hologramEntitys2, String[] texts, ServerPlatform serverPlatform, int index) {
      World world = this.location.getWorld();
      double doubleVal = this.location.getY() + this.hologramEntitys.length * 0.3;

      for (int index2 = this.hologramEntitys.length; index2 < index; index2++) {
         hologramEntitys2[index2] = serverPlatform.createHologram(world, this.location.getX(), doubleVal, this.location.getZ());
         this.setEntityVisible(hologramEntitys2[index2], true);
         doubleVal += 0.3;
      }

      System.arraycopy(this.hologramEntitys, 0, hologramEntitys2, 0, this.hologramEntitys.length);
      System.arraycopy(this.lines, 0, texts, 0, this.hologramEntitys.length);
   }

   private void resize(ServerPlatform serverPlatform, int index) {
      HologramEntity[] hologramEntitys2 = new HologramEntity[index];
      String[] texts = new String[index];
      if (this.hologramEntitys.length < index) {
         this.grow(hologramEntitys2, texts, serverPlatform, index);
      } else {
         this.shrink(hologramEntitys2, texts, index);
      }

      this.hologramEntitys = hologramEntitys2;
      this.lines = texts;
   }

   private void setEntityVisible(HologramEntity hologramEntity, boolean flag) {
      for (UUID uuid : this.set) {
         Player player = Bukkit.getPlayer(uuid);
         if (player != null) {
            hologramEntity.setVisible(player, flag);
         }
      }
   }
}
