package ro.fr33styler.arcade.platform.compat;

import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.ChatColor;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeRegistry;
import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.version.VersionSelector;

public interface VersionAdapter {
   boolean isLatestVariant();

   // Selectors & variant registrations
   VersionSelector<ServerPlatform> createPlatformSelector();

   VersionSelector<BombLobbersTntFactory> createBombLobbersTntFactorySelector();

   VersionSelector<MiniWallsEntityFactory> createMiniWallsEntityFactorySelector();

   VersionSelector<PropHuntPropFactory> createPropHuntPropFactorySelector();

   VersionSelector<PartyGamesFallingBlockFactory> createPartyGamesFallingBlockFactorySelector();

   void registerVariantTypeTokens(TypeRegistry registry);

   void registerVariantGameIntegrations(Object integrationRegistry, Object gameManager);

   // Commands & Config
   void registerCommand(Plugin plugin, ServerPlatform platform, Command command, boolean useBrigadier);

   void unregisterCommand(ServerPlatform platform, Command command, boolean useBrigadier);

   void setConfigComments(ConfigurationSection section, String key, List<String> comments);

   void updatePlayerCommands(Player player);

   int getSidebarMaxLineLength(boolean viaBackwardSupport);

   Material getDefaultLeaveGameMaterial();

   int getDefaultLeaveGameData();

   JsonWriter createJsonWriter(Gson gson, Writer writer) throws IOException;

   // Audio & Particles
   Sound resolveSound(ArcadeSound sound);

   void playSound(Player player, ArcadeSound sound, float volume, float pitch);

   void playSound(World world, Location location, ArcadeSound sound, float volume, float pitch);

   void spawnParticle(World world, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra);

   default void spawnParticle(World world, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ) {
      this.spawnParticle(world, particle, location, count, offsetX, offsetY, offsetZ, 0.0);
   }

   default void spawnParticle(World world, ArcadeParticle particle, Location location, int count) {
      this.spawnParticle(world, particle, location, count, 0.0, 0.0, 0.0, 0.0);
   }

   void spawnParticle(Player player, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra);

   default void spawnParticle(Player player, ArcadeParticle particle, Location location, int count) {
      this.spawnParticle(player, particle, location, count, 0.0, 0.0, 0.0, 0.0);
   }

   void spawnPropDisguiseParticle(Player player, PropHuntPropFactory factory, Location location);

   void playBlockBreakEffect(Location location, Block block);

   // Items, Materials, Skulls & Blocks
   Material resolveMaterial(ArcadeMaterial material);

   int resolveLegacyData(ArcadeMaterial material);

   ItemStack createItemStack(ArcadeMaterial material, int amount);

   ItemStack buildItemStack(Material material, int amount, short durability, byte data);

   Material resolveColoredMaterial(ColoredBlockType type, ArcadeColor color);

   int resolveColoredLegacyData(ColoredBlockType type, ArcadeColor color);

   ItemStack createColoredItemStack(ColoredBlockType type, ArcadeColor color, int amount);

   boolean isWoolMaterial(Material material);

   void setColoredBlock(ServerPlatform platform, Block block, ColoredBlockType type, ArcadeColor color);

   void setBlock(ServerPlatform platform, Block block, Material material, int legacyData);

   ArcadeColor readColoredBlock(Block block, ColoredBlockType type);

   int readBlockPartyColorIndex(Block block);

   void setBlockPartyBlock(ServerPlatform platform, Block block, int materialTypeOrdinal, ArcadeColor color);

   boolean isWallSign(Block block);

   boolean isPhysicsDependentBlock(Material material);

   boolean isWallAttachedBlock(Material material);

   void applyCustomModelData(ItemMeta meta, Integer modelData);

   void setUnbreakable(ItemMeta meta, boolean unbreakable);

   void applyPlayerSkullOwner(SkullMeta meta, ServerPlatform platform, Player player);

   void applyArrowSkullTexture(SkullMeta meta, ServerPlatform platform, boolean rightArrow);

   void applyConfiguredSkullTexture(SkullMeta meta, ServerPlatform platform, String profileName, Object urlOrSkinTexture);

