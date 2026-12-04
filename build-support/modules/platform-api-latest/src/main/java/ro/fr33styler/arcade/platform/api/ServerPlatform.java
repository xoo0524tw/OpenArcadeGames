package ro.fr33styler.arcade.platform.api;

import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.command.Command;

public interface ServerPlatform {
   NpcFactory a();

   PacketInterceptor b();

   void a(Player var1);

   void a(Player var1, Item var2);

   void a(Command var1);

   void b(Command var1);

   default double b(Player var1) {
      return 0.0;
   }

   default void a(Player var1, double var2) {
   }

   void a(Block var1, Material var2);

   default HologramEntity a(Location var1) {
      return this.a(var1.getWorld(), var1.getX(), var1.getY(), var1.getZ());
   }

   HologramEntity a(World var1, double var2, double var4, double var6);

   default boolean b(Location var1) {
      return this.a(var1.getBlock(), var1.getX(), var1.getY(), var1.getZ());
   }

   boolean a(Block var1, double var2, double var4, double var6);

   void a(Player var1, boolean var2, Score var3, int var4);

   void a(Player var1, Team var2, String var3, String var4, OptionStatus var5);
}
