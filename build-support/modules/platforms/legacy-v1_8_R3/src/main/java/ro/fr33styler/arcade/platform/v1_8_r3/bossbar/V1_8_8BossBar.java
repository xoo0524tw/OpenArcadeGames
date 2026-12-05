package ro.fr33styler.arcade.platform.v1_8_r3.bossbar;

import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntityWither;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityMetadata;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_8_8BossBar implements LegacyBossBar {
   private String a = "";
   private boolean b = true;
   private final Map<Player, EntityWither> c = new HashMap<>();

   public void addPlayer(Player var1) {
      EntityWither var2 = new EntityWither(this.c(var1).world);
      var2.setCustomName(this.a);
      var2.setInvisible(true);
      Location var3 = this.a(var1.getLocation());
      var2.setLocation(var3.getX(), var3.getY(), var3.getZ(), 0.0F, 0.0F);
      this.c.put(var1, var2);
      if (this.b) {
         this.c(var1).playerConnection.sendPacket(new PacketPlayOutSpawnEntityLiving(var2));
      }
   }

   private EntityPlayer c(Player var1) {
      return ((CraftPlayer)var1).getHandle();
   }

   private Location a(Location var1) {
      return var1.add(var1.getDirection().multiply(60));
   }

   public void setTitle(String var1) {
      this.a = var1;

      for (Entry var3 : this.c.entrySet()) {
         EntityWither var4 = (EntityWither)var3.getValue();
         var4.setCustomName(var1);
         this.c((Player)var3.getKey()).playerConnection.sendPacket(new PacketPlayOutEntityMetadata(var4.getId(), var4.getDataWatcher(), true));
      }
   }

   public void setVisible(boolean var1) {
      if (var1 != this.b) {
         this.b = var1;
         if (var1) {
            for (Entry var3 : this.c.entrySet()) {
               this.c((Player)var3.getKey()).playerConnection.sendPacket(new PacketPlayOutSpawnEntityLiving((EntityLiving)var3.getValue()));
            }
         } else {
            for (Entry var5 : this.c.entrySet()) {
               this.c((Player)var5.getKey()).playerConnection.sendPacket(new PacketPlayOutEntityDestroy(new int[]{((EntityWither)var5.getValue()).getId()}));
            }
         }
      }
   }

   public void removePlayer(Player var1) {
      EntityWither var2 = this.c.remove(var1);
      if (var2 != null) {
         if (this.b) {
            this.c(var1).playerConnection.sendPacket(new PacketPlayOutEntityDestroy(new int[]{var2.getId()}));
         }
      }
   }

   public void removeAll() {
      for (Entry var2 : this.c.entrySet()) {
         this.c((Player)var2.getKey()).playerConnection.sendPacket(new PacketPlayOutEntityDestroy(new int[]{((EntityWither)var2.getValue()).getId()}));
      }

      this.c.clear();
   }
}
