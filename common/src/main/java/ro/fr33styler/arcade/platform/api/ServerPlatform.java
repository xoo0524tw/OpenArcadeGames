package ro.fr33styler.arcade.platform.api;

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
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.platform.api.network.PacketInterceptor;
import ro.fr33styler.arcade.platform.api.npc.NpcFactory;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;

public interface ServerPlatform {
   NpcFactory getNpcFactory();

   PacketInterceptor getPacketInterceptor();

   void sendHealthUpdate(Player player);

   void sendCollectItemAnimation(Player player, Item item);

   default void registerCommand(Command command) {
      BukkitCommands.registerCommand(command, true);
   }

   default void unregisterCommand(Command command) {
      BukkitCommands.unregisterCommand(command);
   }

   default double getWaypointReceiveRange(Player player) {
      return 0.0;
   }

   default void setWaypointReceiveRange(Player player, double range) {
   }

   default void setBlock(Block block, Material material) {
      block.setType(material);
   }

   default HologramEntity createHologram(Location location) {
      return this.createHologram(location.getWorld(), location.getX(), location.getY(), location.getZ());
   }

   HologramEntity createHologram(World world, double x, double y, double z);

   default boolean isInsideBlockHitbox(Location location) {
      return this.isInsideBlockHitbox(location.getBlock(), location.getX(), location.getY(), location.getZ());
   }

   boolean isInsideBlockHitbox(Block block, double x, double y, double z);

   void sendScorePacket(Player player, boolean remove, Score score, int scoreValue);

   void sendTeamPacket(Player player, Team team, String prefix, String suffix, TeamVisibility visibility);

   default LegacyBossBar createLegacyBossBar() {
      throw new UnsupportedOperationException();
   }

   default void detonateFirework(Firework firework) {
      throw new UnsupportedOperationException();
   }

   default void setInvulnerable(Entity entity, boolean invulnerable) {
      throw new UnsupportedOperationException();
   }

   default void setMovementSpeed(LivingEntity entity, double speed) {
      throw new UnsupportedOperationException();
   }

   default void setBlock(Block block, Material material, int data) {
      throw new UnsupportedOperationException();
   }

   default void applySkullTexture(SkullMeta meta, SkinTexture texture) {
      throw new UnsupportedOperationException();
   }

   default boolean isMainHandInteract(PlayerInteractEvent event) {
      return true;
   }

   default boolean isCrammingDamage(EntityDamageEvent event) {
      return false;
   }

   default SwapHandListener createSwapHandListener() {
      return null;
   }

   default SkinTexture getSkinTexture(Player player) {
      throw new UnsupportedOperationException();
   }

   default ItemStack getMainHandItem(Player player) {
      throw new UnsupportedOperationException();
   }

   default void setMainHandItem(Player player, ItemStack item) {
      throw new UnsupportedOperationException();
   }

   default ItemStack getOffHandItem(Player player) {
      throw new UnsupportedOperationException();
   }

   default void setOffHandItem(Player player, ItemStack item) {
      throw new UnsupportedOperationException();
   }

   default void setCollidable(Player player, boolean collidable) {
   }

   default void sendActionBar(Player player, String message) {
      throw new UnsupportedOperationException();
   }

   default void sendTitle(Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
      throw new UnsupportedOperationException();
   }

   default void sendHeaderAndFooter(Player player, String header, String footer) {
      throw new UnsupportedOperationException();
   }
}
