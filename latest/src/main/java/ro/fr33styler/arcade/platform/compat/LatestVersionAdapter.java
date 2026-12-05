package ro.fr33styler.arcade.platform.compat;

import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Chunk;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerPickupArrowEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeRegistry;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;
import ro.fr33styler.arcade.engine.config.codec.bukkit.SoundTypeToken;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.integration.IntegrationManager;
import ro.fr33styler.arcade.integration.world.advancedslimepaper.AdvancedSlimePaperIntegration;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.v1_18_r2.V1_18_2PlatformFactory;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.bomblobbers.BombLobbersV1_18_2TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.miniwalls.MiniWallsV1_18_2EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_18_r2.entity.prophunt.PropHuntV1_18_2PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.V1_19_4PlatformFactory;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.bomblobbers.BombLobbersV1_19_4TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.miniwalls.MiniWallsV1_19_4EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_19_r3.entity.prophunt.PropHuntV1_19_4PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.V1_20_6PlatformFactory;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.bomblobbers.BombLobbersV1_20_6TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.miniwalls.MiniWallsV1_20_6EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_20_r4.entity.prophunt.PropHuntV1_20_6PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.V1_21_11PlatformFactory;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.bomblobbers.BombLobbersV1_21_11TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.miniwalls.MiniWallsV1_21_11EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_21_r7.entity.prophunt.PropHuntV1_21_11PropFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.V26_1PlatformFactory;
import ro.fr33styler.arcade.platform.v26_1.entity.bomblobbers.BombLobbersV26_1TntFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.entity.miniwalls.MiniWallsV26_1EntityFactorySelector;
import ro.fr33styler.arcade.platform.v26_1.entity.prophunt.PropHuntV26_1PropFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.V26_2PlatformFactory;
import ro.fr33styler.arcade.platform.v26_2.entity.bomblobbers.BombLobbersV26_2TntFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.entity.miniwalls.MiniWallsV26_2EntityFactorySelector;
import ro.fr33styler.arcade.platform.v26_2.entity.prophunt.PropHuntV26_2PropFactorySelector;
import ro.fr33styler.arcade.platform.version.VersionSelector;

public class LatestVersionAdapter implements VersionAdapter {
   private static final Map<ColoredBlockType, Map<ArcadeColor, Material>> COLORED_MATERIALS = new EnumMap<>(ColoredBlockType.class);
   private static final Map<Material, ArcadeColor> WOOL_COLORS = new IdentityHashMap<>();
   private static final Map<Material, ArcadeColor> BANNER_COLORS = new IdentityHashMap<>();
   private static final Map<Material, Integer> BLOCK_PARTY_COLORS = new IdentityHashMap<>();
   private static final Set<Material> PHYSICS_DEPENDENT_BLOCKS = EnumSet.noneOf(Material.class);
   private static final Set<Material> WALL_ATTACHED_BLOCKS = EnumSet.noneOf(Material.class);
   private static volatile PlayerProfile leftArrowProfile;
   private static volatile PlayerProfile rightArrowProfile;

