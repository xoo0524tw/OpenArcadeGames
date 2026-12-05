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
   private int b;
   private int c;
   private Party party;
   private boolean e;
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
      return this.b;
   }

   public void a(int index) {
      this.b = index;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int index) {
      this.c = index;
   }

   public DefaultUser toUser() {
      return this.user;
   }

   public PlayerHotbar getHotbar() {
      return this.hotbar;
   }

   public abstract AbstractGame getGame();

   public void a(Text text) {
      this.sendMessage(text.a(this));
   }

   public void a(List<Text> list2) {
      this.sendMessages(list2, this);
   }

   public void b(Text text) {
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

   public Party d() {
      return (Party)EngineUtils.a(this.party, this.user.getParty());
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

   public boolean f() {
      return this.e;
   }

   public boolean g() {
      return this.e && !this.spectatorOptions.f();
   }

   public SpectatorOptions getSpectatorOptions() {
      return this.spectatorOptions;
   }

   public void a(boolean flag) {
      this.e = flag;
      Players.a(this);
      if (flag) {
         this.n();
         this.spectatorOptions.d(true);
         this.m();
      } else {
         this.o();
         this.spectatorOptions.d(false);
         this.l();
      }
   }

   public void b(boolean flag) {
      this.e = flag;
      Players.a(this);
      if (flag) {
         this.n();
         this.r();
         this.q();
         this.m();
      } else {
         this.o();
         this.hotbar.a();
         this.l();
      }
   }

   private void l() {
      for (BaseGamer baseGamer : this.getGame().getGamers()) {
         SpectatorOptions spectatorOptions2 = baseGamer.getSpectatorOptions();
         if (baseGamer.g() && spectatorOptions2.getPlayer() == this.player) {
            if (spectatorOptions2.d() || spectatorOptions2.c()) {
               baseGamer.toPlayer().teleport(this.player);
            }

            if (spectatorOptions2.c()) {
               baseGamer.toPlayer().setGameMode(GameMode.SPECTATOR);
               baseGamer.toPlayer().setSpectatorTarget(this.player);
            }
         }
      }
   }

   private void m() {
      for (BaseGamer baseGamer : this.getGame().getGamers()) {
         SpectatorOptions spectatorOptions2 = baseGamer.getSpectatorOptions();
         if (baseGamer.g() && spectatorOptions2.getPlayer() == this.player) {
            Player player = baseGamer.toPlayer();
            player.setGameMode(GameMode.SURVIVAL);
            player.setAllowFlight(true);
            player.setFlying(true);
            if (!this.spectatorOptions.f()) {
               spectatorOptions2.setPlayer(null);
            }
         }
      }
   }

   private void n() {
      this.player.setAllowFlight(true);
      this.player.setFlying(true);
      VersionAdapters.get().setCollidable(this.getGame().getEngine().getPlatform(), this.player, false);
      this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0));
      PlayerVisibility.b(this.getGame().getEngine().getPlugin(), this.player, this.getGame().getGamers());
   }

   private void o() {
      VersionAdapters.get().setCollidable(this.getGame().getEngine().getPlatform(), this.player, true);
      PlayerVisibility.a(this.getGame().getEngine().getPlugin(), this.player, this.getGame().getGamers());
   }

   private void q() {
      this.player.setFlySpeed(this.spectatorOptions.b());
      this.player.setWalkSpeed(this.spectatorOptions.b());
      if (this.spectatorOptions.e()) {
         this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
      }
   }

   private void r() {
      this.hotbar.a(0, this::i, new ItemBuilder(Material.COMPASS).setDisplayName(this.getGame().getMessages().getItemSettings()).build());
      this.hotbar.a(4, this::s, new ItemBuilder(ArcadeMaterial.COMPARATOR).setDisplayName(this.getGame().getMessages().getItemSpectatorSettings()).build());
      if (!this.getGame().getManager().getEngine().getNetworkManager().getSettings().isEnabled()) {
         this.hotbar.a(7, this::j, new ItemBuilder(Material.PAPER).setDisplayName(this.getGame().getMessages().getItemPlayAgain()).build());
      }

      this.hotbar.a(8, this::leave, new ItemBuilder(this.getGame().getSettings().getLeaveGameMaterial(), this.getGame().getSettings().getLeaveGameData()).setDisplayName(this.getGame().getMessages().getItemLeave()).build());
   }

   public void i() {
      this.getGame().getSpectatorMenu().a(this.user);
   }

   private void s() {
      EngineMessages engineMessages = this.getGame().getEngine().getMessages();
      InventoryMenu inventoryMenu = new InventoryMenu(engineMessages.getSpectatorTitle(), 36);
      inventoryMenu.a(11, defaultUser -> {
         this.player.setFlySpeed(0.2F);
         this.player.setWalkSpeed(0.2F);
         this.spectatorOptions.a(0.2F);
         this.player.sendMessage(engineMessages.getSpectatorNoSpeed());
      }, new ItemBuilder(Material.LEATHER_BOOTS).setDisplayName(engineMessages.getSpectatorItemNoSpeed()).build());
      inventoryMenu.a(12, defaultUser2 -> {
         this.player.setFlySpeed(0.3F);
         this.player.setWalkSpeed(0.3F);
         this.spectatorOptions.a(0.3F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed1());
      }, new ItemBuilder(Material.CHAINMAIL_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed1()).build());
      inventoryMenu.a(13, defaultUser3 -> {
         this.player.setFlySpeed(0.4F);
         this.player.setWalkSpeed(0.4F);
         this.spectatorOptions.a(0.4F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed2());
      }, new ItemBuilder(Material.IRON_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed2()).build());
      inventoryMenu.a(14, defaultUser4 -> {
         this.player.setFlySpeed(0.5F);
         this.player.setWalkSpeed(0.5F);
         this.spectatorOptions.a(0.5F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed3());
      }, new ItemBuilder(ArcadeMaterial.GOLDEN_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed3()).build());
      inventoryMenu.a(15, defaultUser5 -> {
         this.player.setFlySpeed(0.6F);
         this.player.setWalkSpeed(0.6F);
         this.spectatorOptions.a(0.6F);
         this.player.sendMessage(engineMessages.getSpectatorSpeed4());
      }, new ItemBuilder(Material.DIAMOND_BOOTS).setDisplayName(engineMessages.getSpectatorItemSpeed4()).build());
      this.a(inventoryMenu);
      this.user.a(inventoryMenu);
   }

   private void a(InventoryMenu inventoryMenu) {
      EngineMessages engineMessages = this.getGame().getEngine().getMessages();
      inventoryMenu.a(21, defaultUser -> {
         this.spectatorOptions.b(!this.spectatorOptions.d());
         if (this.spectatorOptions.d()) {
            this.player.sendMessage(engineMessages.getSpectatorTeleportOn());
         } else {
            this.player.sendMessage(engineMessages.getSpectatorTeleportOff());
         }

         this.a(inventoryMenu);
      }, new ItemBuilder(Material.COMPASS).setDisplayName(this.spectatorOptions.d() ? engineMessages.getSpectatorItemTeleportOff() : engineMessages.getSpectatorItemTeleportOn()).build());
      inventoryMenu.a(22, defaultUser2 -> {
         this.spectatorOptions.c(!this.spectatorOptions.e());
         if (this.spectatorOptions.e()) {
            this.player.sendMessage(engineMessages.getSpectatorNightVisionOn());
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
         } else {
            this.player.sendMessage(engineMessages.getSpectatorNightVisionOff());
            this.player.removePotionEffect(PotionEffectType.NIGHT_VISION);
         }

         this.a(inventoryMenu);
      }, new ItemBuilder(this.spectatorOptions.e() ? VersionAdapters.get().resolveMaterial(ArcadeMaterial.ENDER_EYE) : Material.ENDER_PEARL).setDisplayName(this.spectatorOptions.e() ? engineMessages.getSpectatorItemNightVisionOff() : engineMessages.getSpectatorItemNightVisionOn()).build());
      inventoryMenu.a(23, defaultUser3 -> {
         this.spectatorOptions.a(!this.spectatorOptions.c());
         if (this.spectatorOptions.c()) {
            this.player.sendMessage(engineMessages.getSpectatorFirstPersonOn());
         } else {
            this.player.sendMessage(engineMessages.getSpectatorFirstPersonOff());
         }

         this.a(inventoryMenu);
      }, new ItemBuilder(ArcadeMaterial.CLOCK).setDisplayName(this.spectatorOptions.c() ? engineMessages.getSpectatorItemFirstPersonOff() : engineMessages.getSpectatorItemFirstPersonOn()).build());
   }

   protected void j() {
      this.toUser().a(this.getGame().getManager().getSessions().getGameSearcher());
   }

   public void a(Location location) {
      if (!VersionAdapters.get().isLatestVariant()) {
         location.getChunk().load();
      }
      this.player.teleport(location);
      if (this.getGame().getSettings().isTeleportEffect()) {
         this.player.playEffect(location, Effect.ENDER_SIGNAL, null);
      }
   }

   public void b(List<String> list2) {
      if (list2 != null) {
         this.list = list2;
      }
   }

   public void a(List<String> list2, UnaryOperator<String> unaryOperator) {
      if (list2 != null && !list2.isEmpty()) {
         this.list = new ArrayList<>(list2.size());

         for (String text : list2) {
            this.list.add(unaryOperator.apply(text));
         }
      }
   }

   public void a(GameScoreboard gameScoreboard) {
      gameScoreboard.applyTo(this.player);
   }

   public void a(List<Text> list2, Context context) {
      if (this.playerSidebar == null) {
         this.playerSidebar = this.getGame().getScoreboard().getOrCreateSidebar(this.getGame().getEngine()).createPlayerSidebar(this.player);
      }

      if (this.getGame().getEngine().hasPlaceholderResolver()) {
         this.playerSidebar.a(list2, context, text -> this.getGame().getEngine().getPlaceholderResolver().a(this.player, text));
      } else {
         this.playerSidebar.a(list2, context);
      }
   }

   public void k() {
      if (this.playerSidebar != null) {
         this.playerSidebar.a();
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
      return text.equals("SPECTATOR") ? this.e : this.getGame().getCondition(text);
   }

   public void a(long longVal) {
      Player player = this.spectatorOptions.getPlayer();
      if (this.g() && player != null) {
         if (this.spectatorOptions.d() && longVal % 100L == 0L) {
            Location location = player.getLocation();
            if (Locations.b(location, this.player.getLocation()) >= 200.0) {
               this.player.teleport(location);
            }
         }

         if (this.player.getSpectatorTarget() == player) {
            BaseGamer baseGamer = (BaseGamer)this.getGame().getGamers().c(player);
            if (baseGamer != null && !baseGamer.f()) {
               this.sendActionBar(this.getGame().getMessages().getSpectatorTarget(), baseGamer);
            }
         } else if (player.getWorld() == this.player.getWorld()) {
            this.sendActionBar(this.getGame().getMessages().getSpectatorTargetFirstPerson(), Contexts.a((VariableProvider) text -> {
               if (text.equals("player")) {
                  return player.getName();
               } else {
                  return text.equals("distance") ? Strings.a(this.player.getLocation().distance(player.getLocation()), 1) : null;
               }
            }));
         }
      }
   }

   public void leave() {
      if (MethodSuffixProbe.a(this.getGame().getEngine().getPlugin().getClass())) {
         this.k();
         DefaultEngine defaultEngine = this.getGame().getEngine();
         if (this.getGame().getSettings().isTabPrivate()) {
            PlayerVisibility.b(defaultEngine.getPlugin(), this.player, this.getGame().getGamers(), defaultEngine.getUsers());
         } else {
            PlayerVisibility.a(defaultEngine.getPlugin(), this.player);
         }

         if (this.e) {
            VersionAdapters.get().setCollidable(defaultEngine.getPlatform(), this.player, true);
            if (!this.getSpectatorOptions().f()) {
               this.getGame().getSpectatorTeam().removeEntry(this.player.getName());
            }
         } else {
            this.m();
         }

         this.user.setGamer((ro.fr33styler.arcade.api.engine.game.gamer.Gamer)null);
         this.user.j();
         Bukkit.getPluginManager().callEvent(new GameLeaveEvent(this));

         for (String text : this.list) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), text.replace("%player%", this.player.getName()));
         }

         if (this.getGame().getGamers().size() == 0) {
            this.getGame().resetToWaiting();
         }
      }
   }

   public void a(Map<String, String> map) {
      this.spectatorOptions.a(Float.parseFloat((String)map.get("spectator-speed")));
      this.spectatorOptions.b(Boolean.parseBoolean((String)map.get("spectator-auto-teleport")));
      this.spectatorOptions.c(Boolean.parseBoolean((String)map.get("spectator-night-vision")));
      this.spectatorOptions.a(Boolean.parseBoolean((String)map.get("spectator-first-person-mode")));
   }

   public void b(Map<String, String> map) {
      map.put("spectator-speed", String.valueOf(this.spectatorOptions.b()));
      map.put("spectator-auto-teleport", String.valueOf(this.spectatorOptions.d()));
      map.put("spectator-night-vision", String.valueOf(this.spectatorOptions.e()));
      map.put("spectator-first-person-mode", String.valueOf(this.spectatorOptions.c()));
   }
}
