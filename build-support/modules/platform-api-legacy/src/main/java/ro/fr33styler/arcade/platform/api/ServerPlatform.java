package ro.fr33styler.arcade.platform.api;

import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;

public interface ServerPlatform {
   NpcFactory a();

   PacketInterceptor b();

   LegacyBossBar c();

   void a(Firework var1);

   void a(Entity var1, boolean var2);

   void a(LivingEntity var1, double var2);

   void a(Player var1);

   void a(Player var1, Item var2);

   default double b(Player var1) {
      return 0.0;
   }

   default void a(Player var1, double var2) {
   }

   void a(Block var1, Material var2, int var3);

   default HologramEntity a(Location var1) {
      return this.a(var1.getWorld(), var1.getX(), var1.getY(), var1.getZ());
   }

   HologramEntity a(World var1, double var2, double var4, double var6);

   default boolean b(Location var1) {
      return this.a(var1.getBlock(), var1.getX(), var1.getY(), var1.getZ());
   }

   void a(SkullMeta var1, SkinTexture var2);

   boolean a(Block var1, double var2, double var4, double var6);

   boolean a(PlayerInteractEvent var1);

   boolean a(EntityDamageEvent var1);

   SwapHandListener d();

   SkinTexture c(Player var1);

   ItemStack d(Player var1);

   void a(Player var1, ItemStack var2);

   ItemStack e(Player var1);

   void b(Player var1, ItemStack var2);

   void a(Player var1, boolean var2);

   void a(Player var1, String var2);

   void a(Player var1, String var2, String var3, int var4, int var5, int var6);

   void a(Player var1, String var2, String var3);

   void a(Player var1, boolean var2, Score var3, int var4);

   void a(Player var1, Team var2, String var3, String var4, NameTagVisibility var5);
}
