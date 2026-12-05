package ro.fr33styler.arcade.platform.compat;

import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.ChatColor;
import org.bukkit.Chunk;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.BlockIterator;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeContext;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeRegistry;
import ro.fr33styler.arcade.api.engine.config.serialize.type.TypeToken;
import ro.fr33styler.arcade.game.bomblobbers.platform.BombLobbersTntFactory;
import ro.fr33styler.arcade.game.miniwalls.platform.MiniWallsEntityFactory;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesFallingBlockFactory;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesV1_12_2FallingBlockFactorySelector;
import ro.fr33styler.arcade.game.partygames.platform.PartyGamesV1_8_8FallingBlockFactorySelector;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntPropFactory;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.bossbar.LegacyBossBar;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;
import ro.fr33styler.arcade.platform.legacy.input.SwapHandListener;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.platform.v1_12_r1.V1_12_2PlatformFactory;
import ro.fr33styler.arcade.platform.v1_12_r1.entity.bomblobbers.BombLobbersV1_12_2TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_12_r1.entity.miniwalls.MiniWallsV1_12_2EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_12_r1.entity.prophunt.PropHuntV1_12_2PropFactorySelector;
import ro.fr33styler.arcade.platform.v1_8_r3.V1_8_8PlatformFactory;
import ro.fr33styler.arcade.platform.v1_8_r3.entity.bomblobbers.BombLobbersV1_8_8TntFactorySelector;
import ro.fr33styler.arcade.platform.v1_8_r3.entity.miniwalls.MiniWallsV1_8_8EntityFactorySelector;
import ro.fr33styler.arcade.platform.v1_8_r3.entity.prophunt.PropHuntV1_8_8PropFactorySelector;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.platform.version.VersionSelector;

public class LegacyVersionAdapter implements VersionAdapter {
   private static final Set<Material> PHYSICS_DEPENDENT_BLOCKS = EnumSet.noneOf(Material.class);
   private static final Set<Material> WALL_ATTACHED_BLOCKS = EnumSet.noneOf(Material.class);
   private static final SkinTexture LEFT_ARROW_SKIN = new SkinTexture(
      "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmQ2OWUwNmU1ZGFkZmQ4NGU1ZjNkMWMyMTA2M2YyNTUzYjJmYTk0NWVlMWQ0ZDcxNTJmZGM1NDI1YmMxMmE5In19fQ=="
   );
   private static final SkinTexture RIGHT_ARROW_SKIN = new SkinTexture(
      "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTliZjMyOTJlMTI2YTEwNWI1NGViYTcxM2FhMWIxNTJkNTQxYTFkODkzODgyOWM1NjM2NGQxNzhlZDIyYmYifX19"
   );

   private SwapHandListener swapHandListener;

   static {
      PHYSICS_DEPENDENT_BLOCKS.addAll(
         List.of(
            Material.ACACIA_DOOR,
            Material.WOOD_PLATE,
            Material.STONE_PLATE,
            Material.GOLD_PLATE,
            Material.IRON_PLATE,
            Material.CARPET,
            Material.SAPLING,
            Material.DEAD_BUSH,
            Material.SIGN,
            Material.SIGN_POST,
            Material.WALL_SIGN,
            Material.ACTIVATOR_RAIL,
            Material.MELON_STEM,
            Material.PUMPKIN_STEM,
            Material.BIRCH_DOOR,
            Material.BROWN_MUSHROOM,
            Material.CAKE,
            Material.REDSTONE_COMPARATOR_ON,
            Material.REDSTONE_COMPARATOR_OFF,
            Material.DARK_OAK_DOOR,
            Material.DETECTOR_RAIL,
            Material.FIRE,
            Material.GRASS,
            Material.IRON_DOOR,
            Material.JUNGLE_DOOR,
            Material.WATER_LILY,
            Material.WOOD_DOOR,
            Material.POWERED_RAIL,
            Material.RAILS,
            Material.REDSTONE_WIRE,
            Material.RED_MUSHROOM,
            Material.SNOW,
            Material.SPRUCE_DOOR,
            Material.LONG_GRASS,
            Material.TORCH,
            Material.SAND,
            Material.ANVIL,
            Material.GRAVEL,
            Material.WHEAT,
            Material.RED_ROSE,
            Material.BANNER
         )
      );

      WALL_ATTACHED_BLOCKS.addAll(
         List.of(
            Material.LADDER,
            Material.WOOD_BUTTON,
            Material.COCOA,
            Material.WALL_SIGN,
            Material.TRAP_DOOR,
            Material.STONE_BUTTON,
            Material.TORCH,
            Material.REDSTONE_TORCH_ON,
            Material.REDSTONE_TORCH_OFF,
            Material.LEVER,
            Material.TRIPWIRE
         )
      );
   }

