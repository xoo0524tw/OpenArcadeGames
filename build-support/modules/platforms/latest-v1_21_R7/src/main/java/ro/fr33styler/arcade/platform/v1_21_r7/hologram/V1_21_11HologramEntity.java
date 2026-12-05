package ro.fr33styler.arcade.platform.v1_21_r7.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R7.util.CraftChatMessage;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V1_21_11HologramEntity extends EntityArmorStand implements HologramEntity {
   public V1_21_11HologramEntity(World var1, double var2, double var4, double var6) {
      super(EntityTypes.h, var1);
      super.b(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.g(false);
      super.l(true);
   }

   public void setText(String var1) {
      super.b(CraftChatMessage.fromStringOrNull(var1));
      if (super.i_()) {
         super.p(true);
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
         var3.b(
            new PacketPlayOutSpawnEntity(this.aA(), this.cY(), this.dI().g, this.dI().h, this.dI().i, this.ee(), this.ec(), this.ay(), 0, this.dN(), this.cS())
         );
         this.a(var3);
      } else {
         var3.b(new PacketPlayOutEntityDestroy(new int[]{this.aA()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().g;
   }

   private void a(PlayerConnection var1) {
      var1.b(new PacketPlayOutEntityMetadata(this.aA(), this.az.c()));
   }
}