   static {
      for (ColoredBlockType type : ColoredBlockType.values()) {
         Map<ArcadeColor, Material> byColor = new EnumMap<>(ArcadeColor.class);
         for (ArcadeColor color : ArcadeColor.values()) {
            Material material = Material.valueOf(color.name() + "_" + type.name());
            byColor.put(color, material);
            if (type == ColoredBlockType.WOOL) {
               WOOL_COLORS.put(material, color);
               BLOCK_PARTY_COLORS.put(material, color.ordinal());
            } else if (type == ColoredBlockType.BANNER) {
               BANNER_COLORS.put(material, color);
            } else if (type == ColoredBlockType.TERRACOTTA || type == ColoredBlockType.CONCRETE) {
               BLOCK_PARTY_COLORS.put(material, color.ordinal());
            }
         }
         COLORED_MATERIALS.put(type, byColor);
      }

      PHYSICS_DEPENDENT_BLOCKS.addAll(
         List.of(
            Material.ACACIA_DOOR,
            Material.ACACIA_PRESSURE_PLATE,
            Material.ACACIA_SAPLING,
            Material.ACACIA_SIGN,
            Material.ACTIVATOR_RAIL,
            Material.ALLIUM,
            Material.ATTACHED_MELON_STEM,
            Material.ATTACHED_PUMPKIN_STEM,
            Material.AZURE_BLUET,
            Material.BAMBOO_SAPLING,
            Material.BEETROOTS,
            Material.BELL,
            Material.BIRCH_DOOR,
            Material.BIRCH_PRESSURE_PLATE,
            Material.BIRCH_SAPLING,
            Material.BIRCH_SIGN,
            Material.BROWN_MUSHROOM,
            Material.CAKE,
            Material.CARROTS,
            Material.COMPARATOR,
            Material.CORNFLOWER,
            Material.DANDELION,
            Material.DARK_OAK_DOOR,
            Material.DARK_OAK_PRESSURE_PLATE,
            Material.DARK_OAK_SAPLING,
            Material.DARK_OAK_SIGN,
            Material.DEAD_BUSH,
            Material.DETECTOR_RAIL,
            Material.FERN,
            Material.FIRE,
            Material.GRASS,
            Material.HEAVY_WEIGHTED_PRESSURE_PLATE,
            Material.IRON_DOOR,
            Material.JUNGLE_DOOR,
            Material.JUNGLE_PRESSURE_PLATE,
            Material.JUNGLE_SAPLING,
            Material.JUNGLE_SIGN,
            Material.LANTERN,
            Material.LARGE_FERN,
            Material.LIGHT_WEIGHTED_PRESSURE_PLATE,
            Material.LILAC,
            Material.LILY_OF_THE_VALLEY,
            Material.LILY_PAD,
            Material.MELON_STEM,
            Material.NETHER_PORTAL,
            Material.NETHER_WART,
            Material.OAK_DOOR,
            Material.OAK_PRESSURE_PLATE,
            Material.OAK_SAPLING,
            Material.OAK_SIGN,
            Material.ORANGE_TULIP,
            Material.OXEYE_DAISY,
            Material.PEONY,
            Material.PINK_TULIP,
            Material.POPPY,
            Material.POTATOES,
            Material.POWERED_RAIL,
            Material.PUMPKIN_STEM,
            Material.RAIL,
            Material.REDSTONE_TORCH,
            Material.REDSTONE_WIRE,
            Material.RED_MUSHROOM,
            Material.RED_TULIP,
            Material.REPEATER,
            Material.ROSE_BUSH,
            Material.SNOW,
            Material.SPRUCE_DOOR,
            Material.SPRUCE_PRESSURE_PLATE,
            Material.SPRUCE_SAPLING,
            Material.SPRUCE_SIGN,
            Material.STONE_PRESSURE_PLATE,
            Material.SUNFLOWER,
            Material.SWEET_BERRY_BUSH,
            Material.TALL_GRASS,
            Material.TORCH,
            Material.SAND,
            Material.RED_SAND,
            Material.ANVIL,
            Material.GRAVEL,
            Material.WHEAT,
            Material.WHITE_TULIP,
            Material.WITHER_ROSE,
            Material.CAMPFIRE
         )
      );
      PHYSICS_DEPENDENT_BLOCKS.addAll(COLORED_MATERIALS.get(ColoredBlockType.BANNER).values());
      PHYSICS_DEPENDENT_BLOCKS.addAll(COLORED_MATERIALS.get(ColoredBlockType.CARPET).values());
      PHYSICS_DEPENDENT_BLOCKS.addAll(COLORED_MATERIALS.get(ColoredBlockType.CONCRETE_POWDER).values());

      WALL_ATTACHED_BLOCKS.addAll(
         List.of(
            Material.LADDER,
            Material.OAK_BUTTON,
            Material.SPRUCE_BUTTON,
            Material.ACACIA_BUTTON,
            Material.BIRCH_BUTTON,
            Material.JUNGLE_BUTTON,
            Material.DARK_OAK_BUTTON,
            Material.COCOA,
            Material.OAK_SIGN,
            Material.SPRUCE_SIGN,
            Material.ACACIA_SIGN,
            Material.BIRCH_SIGN,
            Material.JUNGLE_SIGN,
            Material.DARK_OAK_SIGN,
            Material.SPRUCE_TRAPDOOR,
            Material.ACACIA_TRAPDOOR,
            Material.BIRCH_TRAPDOOR,
            Material.JUNGLE_TRAPDOOR,
            Material.DARK_OAK_TRAPDOOR,
            Material.STONE_BUTTON,
            Material.TORCH,
            Material.REDSTONE_TORCH,
            Material.LEVER,
            Material.TRIPWIRE
         )
      );
   }

   private static PlayerProfile createTextureProfile(String name, String url) {
      PlayerProfile profile = Bukkit.createPlayerProfile(name);
      try {
         profile.getTextures().setSkin(URI.create(url).toURL());
      } catch (MalformedURLException ex) {
         ex.printStackTrace();
      }
      return profile;
   }

   @Override
   public boolean isLatestVariant() {
      return true;
   }

   @Override
   public VersionSelector<ServerPlatform> createPlatformSelector() {
      return new VersionSelector<>(
         new V1_18_2PlatformFactory(),
         new V1_19_4PlatformFactory(),
         new V1_20_6PlatformFactory(),
         new V1_21_11PlatformFactory(),
         new V26_1PlatformFactory(),
         new V26_2PlatformFactory()
      );
   }

   @Override
   public VersionSelector<BombLobbersTntFactory> createBombLobbersTntFactorySelector() {
      return new VersionSelector<>(
         new BombLobbersV1_18_2TntFactorySelector(),
         new BombLobbersV1_19_4TntFactorySelector(),
         new BombLobbersV1_20_6TntFactorySelector(),
         new BombLobbersV1_21_11TntFactorySelector(),
         new BombLobbersV26_1TntFactorySelector(),
         new BombLobbersV26_2TntFactorySelector()
      );
   }

