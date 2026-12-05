package ro.fr33styler.arcade.engine.game.player;

import ro.fr33styler.arcade.engine.config.message.EngineMessages;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.PlayerHandle;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.scoreboard.GameScoreboard;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.scoreboard.sidebar.PlayerSidebar;
import ro.fr33styler.arcade.engine.spectator.config.SpectatorOptions;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.ui.hotbar.PlayerHotbar;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.internal.compatibility.marker.MethodSuffixProbe;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.event.game.player.GameLeaveEvent;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.text.Context;

public abstract class BaseGamer extends PlayerHandle implements Gamer {
   private int wins;
   private int loses;
   private Party party;
   private boolean spectator;
   private PlayerSidebar playerSidebar;
   private ScoreboardTeam scoreboardTeam;
   private final PlayerHotbar hotbar;
   private final DefaultUser user;
   private List<String> list = List.of();
   private final SpectatorOptions spectatorOptions = new SpectatorOptions();

   public BaseGamer(DefaultUser user2) {
      super(user2.toPlayer());
      this.user = user2;
      this.hotbar = new PlayerHotbar(user2.toPlayer());
   }

   public int getWins() {
      return this.wins;
   }

   public void setWins(int index) {
      this.wins = index;
   }

   public int getLoses() {
      return this.loses;
   }

   public void setLoses(int index) {
      this.loses = index;
   }

   public DefaultUser toUser() {
      return this.user;
   }

   public PlayerHotbar getHotbar() {
      return this.hotbar;
   }

   public abstract AbstractGame getGame();

   public void sendMessage(Text text) {
      this.sendMessage(text.render(this));
   }

   public void sendMessages(List<Text> list2) {
      this.sendMessages(list2, this);
   }

   public void sendActionBar(Text text) {
      this.sendActionBar(text, this);
   }

   public void sendActionBar(String text) {
      super.sendActionBar(this.getGame().getEngine().getPlatform(), text);
   }

   public void sendActionBar(Text text, Context context) {
      super.sendActionBar(this.getGame().getEngine().getPlatform(), text, context);
   }

   public void sendHeaderAndFooter(String text, String text2) {
      super.sendHeaderAndFooter(this.getGame().getEngine().getPlatform(), text, text2);
   }

   public void sendTitle(String text, String text2, int index, int index2, int index3) {
      super.sendTitle(this.getGame().getEngine().getPlatform(), text, text2, index, index2, index3);
   }

   public void sendTitle(Text text, Text text2, Context context, int index, int index2, int index3) {
      super.sendTitle(this.getGame().getEngine().getPlatform(), text, text2, context, index, index2, index3);
   }

   public Party getParty() {
      return (Party)EngineUtils.orElse(this.party, this.user.getParty());
   }

   public void setParty(Party party2) {
      this.party = party2;
   }

   public ScoreboardTeam getScoreboardTeam() {
      return this.scoreboardTeam;
   }

   public void setScoreboardTeam(ScoreboardTeam scoreboardTeam2) {
      this.scoreboardTeam = scoreboardTeam2;
   }

   public boolean isSpectator() {
      return this.spectator;
   }

   public boolean isActiveSpectator() {
      return this.spectator && !this.spectatorOptions.isTemporary();
   }

   public SpectatorOptions getSpectatorOptions() {
      return this.spectatorOptions;
   }

   public void setTemporarySpectator(boolean flag) {
      this.spectator = flag;
      Players.reset(this);
      if (flag) {
         this.enableSpectatorVisibility();
         this.spectatorOptions.setTemporary(true);
         this.detachSpectators();
      } else {
         this.disableSpectatorVisibility();
         this.spectatorOptions.setTemporary(false);
         this.attachSpectators();
      }
   }

   public void setSpectator(boolean flag) {
      this.spectator = flag;
      Players.reset(this);
      if (flag) {
         this.enableSpectatorVisibility();
         this.giveSpectatorHotbar();
         this.applySpectatorOptions();
         this.detachSpectators();
      } else {
         this.disableSpectatorVisibility();
         this.hotbar.clear();
         this.attachSpectators();
      }
   }

