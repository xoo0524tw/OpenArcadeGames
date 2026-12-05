package ro.fr33styler.arcade.platform.v1_19_r3.hologram;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;

import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import net.minecraft.network.protocol.game.PacketPlayOutEntityMetadata;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.server.network.PlayerConnection;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R3.util.CraftChatMessage;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class V1_19_4HologramEntity extends EntityArmorStand implements HologramEntity {
   public V1_19_4HologramEntity(World var1, double var2, double var4, double var6) {
      super(EntityTypes.d, var1);
      super.b(var2, var4 - 2.0, var6, 0.0F, 0.0F);
      super.e(false);
      super.j(true);
   }

   public void setText(String var1) {
      super.b(CraftChatMessage.fromStringOrNull(var1));
      if (super.aa()) {
         super.n(true);
      }
   }

   public void updateMetadata(Player var1) {
      this.a(this.b(var1));
   }

   public LivingEntity getEntity() {
      return (LivingEntity)this.getBukkitEntity();
   }

   public void setVisible(Player var1, boolean var2) {
      PlayerConnection var3 = this.b(var1);
      if (var2) {
         var3.a(new PacketPlayOutSpawnEntity(this));
         this.a(var3);
      } else {
         var3.a(new PacketPlayOutEntityDestroy(new int[]{this.af()}));
      }
   }

   private PlayerConnection b(Player var1) {
      return ((CraftPlayer)var1).getHandle().b;
   }

   private void a(PlayerConnection var1) {
      var1.a(new PacketPlayOutEntityMetadata(this.af(), this.am.c()));
   }
}