   // Scoreboard, BossBar & Chat
   GameBossBar createBossBar(ServerPlatform platform, String title, BossBarColor color);

   Objective registerDummyObjective(Scoreboard scoreboard, String name, String displayName);

   void setTeamColor(Team team, ChatColor color);

   void applyTeamNameTagVisibility(Team team, TeamRule rule);

   void applyTeamCollisionRule(Team team, TeamRule rule);

   void sendActionBar(ServerPlatform platform, Player player, String message);

   void sendTitle(ServerPlatform platform, Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut);

   void sendHeaderAndFooter(ServerPlatform platform, Player player, String header, String footer);

   // Players, Entities, Inventory & Listeners
   void showPlayer(Plugin plugin, Player viewer, Player target);

   void hidePlayer(Plugin plugin, Player viewer, Player target);

   ItemStack getMainHandItem(ServerPlatform platform, Player player);

   void setMainHandItem(ServerPlatform platform, Player player, ItemStack item);

   ItemStack getOffHandItem(ServerPlatform platform, Player player);

   void setOffHandItem(ServerPlatform platform, Player player, ItemStack item);

   ItemStack[] getStorageContents(Player player);

   void setStorageContents(Player player, ItemStack[] contents);

   double getMaxHealth(Player player);

   void setMaxHealth(Player player, double maxHealth);

   double getAttackSpeed(Player player);

   void setAttackSpeed(Player player, double attackSpeed);

   void setMovementSpeed(ServerPlatform platform, LivingEntity entity, double speed);

   void setCollidable(ServerPlatform platform, Player player, boolean collidable);

   void setLivingCollidable(LivingEntity entity, boolean collidable);

   Enchantment getInfinityEnchantment();

   Enchantment getPowerEnchantment();

   Material[] getDefaultPropHuntTools();

   Material[] getDefaultPropHuntBlocks();

   void setInvulnerable(ServerPlatform platform, Entity entity, boolean invulnerable);

   void detonateFirework(ServerPlatform platform, Firework firework);

   boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEvent event);

   boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEntityEvent event);

   boolean isCrammingDamage(ServerPlatform platform, EntityDamageEvent event);

   PotionEffect createPotionEffect(PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon);

   void registerExtraActionListeners(Plugin plugin, Predicate<Entity> onItemPickup, Predicate<Player> onArrowPickup, Predicate<Player> onSwapHand);

   void registerSwapHandListener(Plugin plugin, ServerPlatform platform, Function<Player, Boolean> handler);

   void unregisterSwapHandListener();

   void registerItemPickupListener(Plugin plugin, BiPredicate<Player, Item> onPickup);

   boolean isTaskCancelled(BukkitTask task);

   void ensureJdbcDriverLoaded(String driverClassName) throws ClassNotFoundException;

   // Game-specific version quirks
   boolean isSpleggEggSpawnOffset();

   Entity getProjectileHitEntity(ProjectileHitEvent event);

   Block getProjectileHitBlock(ProjectileHitEvent event);

   void configureMiniWallsWither(Wither wither, String teamFormattedName);

   void loadArenaChunk(Plugin plugin, Chunk chunk);

   void unloadArenaChunk(Plugin plugin, Chunk chunk);

   boolean isColoredItemStack(ItemStack item, ColoredBlockType type, ArcadeColor color);

   boolean isPlayerHeadMaterial(Material material);

   boolean isLegacyMiniWallsWitherArrowGuard();

   boolean isLegacyPigFishingGuard();

   Entity spawnTrampolinoMarker(Location location, ArcadeColor colorOrNull, String label, ServerPlatform platform, PartyGamesFallingBlockFactory fallingBlockFactory);

   void tickTrampolinoMarkers(Collection<Entity> markers);

   void removeTrampolinoMarker(Entity marker);

   String getTrampolinoMarkerLabel(Entity marker);

   Set<Material> getDefaultMiniWallsItemDropBlacklist();

   void spawnFallingBlock(Location location, Block block);

   void copyPlayerEquipment(Player source, LivingEntity target);

   Entity getSingleVehiclePassenger(Entity vehicle);

   void setVehiclePassenger(Entity vehicle, Entity passenger);
}