   private void attachSpectators() {
      for (BaseGamer baseGamer : this.getGame().getGamers()) {
         SpectatorOptions spectatorOptions2 = baseGamer.getSpectatorOptions();
         if (baseGamer.isActiveSpectator() && spectatorOptions2.getPlayer() == this.player) {
            if (spectatorOptions2.isAutoTeleport() || spectatorOptions2.isFirstPersonMode()) {
               baseGamer.toPlayer().teleport(this.player);
            }

            if (spectatorOptions2.isFirstPersonMode()) {
               baseGamer.toPlayer().setGameMode(GameMode.SPECTATOR);
               baseGamer.toPlayer().setSpectatorTarget(this.player);
            }
         }
      }
   }

   private void detachSpectators() {
      for (BaseGamer baseGamer : this.getGame().getGamers()) {
         SpectatorOptions spectatorOptions2 = baseGamer.getSpectatorOptions();
         if (baseGamer.isActiveSpectator() && spectatorOptions2.getPlayer() == this.player) {
            Player player = baseGamer.toPlayer();
            player.setGameMode(GameMode.SURVIVAL);
            player.setAllowFlight(true);
            player.setFlying(true);
            if (!this.spectatorOptions.isTemporary()) {
               spectatorOptions2.setPlayer(null);
            }
         }
      }
   }