   @Override
   public VersionSelector<MiniWallsEntityFactory> createMiniWallsEntityFactorySelector() {
      return new VersionSelector<>(
         new MiniWallsV1_18_2EntityFactorySelector(),
         new MiniWallsV1_19_4EntityFactorySelector(),
         new MiniWallsV1_20_6EntityFactorySelector(),
         new MiniWallsV1_21_11EntityFactorySelector(),
         new MiniWallsV26_1EntityFactorySelector(),
         new MiniWallsV26_2EntityFactorySelector()
      );
   }

   @Override
   public VersionSelector<PropHuntPropFactory> createPropHuntPropFactorySelector() {
      return new VersionSelector<>(
         new PropHuntV1_18_2PropFactorySelector(),
         new PropHuntV1_19_4PropFactorySelector(),
         new PropHuntV1_20_6PropFactorySelector(),
         new PropHuntV1_21_11PropFactorySelector(),
         new PropHuntV26_1PropFactorySelector(),
         new PropHuntV26_2PropFactorySelector()
      );
   }

   @Override
   public VersionSelector<PartyGamesFallingBlockFactory> createPartyGamesFallingBlockFactorySelector() {
      return null;
   }

   @Override
   public void registerVariantTypeTokens(TypeRegistry registry) {
      registry.register(Sound.class, new SoundTypeToken());
      registry.register(ConfiguredSkullSkin.class, new TypeToken() {
         @Override
         public Object serialize(TypeContext ctx, Object value) {
            return ((ConfiguredSkullSkin)value).getUrl();
         }

         @Override
         public Object deserialize(TypeContext ctx, Object value) {
            return new ConfiguredSkullSkin(String.valueOf(value), null);
         }
      });
   }

   @Override
   public void registerVariantGameIntegrations(Object integrationRegistry, Object gameManager) {
      if (integrationRegistry instanceof IntegrationManager manager && gameManager instanceof AbstractGameManager gm) {
         manager.register(new AdvancedSlimePaperIntegration(gm));
      }
   }

   @Override
   public void registerCommand(Plugin plugin, ServerPlatform platform, Command command, boolean useBrigadier) {
      if (useBrigadier) {
         platform.registerCommand(command);
         Bukkit.getScheduler().runTask(plugin, () -> BukkitCommands.removeMinecraftAliases(command));
      } else {
         BukkitCommands.registerCommand(command);
      }
   }

   @Override
   public void unregisterCommand(ServerPlatform platform, Command command, boolean useBrigadier) {
      if (useBrigadier) {
         platform.unregisterCommand(command);
      } else {
         BukkitCommands.unregisterCommand(command);
      }
   }

   @Override
   public void setConfigComments(ConfigurationSection section, String key, List<String> comments) {
      section.setComments(key, comments);
   }

   @Override
   public void updatePlayerCommands(Player player) {
      player.updateCommands();
   }

   @Override
   public int getSidebarMaxLineLength(boolean viaBackwardSupport) {
      return viaBackwardSupport ? 16 : 64;
   }

   @Override
   public Material getDefaultLeaveGameMaterial() {
      return Material.RED_BED;
   }

   @Override
   public int getDefaultLeaveGameData() {
      return 0;
   }

   @Override
   public JsonWriter createJsonWriter(Gson gson, Writer writer) throws IOException {
      return gson.newJsonWriter(writer);
   }

   @Override
   public Sound resolveSound(ArcadeSound sound) {
      return switch (sound) {
         case ANVIL_LAND -> Sound.BLOCK_ANVIL_LAND;
         case NOTE_BASEDRUM -> Sound.BLOCK_NOTE_BLOCK_BASEDRUM;
         case NOTE_BASS -> Sound.BLOCK_NOTE_BLOCK_BASS;
         case NOTE_HARP -> Sound.BLOCK_NOTE_BLOCK_HARP;
         case NOTE_HAT -> Sound.BLOCK_NOTE_BLOCK_HAT;
         case NOTE_PLING -> Sound.BLOCK_NOTE_BLOCK_PLING;
         case SNOW_STEP -> Sound.BLOCK_SNOW_STEP;
         case STONE_BUTTON_CLICK_ON -> Sound.BLOCK_STONE_BUTTON_CLICK_ON;
         case ARROW_HIT_PLAYER -> Sound.ENTITY_ARROW_HIT_PLAYER;
         case BLAZE_DEATH -> Sound.ENTITY_BLAZE_DEATH;
         case BLAZE_HURT -> Sound.ENTITY_BLAZE_HURT;
         case CHICKEN_EGG -> Sound.ENTITY_CHICKEN_EGG;
         case ENDERMAN_TELEPORT -> Sound.ENTITY_ENDERMAN_TELEPORT;
         case ENDER_DRAGON_FLAP -> Sound.ENTITY_ENDER_DRAGON_FLAP;
         case ENDER_DRAGON_GROWL -> Sound.ENTITY_ENDER_DRAGON_GROWL;
         case GENERIC_EXPLODE -> Sound.ENTITY_GENERIC_EXPLODE;
         case GHAST_SHOOT -> Sound.ENTITY_GHAST_SHOOT;
         case ITEM_PICKUP -> Sound.ENTITY_ITEM_PICKUP;
         case LIGHTNING_THUNDER -> Sound.ENTITY_LIGHTNING_BOLT_THUNDER;
         case OCELOT_HURT -> Sound.ENTITY_OCELOT_HURT;
         case PLAYER_LEVELUP -> Sound.ENTITY_PLAYER_LEVELUP;
         case VILLAGER_NO -> Sound.ENTITY_VILLAGER_NO;
         case WITHER_DEATH -> Sound.ENTITY_WITHER_DEATH;
         case WITHER_SHOOT -> Sound.ENTITY_WITHER_SHOOT;
         case UI_BUTTON_CLICK -> Sound.UI_BUTTON_CLICK;
      };
   }

