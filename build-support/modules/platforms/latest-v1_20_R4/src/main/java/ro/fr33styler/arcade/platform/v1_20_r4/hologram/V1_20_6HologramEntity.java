package ro.fr33styler.arcade.platform.v1_20_r4.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R4.util.CraftChatMessage;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V1_20_6HologramEntity extends EntityArmorStand implements HologramEntity {
   public V1_20_6HologramEntity(World var1, double var2, double var4, double var6) {
      super(EntityTypes.d, var1);
      super.b(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.f(false);
      super.k(true);
   }

   public void setText(String var1) {
      super.b(CraftChatMessage.fromStringOrNull(var1));
      if (super.ag()) {
         super.o(true);
      }
   }

   public LivingEntity getEntity() {
      return (LivingEntity)this.getBukkitEntity();
   }

   public void updateMetadata(Player var1) {
      this.a(this.b(var1));
   }

   public void setVisible(Player var1, boolean var2) {
      PlayerConnection var3 = this.b(var1);
      if (var2) {
         var3.b(new PacketPlayOutSpawnEntity(this));
         this.a(var3);
      } else {
         var3.b(new PacketPlayOutEntityDestroy(new int[]{this.al()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().c;
   }

   private void a(PlayerConnection var1) {
      var1.b(new PacketPlayOutEntityMetadata(this.al(), this.ao.c()));
   }
}