   @Override
   public boolean isLatestVariant() {
      return false;
   }

   @Override
   public VersionSelector<ServerPlatform> createPlatformSelector() {
      return new VersionSelector<>(new V1_8_8PlatformFactory(), new V1_12_2PlatformFactory());
   }

   @Override
   public VersionSelector<BombLobbersTntFactory> createBombLobbersTntFactorySelector() {
      return new VersionSelector<>(new BombLobbersV1_8_8TntFactorySelector(), new BombLobbersV1_12_2TntFactorySelector());
   }

   @Override
   public VersionSelector<MiniWallsEntityFactory> createMiniWallsEntityFactorySelector() {
      return new VersionSelector<>(new MiniWallsV1_8_8EntityFactorySelector(), new MiniWallsV1_12_2EntityFactorySelector());
   }

   @Override
   public VersionSelector<PropHuntPropFactory> createPropHuntPropFactorySelector() {
      return new VersionSelector<>(new PropHuntV1_8_8PropFactorySelector(), new PropHuntV1_12_2PropFactorySelector());
   }

   @Override
   public VersionSelector<PartyGamesFallingBlockFactory> createPartyGamesFallingBlockFactorySelector() {
      return new VersionSelector<>(new PartyGamesV1_8_8FallingBlockFactorySelector(), new PartyGamesV1_12_2FallingBlockFactorySelector());
   }

   @Override
   public void registerVariantTypeTokens(TypeRegistry registry) {
      registry.register(ConfiguredSkullSkin.class, new TypeToken() {
         @Override
         public Object serialize(TypeContext ctx, Object value) {
            return ctx.getRegistry().get(SkinTexture.class, "skin").serialize(ctx, ((ConfiguredSkullSkin)value).getSkinTexture());
         }

         @Override
         public Object deserialize(TypeContext ctx, Object value) {
            SkinTexture skin = (SkinTexture)ctx.getRegistry().get(SkinTexture.class, "skin").deserialize(ctx, value);
            return new ConfiguredSkullSkin(null, skin);
         }
      });
   }

   @Override
   public void registerVariantGameIntegrations(Object integrationRegistry, Object gameManager) {
   }

   @Override
   public void registerCommand(Plugin plugin, ServerPlatform platform, Command command, boolean useBrigadier) {
      BukkitCommands.registerCommand(command, true);
   }

   @Override
   public void unregisterCommand(ServerPlatform platform, Command command, boolean useBrigadier) {
      BukkitCommands.unregisterCommand(command);
   }

   @Override
   public void setConfigComments(ConfigurationSection section, String key, List<String> comments) {
   }

   @Override
   public void updatePlayerCommands(Player player) {
   }

   @Override
   public int getSidebarMaxLineLength(boolean viaBackwardSupport) {
      return 16;
   }

   @Override
   public Material getDefaultLeaveGameMaterial() {
      return Material.BED;
   }

   @Override
   public int getDefaultLeaveGameData() {
      return ServerVersion.MAJOR_VERSION == 8 ? 0 : 14;
   }

   @Override
   public JsonWriter createJsonWriter(Gson gson, Writer writer) {
      return new JsonWriter(writer);
   }