   @Override
   public void playSound(Player player, ArcadeSound sound, float volume, float pitch) {
      player.playSound(player.getLocation(), this.resolveSound(sound), volume, pitch);
   }

   @Override
   public void playSound(World world, Location location, ArcadeSound sound, float volume, float pitch) {
      world.playSound(location, this.resolveSound(sound), volume, pitch);
   }

   private Particle resolveParticle(ArcadeParticle particle) {
      return switch (particle) {
         case CLOUD -> Particle.CLOUD;
         case EXPLOSION_LARGE, EXPLOSION_HUGE -> Particle.EXPLOSION_LARGE;
         case FIREWORKS_SPARK -> Particle.FIREWORKS_SPARK;
         case LAVA -> Particle.LAVA;
         case SMOKE_LARGE -> Particle.SMOKE_LARGE;
         case SMOKE_NORMAL -> Particle.SMOKE_NORMAL;
         case HAPPY_VILLAGER -> Particle.VILLAGER_HAPPY;
      };
   }

   @Override
   public void spawnParticle(World world, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra) {
      world.spawnParticle(this.resolveParticle(particle), location, count, offsetX, offsetY, offsetZ, extra);
   }

   @Override
   public void spawnParticle(Player player, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra) {
      player.spawnParticle(this.resolveParticle(particle), location, count, offsetX, offsetY, offsetZ, extra);
   }

   @Override
   public void spawnPropDisguiseParticle(Player player, PropHuntPropFactory factory, Location location) {
      player.spawnParticle((Particle)factory.getDisguiseParticle(), location, 10);
   }

   @Override
   public void playBlockBreakEffect(Location location, Block block) {
      location.getWorld().playEffect(location, Effect.STEP_SOUND, block.getBlockData());
   }

   @Override
   public Material resolveMaterial(ArcadeMaterial material) {
      return switch (material) {
         case PLAYER_HEAD -> Material.PLAYER_HEAD;
         case WITHER_SKELETON_SKULL -> Material.WITHER_SKELETON_SKULL;
         case FIREWORK_STAR -> Material.FIREWORK_STAR;
         case COMPARATOR -> Material.COMPARATOR;
         case CLOCK -> Material.CLOCK;
         case LILY_PAD -> Material.LILY_PAD;
         case RED_BED -> Material.RED_BED;
         case CRAFTING_TABLE -> Material.CRAFTING_TABLE;
         case COBWEB -> Material.COBWEB;
         case OAK_SIGN -> Material.OAK_SIGN;
         case WOODEN_SHOVEL -> Material.WOODEN_SHOVEL;
         case STONE_SHOVEL -> Material.STONE_SHOVEL;
         case IRON_SHOVEL -> Material.IRON_SHOVEL;
         case GOLDEN_SHOVEL -> Material.GOLDEN_SHOVEL;
         case WOODEN_SWORD -> Material.WOODEN_SWORD;
         case WOODEN_AXE -> Material.WOODEN_AXE;
         case GOLDEN_BOOTS -> Material.GOLDEN_BOOTS;
         case CARROT_ON_A_STICK -> Material.CARROT_ON_A_STICK;
         case ENDER_EYE -> Material.ENDER_EYE;
         case ENCHANTING_TABLE -> Material.ENCHANTING_TABLE;
         case GRASS_BLOCK -> Material.GRASS_BLOCK;
         case TALL_GRASS -> Material.TALL_GRASS;
         case POPPY -> Material.POPPY;
         case DANDELION -> Material.DANDELION;
         case OAK_PLANKS -> Material.OAK_PLANKS;
         case OAK_LOG -> Material.OAK_LOG;
         case OAK_SLAB -> Material.OAK_SLAB;
         case OAK_DOOR -> Material.OAK_DOOR;
         case OAK_BUTTON -> Material.OAK_BUTTON;
         case OAK_PRESSURE_PLATE -> Material.OAK_PRESSURE_PLATE;
         case STONE_PRESSURE_PLATE -> Material.STONE_PRESSURE_PLATE;
         case LIGHT_WEIGHTED_PRESSURE_PLATE -> Material.LIGHT_WEIGHTED_PRESSURE_PLATE;
         case HEAVY_WEIGHTED_PRESSURE_PLATE -> Material.HEAVY_WEIGHTED_PRESSURE_PLATE;
         case RAIL -> Material.RAIL;
         case REPEATER -> Material.REPEATER;
         case STICKY_PISTON -> Material.STICKY_PISTON;
         case REDSTONE_TORCH -> Material.REDSTONE_TORCH;
         case SNOWBALL -> Material.SNOWBALL;
         case LIME_DYE -> Material.LIME_DYE;
         case RED_DYE -> Material.RED_DYE;
         case YELLOW_DYE -> Material.YELLOW_DYE;
         case BLUE_DYE -> Material.BLUE_DYE;
         case INK_SAC -> Material.INK_SAC;
         case BONE_MEAL -> Material.BONE_MEAL;
         case OAK_SAPLING -> Material.OAK_SAPLING;
      };
   }