   private void enableSpectatorVisibility() {
      this.player.setAllowFlight(true);
      this.player.setFlying(true);
      VersionAdapters.get().setCollidable(this.getGame().getEngine().getPlatform(), this.player, false);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0));
      PlayerVisibility.hideFromRegistry(this.getGame().getEngine().getPlugin(), this.player, this.getGame().getGamers());
   }

   private void disableSpectatorVisibility() {
      VersionAdapters.get().setCollidable(this.getGame().getEngine().getPlatform(), this.player, true);
      PlayerVisibility.showToRegistry(this.getGame().getEngine().getPlugin(), this.player, this.getGame().getGamers());
   }

   private void applySpectatorOptions() {
      this.player.setFlySpeed(this.spectatorOptions.getSpeed());
      this.player.setWalkSpeed(this.spectatorOptions.getSpeed());
      if (this.spectatorOptions.isNightVision()) {
         this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
      }
   }

   private void giveSpectatorHotbar() {
      this.hotbar.setSlot(0, this::openSpectatorMenu, new ItemBuilder(Material.COMPASS).setDisplayName(this.getGame().getMessages().getItemSettings()).build());
      this.hotbar.setSlot(4, this::openSpectatorSettings, new ItemBuilder(ArcadeMaterial.COMPARATOR).setDisplayName(this.getGame().getMessages().getItemSpectatorSettings()).build());
      if (!this.getGame().getManager().getEngine().getNetworkManager().getSettings().isEnabled()) {
         this.hotbar.setSlot(7, this::playAgain, new ItemBuilder(Material.PAPER).setDisplayName(this.getGame().getMessages().getItemPlayAgain()).build());
      }

      this.hotbar.setSlot(8, this::leave, new ItemBuilder(this.getGame().getSettings().getLeaveGameMaterial(), this.getGame().getSettings().getLeaveGameData()).setDisplayName(this.getGame().getMessages().getItemLeave()).build());
   }

   public void openSpectatorMenu() {
      this.getGame().getSpectatorMenu().open(this.user);
   }

   private void openSpectatorSettings() {
      EngineMessages engineMessages = this.getGame().getEngine().getMessages();
      InventoryMenu inventoryMenu = new InventoryMenu(engineMessages.getSpectatorTitle(), 36);
      inventoryMenu.setSlot(11, defaultUser -> {
         this.player.setFlySpeed(0.2F);
         this.player.setWalkSpeed(0.2F);
         this.spectatorOptions.setSpeed(0.2F);
         this.player.sendMessage(engineMessages.getSpectatorNoSpeed());
      }, new ItemBuilder(Material.LEATHER_BOOTS).setDisplayName(engineMessages.getSpectatorItemNoSpeed()).build());
      inventoryMenu.setSlot(12, defaultUser2 -> {
         this.player.setFlySpeed(0.3F);
         this.player.setWalkSpeed(0.3F);
         this.spectatorOptions.setSpeed(0.3F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed1());
      }, new ItemBuilder(Material.CHAINMAIL_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed1()).build());
      inventoryMenu.setSlot(13, defaultUser3 -> {
         this.player.setFlySpeed(0.4F);
         this.player.setWalkSpeed(0.4F);
         this.spectatorOptions.setSpeed(0.4F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed2());
      }, new ItemBuilder(Material.IRON_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed2()).build());
      inventoryMenu.setSlot(14, defaultUser4 -> {
         this.player.setFlySpeed(0.5F);
         this.player.setWalkSpeed(0.5F);
         this.spectatorOptions.setSpeed(0.5F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed3());
      }, new ItemBuilder(ArcadeMaterial.GOLDEN_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed3()).build());
      inventoryMenu.setSlot(15, defaultUser5 -> {
         this.player.setFlySpeed(0.6F);
         this.player.setWalkSpeed(0.6F);
         this.spectatorOptions.setSpeed(0.6F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed4());
      }, new ItemBuilder(Material.DIAMOND_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed4()).build());
      this.populateSpectatorToggles(inventoryMenu);
      this.user.openMenu(inventoryMenu);
   }

   private void populateSpectatorToggles(InventoryMenu inventoryMenu) {
      EngineMessages engineMessages = this.getGame().getEngine().getMessages();
      inventoryMenu.setSlot(21, defaultUser -> {
         this.spectatorOptions.setAutoTeleport(!this.spectatorOptions.isAutoTeleport());
         if (this.spectatorOptions.isAutoTeleport()) {
            this.player.sendMessage(engineMessages.getSpectatorTeleportOn());
         } else {
            this.player.sendMessage(engineMessages.getSpectatorTeleportOff());
         }

         this.populateSpectatorToggles(inventoryMenu);
      }, new ItemBuilder(Material.COMPASS).setDisplayName(this.spectatorOptions.isAutoTeleport() ? engineMessages.getSpectatorItemTeleportOff() : engineMessages.getSpectatorItemTeleportOn()).build());
      inventoryMenu.setSlot(22, defaultUser2 -> {
         this.spectatorOptions.setNightVision(!this.spectatorOptions.isNightVision());
         if (this.spectatorOptions.isNightVision()) {
            this.player.sendMessage(engineMessages.getSpectatorNightVisionOn());
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
         } else {
            this.player.sendMessage(engineMessages.getSpectatorNightVisionOff());
            this.player.removePotionEffect(PotionEffectType.NIGHT_VISION);
         }

         this.populateSpectatorToggles(inventoryMenu);
      }, new ItemBuilder(this.spectatorOptions.isNightVision() ? VersionAdapters.get().resolveMaterial(ArcadeMaterial.ENDER_EYE) : Material.ENDER_PEARL).setDisplayName(this.spectatorOptions.isNightVision() ? engineMessages.getSpectatorItemNightVisionOff() : engineMessages.getSpectatorItemNightVisionOn()).build());
      inventoryMenu.setSlot(23, defaultUser3 -> {
         this.spectatorOptions.setFirstPersonMode(!this.spectatorOptions.isFirstPersonMode());
         if (this.spectatorOptions.isFirstPersonMode()) {
            this.player.sendMessage(engineMessages.getSpectatorFirstPersonOn());
         } else {
            this.player.sendMessage(engineMessages.getSpectatorFirstPersonOff());
         }

         this.populateSpectatorToggles(inventoryMenu);
      }, new ItemBuilder(ArcadeMaterial.CLOCK).setDisplayName(this.spectatorOptions.isFirstPersonMode() ? engineMessages.getSpectatorItemFirstPersonOff() : engineMessages.getSpectatorItemFirstPersonOn()).build());
   }

   protected void playAgain() {
      this.toUser().quickJoin(this.getGame().getManager().getSessions().getGameSearcher());
   }

   public void teleport(Location location) {
      if (!VersionAdapters.get().isLatestVariant()) {
         location.getChunk().load();
      }
      this.player.teleport(location);
      if (this.getGame().getSettings().isTeleportEffect()) {
         this.player.playEffect(location, Effect.ENDER_SIGNAL, null);
      }
   }

   public void setRewardCommands(List<String> list2) {
      if (list2 != null) {
         this.list = list2;
      }
   }

   public void setRewardCommands(List<String> list2, UnaryOperator<String> unaryOperator) {
      if (list2 != null && !list2.isEmpty()) {
         this.list = new ArrayList<>(list2.size());

         for (String text : list2) {
            this.list.add(unaryOperator.apply(text));
         }
      }
   }

   public void applyScoreboard(GameScoreboard gameScoreboard) {
      gameScoreboard.applyTo(this.player);
   }

   public void updateSidebar(List<Text> list2, Context context) {
      if (this.playerSidebar == null) {
         this.playerSidebar = this.getGame().getScoreboard().getOrCreateSidebar(this.getGame().getEngine()).createPlayerSidebar(this.player);
      }

      if (this.getGame().getEngine().hasPlaceholderResolver()) {
         this.playerSidebar.update(list2, context, text -> this.getGame().getEngine().getPlaceholderResolver().resolve(this.player, text));
      } else {
         this.playerSidebar.update(list2, context);
      }
   }

   public void clearSidebar() {
      if (this.playerSidebar != null) {
         this.playerSidebar.clear();
      }
   }

   public String getVariable(String text) {
      return switch (text) {
         case "player" -> this.getName();
         case "health" -> String.valueOf((int)(this.player.getHealth() * 5.0));
         case "new_line" -> "\n";
         default -> this.getGame().getVariable(text);
      };
   }

   public Boolean getCondition(String text) {
      return text.equals("SPECTATOR") ? this.spectator : this.getGame().getCondition(text);
   }

   public void onTick(long longVal) {
      Player player = this.spectatorOptions.getPlayer();
      if (this.isActiveSpectator() && player != null) {
         if (this.spectatorOptions.isAutoTeleport() && longVal % 100L == 0L) {
            Location location = player.getLocation();
            if (Locations.distanceSquared(location, this.player.getLocation()) >= 200.0) {
               this.player.teleport(location);
            }
         }

         if (this.player.getSpectatorTarget() == player) {
            BaseGamer baseGamer = (BaseGamer)this.getGame().getGamers().c(player);
            if (baseGamer != null && !baseGamer.isSpectator()) {
               this.sendActionBar(this.getGame().getMessages().getSpectatorTarget(), baseGamer);
            }
         } else if (player.getWorld() == this.player.getWorld()) {
            this.sendActionBar(this.getGame().getMessages().getSpectatorTargetFirstPerson(), Contexts.ofVariables((VariableProvider) text -> {
               if (text.equals("player")) {
                  return player.getName();
               } else {
                  return text.equals("distance") ? Strings.formatFixedDecimal(this.player.getLocation().distance(player.getLocation()), 1) : null;
               }
            }));
         }
      }
   }

   public void leave() {
      if (MethodSuffixProbe.hasTargetMethodSuffix(this.getGame().getEngine().getPlugin().getClass())) {
         this.clearSidebar();
         DefaultEngine defaultEngine = this.getGame().getEngine();
         if (this.getGame().getSettings().isTabPrivate()) {
            PlayerVisibility.restoreVisibility(defaultEngine.getPlugin(), this.player, this.getGame().getGamers(), defaultEngine.getUsers());
         } else {
            PlayerVisibility.showAllPlayers(defaultEngine.getPlugin(), this.player);
         }

         if (this.spectator) {
            VersionAdapters.get().setCollidable(defaultEngine.getPlatform(), this.player, true);
            if (!this.getSpectatorOptions().isTemporary()) {
               this.getGame().getSpectatorTeam().removeEntry(this.player.getName());
            }
         } else {
            this.detachSpectators();
         }

         this.user.setGamer((ro.fr33styler.arcade.api.engine.game.gamer.Gamer)null);
         this.user.restoreSnapshot();
         Bukkit.getPluginManager().callEvent(new GameLeaveEvent(this));

         for (String text : this.list) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), text.replace("%player%", this.player.getName()));
         }

         if (this.getGame().getGamers().size() == 0) {
            this.getGame().resetToWaiting();
         }
      }
   }

   public void loadProperties(Map<String, String> map) {
      this.spectatorOptions.setSpeed(Float.parseFloat((String)map.get("spectator-speed")));
      this.spectatorOptions.setAutoTeleport(Boolean.parseBoolean((String)map.get("spectator-auto-teleport")));
      this.spectatorOptions.setNightVision(Boolean.parseBoolean((String)map.get("spectator-night-vision")));
      this.spectatorOptions.setFirstPersonMode(Boolean.parseBoolean((String)map.get("spectator-first-person-mode")));
   }

   public void saveProperties(Map<String, String> map) {
      map.put("spectator-speed", String.valueOf(this.spectatorOptions.getSpeed()));
      map.put("spectator-auto-teleport", String.valueOf(this.spectatorOptions.isAutoTeleport()));
      map.put("spectator-night-vision", String.valueOf(this.spectatorOptions.isNightVision()));
      map.put("spectator-first-person-mode", String.valueOf(this.spectatorOptions.isFirstPersonMode()));
   }
}
