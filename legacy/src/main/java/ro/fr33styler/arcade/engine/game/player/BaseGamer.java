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
   private Party d;
   private boolean e;
   private PlayerSidebar f;
   private ScoreboardTeam g;
   private final PlayerHotbar h;
   private final DefaultUser i;
   private List<String> j = List.of();
   private final SpectatorOptions k = new SpectatorOptions();

   public BaseGamer(DefaultUser var1) {
      super(var1.toPlayer());
      this.i = var1;
      this.h = new PlayerHotbar(var1.toPlayer());
   }

   public int getWins() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }

   public int getLoses() {
      return this.c;
   }

   public void b(int var1) {
      this.c = var1;
   }

   public DefaultUser toUser() {
      return this.i;
   }

   public PlayerHotbar b() {
      return this.h;
   }

   public abstract AbstractGame getGame();

   public void a(Text var1) {
      this.sendMessage(var1.a(this));
   }

   public void a(List<Text> var1) {
      this.b(var1, this);
   }

   public void sendActionBar(String var1) {
      super.a(this.getGame().j().k(), var1);
   }

   public void b(Text var1) {
      this.a(this.getGame().j().k(), var1, this);
   }

   public void sendHeaderAndFooter(String var1, String var2) {
      super.a(this.getGame().j().k(), var1, var2);
   }

   public void sendTitle(String var1, String var2, int var3, int var4, int var5) {
      super.a(this.getGame().j().k(), var1, var2, var3, var4, var5);
   }

   public Party d() {
      return (Party)EngineUtils.a(this.d, this.i.getParty());
   }

   public void a(Party var1) {
      this.d = var1;
   }

   public ScoreboardTeam e() {
      return this.g;
   }

   public void a(ScoreboardTeam var1) {
      this.g = var1;
   }

   public boolean f() {
      return this.e;
   }

   public boolean g() {
      return this.e && !this.k.f();
   }

   public SpectatorOptions h() {
      return this.k;
   }

   public void a(boolean var1) {
      this.e = var1;
      Players.a(this);
      if (var1) {
         this.n();
         this.k.d(true);
         this.m();
      } else {
         this.o();
         this.k.d(false);
         this.l();
      }
   }

   public void b(boolean var1) {
      this.e = var1;
      Players.a(this);
      if (var1) {
         this.n();
         this.r();
         this.q();
         this.m();
      } else {
         this.o();
         this.h.a();
         this.l();
      }
   }

   private void l() {
      for (BaseGamer var2 : this.getGame().getGamers()) {
         SpectatorOptions var3 = var2.h();
         if (var2.g() && var3.a() == this.a) {
            if (var3.d() || var3.c()) {
               var2.toPlayer().teleport(this.a);
            }

            if (var3.c()) {
               var2.toPlayer().setGameMode(GameMode.SPECTATOR);
               var2.toPlayer().setSpectatorTarget(this.a);
            }
         }
      }
   }

   private void m() {
      for (BaseGamer var2 : this.getGame().getGamers()) {
         SpectatorOptions var3 = var2.h();
         if (var2.g() && var3.a() == this.a) {
            Player var4 = var2.toPlayer();
            var4.setGameMode(GameMode.SURVIVAL);
            var4.setAllowFlight(true);
            var4.setFlying(true);
            if (!this.k.f()) {
               var3.a(null);
            }
         }
      }
   }

   private void n() {
      this.a.setAllowFlight(true);
      this.a.setFlying(true);
      this.getGame().j().k().a(this.a, false);
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0));
      PlayerVisibility.b(this.getGame().j().getPlugin(), this.a, this.getGame().getGamers());
   }

   private void o() {
      this.getGame().j().k().a(this.a, true);
      PlayerVisibility.a(this.getGame().j().getPlugin(), this.a, this.getGame().getGamers());
   }

   private void q() {
      this.a.setFlySpeed(this.k.b());
      this.a.setWalkSpeed(this.k.b());
      if (this.k.e()) {
         this.a.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
      }
   }

   private void r() {
      this.h.a(0, this::i, new ItemBuilder(Material.COMPASS, 0).a(this.getGame().e().T()).a());
      this.h.a(4, this::s, new ItemBuilder(Material.REDSTONE_COMPARATOR, 0).a(this.getGame().e().U()).a());
      if (!this.getGame().getManager().d().i().c().a()) {
         this.h.a(7, this::j, new ItemBuilder(Material.PAPER, 0).a(this.getGame().e().V()).a());
      }

      this.h
         .a(
            8,
            this::leave,
            new ItemBuilder(this.getGame().AAsBlockPartySettings().k(), this.getGame().AAsBlockPartySettings().l()).a(this.getGame().e().W()).a()
         );
   }

   public void i() {
      this.getGame().c().a(this.i);
   }

   private void s() {
      EngineMessages var1 = this.getGame().j().g();
      InventoryMenu var2 = new InventoryMenu(var1.g(), 36);
      var2.a(11, var2x -> {
         this.a.setFlySpeed(0.2F);
         this.a.setWalkSpeed(0.2F);
         this.k.a(0.2F);
         this.a.sendMessage(var1.s());
      }, new ItemBuilder(Material.LEATHER_BOOTS, 0).a(var1.h()).a());
      var2.a(12, var2x -> {
         this.a.setFlySpeed(0.3F);
         this.a.setWalkSpeed(0.3F);
         this.k.a(0.3F);
         this.a.sendMessage(var1.t());
      }, new ItemBuilder(Material.CHAINMAIL_BOOTS, 0).a(var1.i()).a());
      var2.a(13, var2x -> {
         this.a.setFlySpeed(0.4F);
         this.a.setWalkSpeed(0.4F);
         this.k.a(0.4F);
         this.a.sendMessage(var1.u());
      }, new ItemBuilder(Material.IRON_BOOTS, 0).a(var1.j()).a());
      var2.a(14, var2x -> {
         this.a.setFlySpeed(0.5F);
         this.a.setWalkSpeed(0.5F);
         this.k.a(0.5F);
         this.a.sendMessage(var1.v());
      }, new ItemBuilder(Material.GOLD_BOOTS, 0).a(var1.k()).a());
      var2.a(15, var2x -> {
         this.a.setFlySpeed(0.6F);
         this.a.setWalkSpeed(0.6F);
         this.k.a(0.6F);
         this.a.sendMessage(var1.w());
      }, new ItemBuilder(Material.DIAMOND_BOOTS, 0).a(var1.l()).a());
      this.a(var2);
      this.i.a(var2);
   }

   private void a(InventoryMenu var1) {
      EngineMessages var2 = this.getGame().j().g();
      var1.a(21, var3 -> {
         this.k.b(!this.k.d());
         if (this.k.d()) {
            this.a.sendMessage(var2.y());
         } else {
            this.a.sendMessage(var2.x());
         }

         this.a(var1);
      }, new ItemBuilder(Material.COMPASS, 0).a(this.k.d() ? var2.m() : var2.n()).a());
      var1.a(22, var3 -> {
         this.k.c(!this.k.e());
         if (this.k.e()) {
            this.a.sendMessage(var2.A());
            this.a.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 1));
         } else {
            this.a.sendMessage(var2.o());
            this.a.removePotionEffect(PotionEffectType.NIGHT_VISION);
         }

         this.a(var1);
      }, new ItemBuilder(this.k.e() ? Material.EYE_OF_ENDER : Material.ENDER_PEARL, 0).a(this.k.e() ? var2.z() : var2.p()).a());
      var1.a(23, var3 -> {
         this.k.a(!this.k.c());
         if (this.k.c()) {
            this.a.sendMessage(var2.C());
         } else {
            this.a.sendMessage(var2.B());
         }

         this.a(var1);
      }, new ItemBuilder(Material.WATCH, 0).a(this.k.c() ? var2.q() : var2.r()).a());
   }

   protected void j() {
      this.toUser().a(this.getGame().getManager().getSessions().getGameSearcher());
   }

   public void a(Location var1) {
      var1.getChunk().load();
      this.a.teleport(var1);
      if (this.getGame().AAsBlockPartySettings().j()) {
         this.a.playEffect(var1, Effect.ENDER_SIGNAL, null);
      }
   }

   public void b(List<String> var1) {
      if (var1 != null) {
         this.j = var1;
      }
   }

   public void a(List<String> var1, UnaryOperator<String> var2) {
      if (var1 != null && !var1.isEmpty()) {
         this.j = new ArrayList<>(var1.size());

         for (String var4 : var1) {
            this.j.add(var2.apply(var4));
         }
      }
   }

   public void a(GameScoreboard var1) {
      var1.a(this.a);
   }

   public void a(List<Text> var1, Context var2) {
      if (this.f == null) {
         this.f = this.getGame().k().a(this.getGame().j()).a(this.a);
      }

      if (this.getGame().j().m()) {
         this.f.a(var1, var2, var1x -> this.getGame().j().n().a(this.a, var1x));
      } else {
         this.f.a(var1, var2);
      }
   }

   public void k() {
      if (this.f != null) {
         this.f.a();
      }
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "player" -> this.p();
         case "health" -> String.valueOf((int)(this.a.getHealth() * 5.0));
         case "new_line" -> "\n";
         default -> this.getGame().getVariable(var1);
      };
   }

   public Boolean getCondition(String var1) {
      return var1.equals("SPECTATOR") ? this.e : this.getGame().getCondition(var1);
   }

   public void a(long var1) {
      Player var3 = this.k.a();
      if (this.g() && var3 != null) {
         if (this.k.d() && var1 % 100L == 0L) {
            Location var4 = var3.getLocation();
            if (Locations.b(var4, this.a.getLocation()) >= 200.0) {
               this.a.teleport(var4);
            }
         }

         if (this.a.getSpectatorTarget() == var3) {
            BaseGamer var5 = (BaseGamer)this.getGame().getGamers().c(var3);
            if (var5 != null && !var5.f()) {
               this.a(this.getGame().j().k(), this.getGame().e().y(), var5);
            }
         } else if (var3.getWorld() == this.a.getWorld()) {
            this.a(this.getGame().j().k(), this.getGame().e().z(), Contexts.a((VariableProvider)var2 -> {
               if (var2.equals("player")) {
                  return var3.getName();
               } else {
                  return var2.equals("distance") ? Strings.a(this.a.getLocation().distance(var3.getLocation()), 1) : null;
               }
            }));
         }
      }
   }

   public void leave() {
      if (MethodSuffixProbe.a(this.getGame().j().getPlugin().getClass())) {
         this.k();
         DefaultEngine var1 = this.getGame().j();
         if (this.getGame().AAsBlockPartySettings().i()) {
            PlayerVisibility.b(var1.getPlugin(), this.a, this.getGame().getGamers(), var1.getUsers());
         } else {
            PlayerVisibility.a(var1.getPlugin(), this.a);
         }

         if (this.e) {
            this.getGame().j().k().a(this.a, true);
            if (!this.h().f()) {
               this.getGame().i().b(this.a.getName());
            }
         } else {
            this.m();
         }

         this.i.a((ro.fr33styler.arcade.api.engine.game.gamer.Gamer)null);
         this.i.j();
         Bukkit.getPluginManager().callEvent(new GameLeaveEvent(this));

         for (String var3 : this.j) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), var3.replace("%player%", this.a.getName()));
         }

         if (this.getGame().getGamers().size() == 0) {
            this.getGame().n();
         }
      }
   }

   public void a(Map<String, String> var1) {
      this.k.a(Float.parseFloat((String)var1.get("spectator-speed")));
      this.k.b(Boolean.parseBoolean((String)var1.get("spectator-auto-teleport")));
      this.k.c(Boolean.parseBoolean((String)var1.get("spectator-night-vision")));
      this.k.a(Boolean.parseBoolean((String)var1.get("spectator-first-person-mode")));
   }

   public void b(Map<String, String> var1) {
      var1.put("spectator-speed", String.valueOf(this.k.b()));
      var1.put("spectator-auto-teleport", String.valueOf(this.k.d()));
      var1.put("spectator-night-vision", String.valueOf(this.k.e()));
      var1.put("spectator-first-person-mode", String.valueOf(this.k.c()));
   }
}