   @Override
   public Sound resolveSound(ArcadeSound sound) {
      return switch (sound) {
         case ANVIL_LAND -> LegacySounds.ANVIL_LAND;
         case NOTE_BASEDRUM -> LegacySounds.NOTE_BASS_DRUM;
         case NOTE_BASS -> LegacySounds.NOTE_BASS;
         case NOTE_HARP -> LegacySounds.NOTE_PIANO;
         case NOTE_HAT -> LegacySounds.NOTE_STICKS;
         case NOTE_PLING -> LegacySounds.NOTE_PLING;
         case SNOW_STEP -> LegacySounds.STEP_SNOW;
         case STONE_BUTTON_CLICK_ON, UI_BUTTON_CLICK -> LegacySounds.CLICK;
         case ARROW_HIT_PLAYER -> LegacySounds.SUCCESSFUL_HIT;
         case BLAZE_DEATH -> LegacySounds.BLAZE_DEATH;
         case BLAZE_HURT -> LegacySounds.BLAZE_HIT;
         case CHICKEN_EGG -> LegacySounds.CHICKEN_EGG_POP;
         case ENDERMAN_TELEPORT -> LegacySounds.ENDERMAN_TELEPORT;
         case ENDER_DRAGON_FLAP -> LegacySounds.ENDERDRAGON_WINGS;
         case ENDER_DRAGON_GROWL -> LegacySounds.ENDERDRAGON_GROWL;
         case GENERIC_EXPLODE -> LegacySounds.EXPLODE;
         case GHAST_SHOOT -> LegacySounds.GHAST_FIREBALL;
         case ITEM_PICKUP -> LegacySounds.ITEM_PICKUP;
         case LIGHTNING_THUNDER -> LegacySounds.AMBIENCE_THUNDER;
         case OCELOT_HURT -> LegacySounds.CAT_HIT;
         case PLAYER_LEVELUP -> LegacySounds.LEVEL_UP;
         case VILLAGER_NO -> LegacySounds.VILLAGER_NO;
         case WITHER_DEATH -> LegacySounds.WITHER_DEATH;
         case WITHER_SHOOT -> LegacySounds.WITHER_SHOOT;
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

   private Effect resolveEffect(ArcadeParticle particle) {
      return switch (particle) {
         case CLOUD -> Effect.CLOUD;
         case EXPLOSION_LARGE -> Effect.EXPLOSION_LARGE;
         case EXPLOSION_HUGE -> Effect.EXPLOSION_HUGE;
         case FIREWORKS_SPARK -> Effect.FIREWORKS_SPARK;
         case LAVA -> Effect.LAVA_POP;
         case SMOKE_LARGE -> Effect.PARTICLE_SMOKE;
         case SMOKE_NORMAL -> Effect.SMOKE;
         case HAPPY_VILLAGER -> Effect.HAPPY_VILLAGER;
      };
   }

   @Override
   public void spawnParticle(World world, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra) {
      Effect effect = this.resolveEffect(particle);
      if (particle == ArcadeParticle.LAVA) {
         world.playEffect(location, effect, 3);
      } else if (particle == ArcadeParticle.EXPLOSION_HUGE) {
         world.playEffect(location, effect, count);
      } else if (particle == ArcadeParticle.EXPLOSION_LARGE) {
         world.playEffect(location, effect, count);
      } else {
         world.spigot().playEffect(location, effect, 0, 0, (float)offsetX, (float)offsetY, (float)offsetZ, (float)extra, count, 35);
      }
   }

   @Override
   public void spawnParticle(Player player, ArcadeParticle particle, Location location, int count, double offsetX, double offsetY, double offsetZ, double extra) {
      Effect effect = this.resolveEffect(particle);
      if (particle == ArcadeParticle.EXPLOSION_HUGE || particle == ArcadeParticle.EXPLOSION_LARGE) {
         player.playEffect(location, effect, count);
      } else {
         player.spigot().playEffect(location, effect, 0, 0, (float)offsetX, (float)offsetY, (float)offsetZ, (float)extra, count, 15);
      }
   }

   @Override
   public void spawnPropDisguiseParticle(Player player, PropHuntPropFactory factory, Location location) {
      player.spigot().playEffect(location, Effect.HAPPY_VILLAGER, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F, 30, 15);
   }

   @Override
   public void playBlockBreakEffect(Location location, Block block) {
      location.getWorld().playEffect(location, Effect.STEP_SOUND, block.getType());
   }

   @Override
   public Material resolveMaterial(ArcadeMaterial material) {
      return switch (material) {
         case PLAYER_HEAD, WITHER_SKELETON_SKULL -> Material.SKULL_ITEM;
         case FIREWORK_STAR -> Material.FIREWORK_CHARGE;
         case COMPARATOR -> Material.REDSTONE_COMPARATOR;
         case CLOCK -> Material.WATCH;
         case LILY_PAD -> Material.WATER_LILY;
         case RED_BED -> Material.BED;
         case CRAFTING_TABLE -> Material.WORKBENCH;
         case COBWEB -> Material.WEB;
         case OAK_SIGN -> Material.SIGN;
         case WOODEN_SHOVEL -> Material.WOOD_SPADE;
         case STONE_SHOVEL -> Material.STONE_SPADE;
         case IRON_SHOVEL -> Material.IRON_SPADE;
         case GOLDEN_SHOVEL -> Material.GOLD_SPADE;
         case WOODEN_SWORD -> Material.WOOD_SWORD;
         case WOODEN_AXE -> Material.WOOD_AXE;
         case GOLDEN_BOOTS -> Material.GOLD_BOOTS;
         case CARROT_ON_A_STICK -> Material.CARROT_STICK;
         case ENDER_EYE -> Material.EYE_OF_ENDER;
         case ENCHANTING_TABLE -> Material.ENCHANTMENT_TABLE;
         case GRASS_BLOCK -> Material.GRASS;
         case TALL_GRASS -> Material.LONG_GRASS;
         case POPPY -> Material.RED_ROSE;
         case DANDELION -> Material.YELLOW_FLOWER;
         case OAK_PLANKS -> Material.WOOD;
         case OAK_LOG -> Material.LOG;
         case OAK_SLAB -> Material.WOOD_STEP;
         case OAK_DOOR -> Material.WOOD_DOOR;
         case OAK_BUTTON -> Material.WOOD_BUTTON;
         case OAK_PRESSURE_PLATE -> Material.WOOD_PLATE;
         case STONE_PRESSURE_PLATE -> Material.STONE_PLATE;
         case LIGHT_WEIGHTED_PRESSURE_PLATE -> Material.GOLD_PLATE;
         case HEAVY_WEIGHTED_PRESSURE_PLATE -> Material.IRON_PLATE;
         case RAIL -> Material.RAILS;
         case REPEATER -> Material.DIODE;
         case STICKY_PISTON -> Material.PISTON_STICKY_BASE;
         case REDSTONE_TORCH -> Material.REDSTONE_TORCH_ON;
         case SNOWBALL -> Material.SNOW_BALL;
         case LIME_DYE, RED_DYE, YELLOW_DYE, BLUE_DYE, INK_SAC, BONE_MEAL -> Material.INK_SACK;
         case OAK_SAPLING -> Material.SAPLING;
      };
   }

   @Override
   public int resolveLegacyData(ArcadeMaterial material) {
      return switch (material) {
         case PLAYER_HEAD -> 3;
         case WITHER_SKELETON_SKULL -> 1;
         case RED_BED -> this.getDefaultLeaveGameData();
         case TALL_GRASS -> 1;
         case LIME_DYE -> 10;
         case RED_DYE -> 1;
         case YELLOW_DYE -> 11;
         case BLUE_DYE -> 4;
         case BONE_MEAL -> 15;
         default -> 0;
      };
   }

   @SuppressWarnings("deprecation")
   @Override
   public ItemStack createItemStack(ArcadeMaterial material, int amount) {
      Material mat = this.resolveMaterial(material);
      int data = this.resolveLegacyData(material);
      return data == 0 ? new ItemStack(mat, amount) : new ItemStack(mat, amount, (short)data);
   }

   @SuppressWarnings("deprecation")
   @Override
   public ItemStack buildItemStack(Material material, int amount, short durability, byte data) {
      ItemStack item = new ItemStack(material, amount, durability, data);
      if (material.getMaxDurability() > 0) {
         item.setDurability(durability);
      }
      return item;
   }

   @Override
   public Material resolveColoredMaterial(ColoredBlockType type, ArcadeColor color) {
      return switch (type) {
         case WOOL, CONCRETE, CONCRETE_POWDER -> Material.WOOL;
         case TERRACOTTA -> Material.STAINED_CLAY;
         case CARPET -> Material.CARPET;
         case BANNER -> Material.BANNER;
         case STAINED_GLASS -> Material.STAINED_GLASS;
         case DYE -> Material.INK_SACK;
         case BED -> Material.BED;
      };
   }

   @Override
   public int resolveColoredLegacyData(ColoredBlockType type, ArcadeColor color) {
      if (type == ColoredBlockType.DYE || type == ColoredBlockType.BANNER) {
         return 15 - color.getLegacyData();
      }
      return color.getLegacyData();
   }

   @SuppressWarnings("deprecation")
   @Override
   public ItemStack createColoredItemStack(ColoredBlockType type, ArcadeColor color, int amount) {
      Material mat = this.resolveColoredMaterial(type, color);
      int data = this.resolveColoredLegacyData(type, color);
      return new ItemStack(mat, amount, (short)data);
   }

   @Override
   public boolean isWoolMaterial(Material material) {
      return material == Material.WOOL;
   }

   @Override
   public void setColoredBlock(ServerPlatform platform, Block block, ColoredBlockType type, ArcadeColor color) {
      platform.setBlock(block, this.resolveColoredMaterial(type, color), this.resolveColoredLegacyData(type, color));
   }

   @Override
   public void setBlock(ServerPlatform platform, Block block, Material material, int legacyData) {
      platform.setBlock(block, material, legacyData);
   }

   @SuppressWarnings("deprecation")
   @Override
   public ArcadeColor readColoredBlock(Block block, ColoredBlockType type) {
      Material expected = this.resolveColoredMaterial(type, ArcadeColor.WHITE);
      if (block.getType() != expected) {
         return null;
      }
      int data = block.getData();
      if (type == ColoredBlockType.DYE || type == ColoredBlockType.BANNER) {
         data = 15 - data;
      }
      return ArcadeColor.fromLegacyData(data);
   }

   @SuppressWarnings("deprecation")
   @Override
   public int readBlockPartyColorIndex(Block block) {
      Material mat = block.getType();
      if (mat != Material.WOOL && mat != Material.STAINED_CLAY) {
         return -1;
      }
      int data = block.getData();
      return data >= 0 && data < 16 ? data : -1;
   }

   @Override
   public void setBlockPartyBlock(ServerPlatform platform, Block block, int materialTypeOrdinal, ArcadeColor color) {
      Material mat = materialTypeOrdinal == 0 ? Material.STAINED_CLAY : Material.WOOL;
      platform.setBlock(block, mat, color.getLegacyData());
   }

   @Override
   public boolean isWallSign(Block block) {
      return block != null && block.getType() == Material.WALL_SIGN;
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
   }

   @Override
   public void setUnbreakable(ItemMeta meta, boolean unbreakable) {
      meta.spigot().setUnbreakable(unbreakable);
   }

   @Override
   public void applyPlayerSkullOwner(SkullMeta meta, ServerPlatform platform, Player player) {
      platform.applySkullTexture(meta, platform.getSkinTexture(player));
   }

   @Override
   public void applyArrowSkullTexture(SkullMeta meta, ServerPlatform platform, boolean rightArrow) {
      platform.applySkullTexture(meta, rightArrow ? RIGHT_ARROW_SKIN : LEFT_ARROW_SKIN);
   }

   @Override
   public void applyConfiguredSkullTexture(SkullMeta meta, ServerPlatform platform, String profileName, Object urlOrSkinTexture) {
      SkinTexture skinTexture = urlOrSkinTexture instanceof ConfiguredSkullSkin skin ? skin.getSkinTexture() : (urlOrSkinTexture instanceof SkinTexture st ? st : null);
      if (skinTexture != null) {
         platform.applySkullTexture(meta, skinTexture);
      }
   }

   @Override
   public GameBossBar createBossBar(ServerPlatform platform, String title, BossBarColor color) {
      LegacyBossBar legacyBossBar = platform.createLegacyBossBar();
      legacyBossBar.setTitle(title);
      return new GameBossBar() {
         @Override
         public void setTitle(String text) {
            legacyBossBar.setTitle(text);
         }

         @Override
         public void setColor(BossBarColor barColor) {
         }

         @Override
         public void setProgress(double progress) {
         }

         @Override
         public void setVisible(boolean visible) {
            legacyBossBar.setVisible(visible);
         }

         @Override
         public void addPlayer(Player player) {
            legacyBossBar.addPlayer(player);
         }

         @Override
         public void removePlayer(Player player) {
            legacyBossBar.removePlayer(player);
         }

         @Override
         public void removeAll() {
            legacyBossBar.removeAll();
         }
      };
   }

   @SuppressWarnings("deprecation")
   @Override
   public Objective registerDummyObjective(Scoreboard scoreboard, String name, String displayName) {
      Objective objective = scoreboard.registerNewObjective(name, "dummy");
      if (displayName != null) {
         objective.setDisplayName(displayName);
      }
      return objective;
   }

   @Override
   public void setTeamColor(Team team, ChatColor color) {
   }

   @SuppressWarnings("deprecation")
   @Override
   public void applyTeamNameTagVisibility(Team team, TeamRule rule) {
      NameTagVisibility visibility = switch (rule) {
         case ALWAYS -> NameTagVisibility.ALWAYS;
         case NEVER -> NameTagVisibility.NEVER;
         case FOR_OTHER_TEAMS -> NameTagVisibility.HIDE_FOR_OTHER_TEAMS;
         case FOR_OWN_TEAM -> NameTagVisibility.HIDE_FOR_OWN_TEAM;
      };
      team.setNameTagVisibility(visibility);
   }

   @Override
   public void applyTeamCollisionRule(Team team, TeamRule rule) {
   }

   @Override
   public void sendActionBar(ServerPlatform platform, Player player, String message) {
      platform.sendActionBar(player, message);
   }

   @Override
   public void sendTitle(ServerPlatform platform, Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
      platform.sendTitle(player, title, subtitle, fadeIn, stay, fadeOut);
   }

   @Override
   public void sendHeaderAndFooter(ServerPlatform platform, Player player, String header, String footer) {
      platform.sendHeaderAndFooter(player, header, footer);
   }

   @SuppressWarnings("deprecation")
   @Override
   public void showPlayer(Plugin plugin, Player viewer, Player target) {
      viewer.showPlayer(target);
   }

   @SuppressWarnings("deprecation")
   @Override
   public void hidePlayer(Plugin plugin, Player viewer, Player target) {
      viewer.hidePlayer(target);
   }

   @Override
   public ItemStack getMainHandItem(ServerPlatform platform, Player player) {
      return platform.getMainHandItem(player);
   }

   @Override
   public void setMainHandItem(ServerPlatform platform, Player player, ItemStack item) {
      platform.setMainHandItem(player, item);
   }

   @Override
   public ItemStack getOffHandItem(ServerPlatform platform, Player player) {
      return platform.getOffHandItem(player);
   }

   @Override
   public void setOffHandItem(ServerPlatform platform, Player player, ItemStack item) {
      platform.setOffHandItem(player, item);
   }

   @Override
   public ItemStack[] getStorageContents(Player player) {
      return player.getInventory().getContents();
   }

   @Override
   public void setStorageContents(Player player, ItemStack[] contents) {
      player.getInventory().setContents(contents);
   }

   @SuppressWarnings("deprecation")
   @Override
   public double getMaxHealth(Player player) {
      return player.getMaxHealth();
   }

   @SuppressWarnings("deprecation")
   @Override
   public void setMaxHealth(Player player, double maxHealth) {
      player.setMaxHealth(maxHealth);
   }

   @Override
   public double getAttackSpeed(Player player) {
      return 4.0;
   }

   @Override
   public void setAttackSpeed(Player player, double attackSpeed) {
   }

   @Override
   public void setMovementSpeed(ServerPlatform platform, LivingEntity entity, double speed) {
      platform.setMovementSpeed(entity, speed);
   }

   @Override
   public void setCollidable(ServerPlatform platform, Player player, boolean collidable) {
      platform.setCollidable(player, collidable);
   }

   @Override
   public void setLivingCollidable(LivingEntity entity, boolean collidable) {
   }

   @Override
   public Enchantment getInfinityEnchantment() {
      return Enchantment.ARROW_INFINITE;
   }

   @Override
   public Enchantment getPowerEnchantment() {
      return Enchantment.ARROW_DAMAGE;
   }

   @Override
   public Material[] getDefaultPropHuntTools() {
      return new Material[]{Material.WOOD_SWORD, Material.WOOD_SPADE, Material.WOOD_AXE, Material.STONE_PICKAXE, Material.STONE_AXE, Material.STONE_SWORD};
   }

   @Override
   public Material[] getDefaultPropHuntBlocks() {
      return new Material[]{
         Material.TNT,
         Material.BOOKSHELF,
         Material.ANVIL,
         Material.FLOWER_POT,
         Material.COAL_ORE,
         Material.LOG,
         Material.WOOD,
         Material.NOTE_BLOCK,
         Material.JUKEBOX,
         Material.EMERALD_BLOCK,
         Material.WORKBENCH,
         Material.ENCHANTMENT_TABLE
      };
   }

   @Override
   public void setInvulnerable(ServerPlatform platform, Entity entity, boolean invulnerable) {
      platform.setInvulnerable(entity, invulnerable);
   }

   @Override
   public void detonateFirework(ServerPlatform platform, Firework firework) {
      platform.detonateFirework(firework);
   }

   @Override
   public boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEvent event) {
      return platform.isMainHandInteract(event);
   }

   @Override
   public boolean isMainHandInteract(ServerPlatform platform, PlayerInteractEntityEvent event) {
      return true;
   }

   @Override
   public boolean isCrammingDamage(ServerPlatform platform, EntityDamageEvent event) {
      return platform.isCrammingDamage(event);
   }

   @Override
   public PotionEffect createPotionEffect(PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
      return new PotionEffect(type, duration, amplifier, ambient, particles);
   }

   @SuppressWarnings("deprecation")
   @Override
   public void registerExtraActionListeners(Plugin plugin, Predicate<Entity> onItemPickup, Predicate<Player> onArrowPickup, Predicate<Player> onSwapHand) {
      plugin.getServer().getPluginManager().registerEvents(new Listener() {
         @EventHandler
         public void onPlayerPickupItem(PlayerPickupItemEvent event) {
            if (onItemPickup.test(event.getPlayer())) {
               event.setCancelled(true);
            }
         }
      }, plugin);
   }

   @Override
   public void registerSwapHandListener(Plugin plugin, ServerPlatform platform, Function<Player, Boolean> handler) {
      this.swapHandListener = platform.createSwapHandListener();
      if (this.swapHandListener != null) {
         this.swapHandListener.setHandler(handler);
         plugin.getServer().getPluginManager().registerEvents(this.swapHandListener, plugin);
      }
   }

   @Override
   public void unregisterSwapHandListener() {
      if (this.swapHandListener != null) {
         HandlerList.unregisterAll(this.swapHandListener);
      }
   }

   @SuppressWarnings("deprecation")
   @Override
   public void registerItemPickupListener(Plugin plugin, BiPredicate<Player, Item> onPickup) {
      plugin.getServer().getPluginManager().registerEvents(new Listener() {
         @EventHandler
         public void onPlayerPickupItem(PlayerPickupItemEvent event) {
            if (onPickup.test(event.getPlayer(), event.getItem())) {
               event.setCancelled(true);
            }
         }
      }, plugin);
   }

   @Override
   public boolean isTaskCancelled(BukkitTask task) {
      return false;
   }

   @Override
   public void ensureJdbcDriverLoaded(String driverClassName) throws ClassNotFoundException {
      Class.forName(driverClassName);
   }

   @Override
   public boolean isSpleggEggSpawnOffset() {
      return false;
   }

   @Override
   public Entity getProjectileHitEntity(ProjectileHitEvent event) {
      return null;
   }

   @Override
   public Block getProjectileHitBlock(ProjectileHitEvent event) {
      Projectile projectile = event.getEntity();
      BlockIterator blockIterator = new BlockIterator(projectile.getWorld(), projectile.getLocation().toVector(), projectile.getVelocity().normalize(), 0.0, 4);
      Block block = null;

      while (blockIterator.hasNext()) {
         block = blockIterator.next();
         if (block.getType() != Material.AIR) {
            break;
         }
      }

      return block;
   }

   @SuppressWarnings("deprecation")
   @Override
   public void configureMiniWallsWither(Wither wither, String teamFormattedName) {
      wither.setMaxHealth(100.0);
      wither.setHealth(100.0);
      wither.setCustomName(teamFormattedName);
   }

   @Override
   public void loadArenaChunk(Plugin plugin, Chunk chunk) {
      chunk.load();
   }

   @Override
   public void unloadArenaChunk(Plugin plugin, Chunk chunk) {
   }

   @SuppressWarnings("deprecation")
   @Override
   public boolean isColoredItemStack(ItemStack item, ColoredBlockType type, ArcadeColor color) {
      return item != null
         && item.getType() == this.resolveColoredMaterial(type, color)
         && item.getData() != null
         && item.getData().getData() == (byte)this.resolveColoredLegacyData(type, color);
   }

   @Override
   public boolean isPlayerHeadMaterial(Material material) {
      return material == Material.SKULL || material == Material.SKULL_ITEM;
   }

   @Override
   public boolean isLegacyMiniWallsWitherArrowGuard() {
      return true;
   }

   @Override
   public boolean isLegacyPigFishingGuard() {
      return true;
   }

   @Override
   public Entity spawnTrampolinoMarker(
      Location location, ArcadeColor colorOrNull, String label, ServerPlatform platform, PartyGamesFallingBlockFactory fallingBlockFactory
   ) {
      Material material = colorOrNull == null ? Material.WEB : Material.WOOL;
      byte data = colorOrNull == null ? 0 : (byte)colorOrNull.getLegacyData();
      ArmorStand armorStand = (ArmorStand)location.getWorld().spawn(location, ArmorStand.class);
      armorStand.setGravity(false);
      armorStand.setVisible(false);
      armorStand.setMarker(false);
      platform.setInvulnerable(armorStand, true);
      FallingBlock fallingBlock = fallingBlockFactory.spawnFallingBlock(location, material, data);
      fallingBlock.setDropItem(false);
      fallingBlock.setCustomName(label);
      fallingBlock.setCustomNameVisible(true);
      platform.setInvulnerable(fallingBlock, true);
      armorStand.setPassenger(fallingBlock);
      return armorStand;
   }

   @Override
   public void tickTrampolinoMarkers(Collection<Entity> markers) {
   }

   @Override
   public void removeTrampolinoMarker(Entity marker) {
      if (marker instanceof ArmorStand armorStand && armorStand.getPassenger() != null) {
         armorStand.getPassenger().remove();
      }
      marker.remove();
   }

   @Override
   public String getTrampolinoMarkerLabel(Entity marker) {
      if (marker instanceof ArmorStand armorStand && armorStand.getPassenger() != null) {
         return armorStand.getPassenger().getCustomName();
      }
      return marker.getCustomName();
   }

   @Override
   public Set<Material> getDefaultMiniWallsItemDropBlacklist() {
      return new HashSet<>(Set.of(Material.CARPET, Material.LADDER, Material.SAPLING));
   }

   @SuppressWarnings("deprecation")
   @Override
   public void spawnFallingBlock(Location location, Block block) {
      location.getWorld().spawnFallingBlock(location, block.getType(), block.getData());
   }

   @SuppressWarnings("deprecation")
   @Override
   public void copyPlayerEquipment(Player source, LivingEntity target) {
      target.getEquipment().clear();
      target.getEquipment().setArmorContents(source.getInventory().getArmorContents());
      target.getEquipment().setItemInHand(source.getInventory().getItemInHand());
   }

   @SuppressWarnings("deprecation")
   @Override
   public Entity getSingleVehiclePassenger(Entity vehicle) {
      return vehicle.getPassenger();
   }

   @SuppressWarnings("deprecation")
   @Override
   public void setVehiclePassenger(Entity vehicle, Entity passenger) {
      vehicle.setPassenger(passenger);
   }
}