   @Override
   public int resolveLegacyData(ArcadeMaterial material) {
      return 0;
   }

   @Override
   public ItemStack createItemStack(ArcadeMaterial material, int amount) {
      return new ItemStack(this.resolveMaterial(material), amount);
   }

   @Override
   public ItemStack buildItemStack(Material material, int amount, short durability, byte data) {
      return new ItemStack(material, amount);
   }

   @Override
   public Material resolveColoredMaterial(ColoredBlockType type, ArcadeColor color) {
      return COLORED_MATERIALS.get(type).get(color);
   }

   @Override
   public int resolveColoredLegacyData(ColoredBlockType type, ArcadeColor color) {
      return 0;
   }

   @Override
   public ItemStack createColoredItemStack(ColoredBlockType type, ArcadeColor color, int amount) {
      return new ItemStack(this.resolveColoredMaterial(type, color), amount);
   }

   @Override
   public boolean isWoolMaterial(Material material) {
      return WOOL_COLORS.containsKey(material);
   }

   @Override
   public void setColoredBlock(ServerPlatform platform, Block block, ColoredBlockType type, ArcadeColor color) {
      platform.setBlock(block, this.resolveColoredMaterial(type, color));
   }

   @Override
   public void setBlock(ServerPlatform platform, Block block, Material material, int legacyData) {
      platform.setBlock(block, material);
   }

   @Override
   public ArcadeColor readColoredBlock(Block block, ColoredBlockType type) {
      Material mat = block.getType();
      if (type == ColoredBlockType.WOOL) {
         return WOOL_COLORS.get(mat);
      }
      if (type == ColoredBlockType.BANNER) {
         return BANNER_COLORS.get(mat);
      }
      for (Map.Entry<ArcadeColor, Material> entry : COLORED_MATERIALS.get(type).entrySet()) {
         if (entry.getValue() == mat) {
            return entry.getKey();
         }
      }
      return null;
   }

   @Override
   public int readBlockPartyColorIndex(Block block) {
      Integer colorIndex = BLOCK_PARTY_COLORS.get(block.getType());
      return colorIndex == null ? -1 : colorIndex;
   }

   @Override
   public void setBlockPartyBlock(ServerPlatform platform, Block block, int materialTypeOrdinal, ArcadeColor color) {
      ColoredBlockType type = switch (materialTypeOrdinal) {
         case 0 -> ColoredBlockType.TERRACOTTA;
         case 1 -> ColoredBlockType.WOOL;
         default -> ColoredBlockType.CONCRETE;
      };
      platform.setBlock(block, this.resolveColoredMaterial(type, color));
   }

   @Override
   public boolean isWallSign(Block block) {
      return block != null && block.getBlockData() instanceof WallSign;
   }

   @Override
   public boolean isPhysicsDependentBlock(Material material) {
      return PHYSICS_DEPENDENT_BLOCKS.contains(material);
   }

   @Override
   public boolean isWallAttachedBlock(Material material) {
      return WALL_ATTACHED_BLOCKS.contains(material);
   }

   @Override
   public void applyCustomModelData(ItemMeta meta, Integer modelData) {
      meta.setCustomModelData(modelData);
   }

   @Override
   public void setUnbreakable(ItemMeta meta, boolean unbreakable) {
      meta.setUnbreakable(unbreakable);
   }

   @Override
   public void applyPlayerSkullOwner(SkullMeta meta, ServerPlatform platform, Player player) {
      PlayerProfile profile = player.getPlayerProfile();
      if (!profile.getTextures().isEmpty()) {
         meta.setOwnerProfile(profile);
      }
   }

   private static PlayerProfile getLeftArrowProfile() {
      if (leftArrowProfile == null) {
         leftArrowProfile = createTextureProfile(
            "LeftArrow", "https://textures.minecraft.net/texture/bd69e06e5dadfd84e5f3d1c21063f2553b2fa945ee1d4d7152fdc5425bc12a9"
         );
      }
      return leftArrowProfile;
   }

   private static PlayerProfile getRightArrowProfile() {
      if (rightArrowProfile == null) {
         rightArrowProfile = createTextureProfile(
            "RightArrow", "https://textures.minecraft.net/texture/19bf3292e126a105b54eba713aa1b152d541a1d8938829c56364d178ed22bf"
         );
      }
      return rightArrowProfile;
   }

   @Override
   public void applyArrowSkullTexture(SkullMeta meta, ServerPlatform platform, boolean rightArrow) {
      PlayerProfile profile = rightArrow ? getRightArrowProfile() : getLeftArrowProfile();
      if (!profile.getTextures().isEmpty()) {
         meta.setOwnerProfile(profile);
      }
   }

   @Override
   public void applyConfiguredSkullTexture(SkullMeta meta, ServerPlatform platform, String profileName, Object urlOrSkinTexture) {
      String url = urlOrSkinTexture instanceof ConfiguredSkullSkin skin ? skin.getUrl() : (urlOrSkinTexture instanceof String s ? s : null);
      if (url != null && !url.isEmpty()) {
         PlayerProfile profile = createTextureProfile(profileName, url);
         if (!profile.getTextures().isEmpty()) {
            meta.setOwnerProfile(profile);
         }
      }
   }

   @Override
   public GameBossBar createBossBar(ServerPlatform platform, String title, BossBarColor color) {
      BossBar bar = Bukkit.createBossBar(title, color == BossBarColor.PINK ? BarColor.PINK : BarColor.WHITE, BarStyle.SOLID);
      return new GameBossBar() {
         @Override
         public void setTitle(String text) {
            bar.setTitle(text);
         }

         @Override
         public void setColor(BossBarColor barColor) {
            bar.setColor(barColor == BossBarColor.PINK ? BarColor.PINK : BarColor.WHITE);
         }

         @Override
         public void setProgress(double progress) {
            bar.setProgress(progress);
         }

         @Override
         public void setVisible(boolean visible) {
            bar.setVisible(visible);
         }

         @Override
         public void addPlayer(Player player) {
            bar.addPlayer(player);
         }

         @Override
         public void removePlayer(Player player) {
            bar.removePlayer(player);
         }

         @Override
         public void removeAll() {
            bar.removeAll();
         }
      };
   }

   @Override
   public Objective registerDummyObjective(Scoreboard scoreboard, String name, String displayName) {
      return scoreboard.registerNewObjective(name, "dummy", displayName);
   }

   @Override
   public void setTeamColor(Team team, ChatColor color) {
      team.setColor(color);
   }

   private OptionStatus toOptionStatus(TeamRule rule) {
      return switch (rule) {
         case ALWAYS -> OptionStatus.ALWAYS;
         case NEVER -> OptionStatus.NEVER;
         case FOR_OTHER_TEAMS -> OptionStatus.FOR_OTHER_TEAMS;
         case FOR_OWN_TEAM -> OptionStatus.FOR_OWN_TEAM;
      };
   }

   @Override
   public void applyTeamNameTagVisibility(Team team, TeamRule rule) {
      team.setOption(Option.NAME_TAG_VISIBILITY, this.toOptionStatus(rule));
   }

   @Override
   public void applyTeamCollisionRule(Team team, TeamRule rule) {
      team.setOption(Option.COLLISION_RULE, this.toOptionStatus(rule));
   }

   @Override
   public void sendActionBar(ServerPlatform platform, Player player, String message) {
      player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(message));
   }

   @Override
   public void sendTitle(ServerPlatform platform, Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
      player.sendTitle(title, subtitle, fadeIn, stay, fadeOut);
   }

   @Override
   public void sendHeaderAndFooter(ServerPlatform platform, Player player, String header, String footer) {
      player.setPlayerListHeaderFooter(header, footer);
   }

   @Override
   public void showPlayer(Plugin plugin, Player viewer, Player target) {
      viewer.showPlayer(plugin, target);
   }

   @Override
   public void hidePlayer(Plugin plugin, Player viewer, Player target) {
      viewer.hidePlayer(plugin, target);
   }

   @Override
   public ItemStack getMainHandItem(ServerPlatform platform, Player player) {
      return player.getInventory().getItemInMainHand();
   }

   @Override
   public void setMainHandItem(ServerPlatform platform, Player player, ItemStack item) {
      player.getInventory().setItemInMainHand(item);
   }

   @Override
   public ItemStack getOffHandItem(ServerPlatform platform, Player player) {
      return player.getInventory().getItemInOffHand();
   }

   @Override
   public void setOffHandItem(ServerPlatform platform, Player player, ItemStack item) {
      player.getInventory().setItemInOffHand(item);
   }

   @Override
   public ItemStack[] getStorageContents(Player player) {
      return player.getInventory().getStorageContents();
   }

   @Override
   public void setStorageContents(Player player, ItemStack[] contents) {
      player.getInventory().setStorageContents(contents);
   }

   @Override
   public double getMaxHealth(Player player) {
      return player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue();
   }

   @Override
   public void setMaxHealth(Player player, double maxHealth) {
      player.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(maxHealth);
   }

   @Override
   public double getAttackSpeed(Player player) {
      return player.getAttribute(Attribute.GENERIC_ATTACK_SPEED).getBaseValue();
   }

   @Override
   public void setAttackSpeed(Player player, double attackSpeed) {
      player.getAttribute(Attribute.GENERIC_ATTACK_SPEED).setBaseValue(attackSpeed);
   }

   @Override
   public void setMovementSpeed(ServerPlatform platform, LivingEntity entity, double speed) {
      entity.getAttribute(Attribute.GENERIC_MOVEMENT_SPEED).setBaseValue(speed);
   }

   @Override
   public void setCollidable(ServerPlatform platform, Player player, boolean collidable) {
      player.setCollidable(collidable);
   }

   @Override
   public void setLivingCollidable(LivingEntity entity, boolean collidable) {
      entity.setCollidable(collidable);
   }

   @Override
   public Enchantment getInfinityEnchantment() {
      return Enchantment.getByKey(NamespacedKey.minecraft("infinity"));
   }

   @Override
   public Enchantment getPowerEnchantment() {
      return Enchantment.getByKey(NamespacedKey.minecraft("power"));
   }

   @Override
   public Material[] getDefaultPropHuntTools() {
      return new Material[]{Material.WOODEN_SWORD, Material.WOODEN_SHOVEL, Material.WOODEN_AXE, Material.STONE_PICKAXE, Material.STONE_AXE, Material.STONE_SWORD};
   }

   @Override
   public Material[] getDefaultPropHuntBlocks() {
      return new Material[]{
         Material.TNT,
         Material.BOOKSHELF,
         Material.ANVIL,
         Material.FLOWER_POT,
         Material.COAL_ORE,
         Material.OAK_LOG,
         Material.OAK_PLANKS,
         Material.JUNGLE_LOG,
         Material.JUNGLE_PLANKS,
         Material.DARK_OAK_LOG,
         Material.DARK_OAK_PLANKS,
         Material.NOTE_BLOCK,
         Material.JUKEBOX,
         Material.EMERALD_BLOCK,
         Material.CRAFTING_TABLE,
         Material.ENCHANTING_TABLE
      };
   }

   @Override
   public void setInvulnerable(ServerPlatform platform, Entity entity, boolean invulnerable) {
      entity.setInvulnerable(invulnerable);
   }

   @Override
   public void detonateFirework(ServerPlatform platform, Firework firework) {
      firework.detonate();
   }

   @Override
   public boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEvent event) {
      return event.getHand() == EquipmentSlot.HAND;
   }

   @Override
   public boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEntityEvent event) {
      return event.getHand() == EquipmentSlot.HAND;
   }

   @Override
   public boolean isCrammingDamage(ServerPlatform platform, EntityDamageEvent event) {
      return event.getCause() == DamageCause.CRAMMING;
   }

   @Override
   public PotionEffect createPotionEffect(PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
      return new PotionEffect(type, duration, amplifier, ambient, particles, icon);
   }

   @Override
   public void registerExtraActionListeners(Plugin plugin, Predicate<Entity> onItemPickup, Predicate<Player> onArrowPickup, Predicate<Player> onSwapHand) {
      plugin.getServer().getPluginManager().registerEvents(new Listener() {
         @EventHandler
         public void onSwapHandItems(PlayerSwapHandItemsEvent event) {
            if (onSwapHand.test(event.getPlayer())) {
               event.setCancelled(true);
            }
         }

         @EventHandler
         public void onEntityPickupItem(EntityPickupItemEvent event) {
            if (onItemPickup.test(event.getEntity())) {
               event.setCancelled(true);
            }
         }

         @EventHandler
         public void onPlayerPickupArrow(PlayerPickupArrowEvent event) {
            if (onArrowPickup.test(event.getPlayer())) {
               event.setCancelled(true);
            }
         }
      }, plugin);
   }

   @Override
   public void registerSwapHandListener(Plugin plugin, ServerPlatform platform, Function<Player, Boolean> handler) {
      // Handled via PlayerSwapHandItemsEvent on latest versions
   }

   @Override
   public void unregisterSwapHandListener() {
   }

   @Override
   public void registerItemPickupListener(Plugin plugin, BiPredicate<Player, Item> onPickup) {
      plugin.getServer().getPluginManager().registerEvents(new Listener() {
         @EventHandler
         public void onEntityPickupItem(EntityPickupItemEvent event) {
            if (event.getEntity() instanceof Player player && onPickup.test(player, event.getItem())) {
               event.setCancelled(true);
            }
         }
      }, plugin);
   }

   @Override
   public boolean isTaskCancelled(BukkitTask task) {
      return task.isCancelled();
   }

   @Override
   public void ensureJdbcDriverLoaded(String driverClassName) {
   }

   @Override
   public boolean isSpleggEggSpawnOffset() {
      return true;
   }

   @Override
   public Entity getProjectileHitEntity(ProjectileHitEvent event) {
      return event.getHitEntity();
   }

   @Override
   public Block getProjectileHitBlock(ProjectileHitEvent event) {
      return event.getHitBlock();
   }

   @Override
   public void configureMiniWallsWither(Wither wither, String teamFormattedName) {
      wither.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(100.0);
   }

   @Override
   public void loadArenaChunk(Plugin plugin, Chunk chunk) {
      chunk.addPluginChunkTicket(plugin);
   }

   @Override
   public void unloadArenaChunk(Plugin plugin, Chunk chunk) {
      chunk.removePluginChunkTicket(plugin);
   }

   @Override
   public boolean isColoredItemStack(ItemStack item, ColoredBlockType type, ArcadeColor color) {
      return item != null && item.getType() == this.resolveColoredMaterial(type, color);
   }

   @Override
   public boolean isPlayerHeadMaterial(Material material) {
      return material == Material.PLAYER_HEAD;
   }

   @Override
   public boolean isLegacyMiniWallsWitherArrowGuard() {
      return false;
   }

   @Override
   public boolean isLegacyPigFishingGuard() {
      return false;
   }

   @Override
   public Entity spawnTrampolinoMarker(
      Location location, ArcadeColor colorOrNull, String label, ServerPlatform platform, PartyGamesFallingBlockFactory fallingBlockFactory
   ) {
      Material material = colorOrNull == null ? Material.COBWEB : this.resolveColoredMaterial(ColoredBlockType.WOOL, colorOrNull);
      FallingBlock fallingBlock = location.getWorld().spawnFallingBlock(location, material.createBlockData());
      fallingBlock.setGravity(false);
      fallingBlock.setTicksLived(1);
      fallingBlock.setDropItem(false);
      fallingBlock.setInvulnerable(true);
      fallingBlock.setCustomName(label);
      fallingBlock.setCustomNameVisible(true);
      return fallingBlock;
   }

   @Override
   public void tickTrampolinoMarkers(Collection<Entity> markers) {
      for (Entity entity : markers) {
         entity.setTicksLived(1);
      }
   }

   @Override
   public void removeTrampolinoMarker(Entity marker) {
      marker.remove();
   }

   @Override
   public String getTrampolinoMarkerLabel(Entity marker) {
      return marker.getCustomName();
   }

   @Override
   public Set<Material> getDefaultMiniWallsItemDropBlacklist() {
      return new HashSet<>(
         Set.of(
            Material.BLACK_CARPET,
            Material.BLUE_CARPET,
            Material.BROWN_CARPET,
            Material.CYAN_CARPET,
            Material.GRAY_CARPET,
            Material.GREEN_CARPET,
            Material.LIGHT_BLUE_CARPET,
            Material.LIGHT_GRAY_CARPET,
            Material.LIME_CARPET,
            Material.MAGENTA_CARPET,
            Material.ORANGE_CARPET,
            Material.PINK_CARPET,
            Material.PURPLE_CARPET,
            Material.RED_CARPET,
            Material.WHITE_CARPET,
            Material.YELLOW_CARPET,
            Material.LADDER,
            Material.JUNGLE_SAPLING,
            Material.ACACIA_SAPLING,
            Material.BIRCH_SAPLING,
            Material.BAMBOO_SAPLING,
            Material.OAK_SAPLING,
            Material.DARK_OAK_SAPLING
         )
      );
   }

   @Override
   public void spawnFallingBlock(Location location, Block block) {
      location.getWorld().spawnFallingBlock(location, block.getBlockData());
   }

   @Override
   public void copyPlayerEquipment(Player source, LivingEntity target) {
      target.setSilent(true);
      target.getEquipment().clear();
      target.getEquipment().setArmorContents(source.getInventory().getArmorContents());
      target.getEquipment().setItemInMainHand(source.getInventory().getItemInMainHand());
      target.getEquipment().setItemInOffHand(source.getInventory().getItemInOffHand());
   }

   @Override
   public Entity getSingleVehiclePassenger(Entity vehicle) {
      List<Entity> passengers = vehicle.getPassengers();
      return passengers.size() == 1 ? passengers.get(0) : null;
   }

   @Override
   public void setVehiclePassenger(Entity vehicle, Entity passenger) {
      vehicle.addPassenger(passenger);
   }
}
