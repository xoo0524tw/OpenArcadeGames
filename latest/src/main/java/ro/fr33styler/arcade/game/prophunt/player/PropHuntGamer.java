package ro.fr33styler.arcade.game.prophunt.player;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntInspection;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntInspectionMarker;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;
import ro.fr33styler.arcade.game.prophunt.statistics.PropHuntStatistics;
import ro.fr33styler.arcade.game.prophunt.team.PropHuntTeam;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PropHuntGamer extends BaseGamer {
   private int b;
   private int c;
   private int d;
   private PropHuntTeam e;
   private PropHuntProp f;
   private int g;
   private int h;
   private int i = -1;
   private int j = -1;
   private int k = -1;
   private final PropHuntGame l;
   private final Map<UUID, PropHuntInspectionMarker> m = new HashMap<>();
   private static final NamespacedKey n = NamespacedKey.minecraft("infinity");

   public PropHuntGamer(PropHuntGame var1, DefaultUser var2) {
      super(var2);
      this.l = var1;
   }

   public PropHuntGame getGame() {
      return this.l;
   }

   public Map<UUID, PropHuntInspectionMarker> m() {
      return this.m;
   }

   public int n() {
      return this.b;
   }

   public int o() {
      return this.c;
   }

   public void c(int var1) {
      this.c = var1;
   }

   public int q() {
      return this.d;
   }

   public void d(int var1) {
      this.d = var1;
   }

   public PropHuntTeam r() {
      return this.e;
   }

   public void a(PropHuntTeam var1) {
      this.e = var1;
   }

   public PropHuntProp s() {
      return this.f;
   }

   public void a(PropHuntProp var1) {
      this.f = var1;
   }

   public void e(int var1) {
      this.k = var1;
   }

   public int t() {
      return this.h;
   }

   public int u() {
      return this.j;
   }

   public void f(int var1) {
      this.j = var1;
   }

   public int v() {
      return this.i;
   }

   public void g(int var1) {
      this.i = var1;
   }

   public void w() {
      if (!this.m.isEmpty()) {
         for (Entry var2 : new ArrayList<>(this.m.entrySet())) {
            this.a((UUID)var2.getKey(), (PropHuntInspectionMarker)var2.getValue());
         }
      }
   }

   public void b(PropHuntProp var1) {
      Context var2 = Contexts.a((VariableProvider) var2x -> var2x.equals("disguise") ? this.l.e().bn().getOrDefault(var1.c().getType().name(), var1.b().name()) : null);
      PropHuntInspectionMarker var3 = this.m.get(var1.a());
      if (var3 == null) {
         this.c(var1);
         this.a.playSound(this.a.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
         this.a(this.l.e().aQ(), var2);
         List var4 = this.l.x().computeIfAbsent(var1.a(), var0 -> new ArrayList());
         var4.add(this.a.getUniqueId());
      } else if (var3.b() == PropHuntInspection.CHECKED) {
         var3.a(PropHuntInspection.SUSPICIOUS);
         var3.a().a(this.l.e().aP());
         var3.a().a(this.a, true);
         this.a.playSound(this.a.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
         this.a(this.l.e().aR(), var2);
      } else if (var3.b() == PropHuntInspection.SUSPICIOUS) {
         this.a.playSound(this.a.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
         this.a(this.l.e().aS(), var2);
         this.a(var1.a(), var3);
      }
   }

   private void c(PropHuntProp var1) {
      Location var2 = var1.e().add(0.0, 0.7, 0.0);
      if (var1.b() == PropHuntPropType.TOOL) {
         var2.add(var2.getDirection().multiply(0.5));
      }

      HologramEntity var3 = this.l.getManager().d().k().a(var2);
      var3.a().setCollidable(false);
      var3.a(this.l.e().aO());
      var3.a(this.a, true);
      this.m().put(var1.a(), new PropHuntInspectionMarker(var3, PropHuntInspection.CHECKED));
   }

   public void a(UUID var1, PropHuntInspectionMarker var2) {
      var2.a().a(this.a, false);
      this.m.remove(var1);
      List var3 = (List)this.l.x().get(var1);
      if (var3.remove(this.a.getUniqueId()) && var3.isEmpty()) {
         this.l.x().remove(var1);
      }
   }

   private void D() {
      ArrayList var1 = new ArrayList();

      for (PropHuntGamer var3 : this.l.getGamers()) {
         var3.a(Sound.ENTITY_GENERIC_EXPLODE, 1.0F, 1.0F);
         if (var3.r() == this.l.r()) {
            Player var4 = var3.toPlayer();
            if (Locations.b(var4.getLocation(), this.f.e()) <= 25.0) {
               var4.setVelocity(this.a.getEyeLocation().getDirection().setY(0.5).multiply(1.2));
               var3.a(this.l.e().aV(), this);
               var1.add(var3.p());
            }
         }
      }

      this.sendMessage(this.l.e().aW());
      if (var1.isEmpty()) {
         this.sendMessage(this.l.e().aX());
      } else {
         Context var5 = Contexts.a((VariableProvider) var1x -> var1x.equals("hit") ? String.join(",", var1) : null);
         this.a(this.l.e().aY(), var5);
      }

      this.h = this.l.AAsBlockPartySettings().p() + 1;
      this.w();
   }

   private void E() {
      Location var1 = this.a.getLocation();
      Block var2 = var1.getBlock();
      if (var2.isEmpty()) {
         this.l.b().add(var2.getState());
         var2.setType(this.f.c().getType());
         this.a.setAllowFlight(true);
         var1.setX(var2.getX() + 0.5);
         var1.setZ(var2.getZ() + 0.5);
         this.a.teleport(var1);
         this.f.a(var1);
         this.f.f();
         this.j = this.l.AAsBlockPartySettings().r();
         this.h = this.l.AAsBlockPartySettings().p() + 1;
      }
   }

   private void F() {
      ArrayList var1 = new ArrayList();

      for (PropHuntGamer var3 : this.l.r().c()) {
         if (Locations.b(var3.toPlayer().getLocation(), this.f.e()) <= 25.0) {
            var3.toPlayer().setWalkSpeed(0.05F);
            var3.toPlayer().getInventory().clear();
            var3.g(this.l.AAsBlockPartySettings().q());
            var3.a(Sound.BLOCK_ANVIL_LAND, 1.0F, 1.0F);
            var3.a(this.l.e().aZ(), this);
            var3.sendMessage(this.l.e().ba());
            var1.add(var3.toPlayer().getName());
         }
      }

      this.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 1.0F);
      this.sendMessage(this.l.e().bb());
      if (var1.isEmpty()) {
         this.sendMessage(this.l.e().bc());
      } else {
         Context var4 = Contexts.a((VariableProvider) var1x -> var1x.equals("hit") ? String.join(",", var1) : null);
         this.a(this.l.e().bd(), var4);
      }

      this.h = this.l.AAsBlockPartySettings().p() + 1;
   }

   public void x() {
      if (this.e == this.l.q()) {
         if (this.h > 0) {
            this.a(this.l.e().be());
            this.a(Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
         } else {
            switch (PropHuntGamerSwitchTable.a[this.f.b().ordinal()]) {
               case 1:
                  this.D();
                  break;
               case 2:
                  this.E();
                  break;
               case 3:
                  this.F();
            }

            this.w();
         }
      } else if (this.e == this.l.r()) {
         PropHuntProp var1 = this.l.b(this.a.getEyeLocation());
         if (var1 == null || var1.d() == null) {
            return;
         }

         PropHuntGamer var2 = (PropHuntGamer)this.l.getGamers().c(var1.d());
         if (var2 == null || var2.f()) {
            return;
         }

         if (var2.u() > 0) {
            this.a.leaveVehicle();
         }

         this.a(var2, 2.0);
      }
   }

   public void y() {
      PropHuntProp var1 = this.l.b(this.a.getEyeLocation());
      if (var1 != null) {
         if (this.e == this.l.r()) {
            if (this.a.getInventory().getItemInMainHand().getType() == Material.BLAZE_ROD) {
               this.b(var1);
            }
         } else {
            if (var1.d() == this.a) {
               return;
            }

            if (var1.d() != null) {
               this.a.playSound(this.a.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
               Context var2 = Contexts.a((VariableProvider) var1x -> var1x.equals("owner") ? var1.d().getName() : null);
               this.a(this.l.e().aT(), var2);
            } else {
               this.a.leaveVehicle();
               this.s().a((org.bukkit.entity.Player)null);
               this.a(var1.e());
               this.a(var1);
               var1.a(this.a);
               this.A();
               this.a(this.l.e().aU());
            }
         }
      }
   }

   public void z() {
      this.a.setWalkSpeed(0.23F);
      this.a.getInventory().setItem(0, new ItemBuilder(Material.IRON_SWORD).a(this.l.e().aI()).a());
      if (this.l.AAsBlockPartySettings().v()) {
         this.a.getInventory().setItem(9, new ItemStack(Material.ARROW));
         this.a.getInventory().setItem(1, new ItemBuilder(Material.BOW).a(this.l.e().aJ()).a(Enchantment.getByKey(n), 1).a(true).a());
      }

      if (this.l.AAsBlockPartySettings().w()) {
         this.a.getInventory().setItem(2, new ItemBuilder(Material.BLAZE_ROD).a(this.l.e().aK()).a(this.l.e().aL()).a());
      }
   }

   public void A() {
      List var1 = this.l.e().bi();
      if (this.f.b() == PropHuntPropType.TNT) {
         var1 = this.l.e().bg();
      } else if (this.f.b() == PropHuntPropType.BLOCK) {
         var1 = this.l.e().bh();
      }

      for (int var2 = 0; var2 < 9; var2++) {
         this.a.getInventory().setItem(var2, new ItemBuilder(Material.CARROT_ON_A_STICK).a(this.l.e().aH()).a(var1).a());
      }
   }

   public void a(PropHuntGamer var1, double var2) {
      if (var1.r() != this.l.r()) {
         var1.w();
         Player var4 = var1.toPlayer();
         var4.getWorld().playEffect(var4.getLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
         this.a(Sound.ENTITY_ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (var1.t() > 0) {
            var4.leaveVehicle();
         }

         if (var4.getHealth() > var2) {
            var4.damage(var2);
         } else {
            Context var5 = Contexts.a(var1, var1x -> var1x.equals("killer") ? this.p() : null);
            this.l.getGamers().a(this.l.e().aG(), var5);
            PropHuntProp var6 = var1.s();
            var6.h();
            this.l.s().remove(var6.a());
            var1.a((PropHuntProp)null);
            var1.b(1);
            this.b++;
            this.l.q().c().remove(var1);
            this.l.q().b().b(var4.getName());
            var4.removePotionEffect(PotionEffectType.INVISIBILITY);
            if (this.l.AAsBlockPartySettings().y()) {
               this.b(true);
               this.l.i().a(var1.p());
            } else {
               this.l.r().b().a(var4.getName());
               var1.a(this.l.r());
               this.l.r().c().add(var1);
               var1.a(this.l.getMap().g());
               Players.a(var1);
               var1.z();
               var1.sendTitle(this.l.e().as(), this.l.e().at().a(var5), 0, 30, 5);
               DefaultEngine var7 = this.l.getManager().d();
               PlayerVisibility.a(this.l.j().getPlugin(), var4, this.l.getGamers());
               this.l.r().b().a(var7.k(), var4, "§a", "", OptionStatus.ALWAYS);
            }

            this.l.y();
         }
      }
   }

   public void B() {
      if (this.e == this.l.q()) {
         if (this.h == 0) {
            this.b(this.l.e().aE());
         } else {
            this.b(this.l.e().aF());
         }

         if (this.h > 0) {
            this.h--;
         }

         this.a.spawnParticle(this.l.getManager().B().a(), this.a.getEyeLocation().add(0.0, 0.5, 0.0), 10);
      }

      if (this.i > 0) {
         this.i--;
      } else if (this.i == 0) {
         this.i = -1;
         this.z();
         this.a.setWalkSpeed(0.2F);
      }

      if (this.j > 0) {
         this.a.setLevel(this.j);
         this.a.setExp((float)this.j / this.l.AAsBlockPartySettings().r());
         this.j--;
      } else if (this.j == 0) {
         this.j = -1;
         this.a.leaveVehicle();
      }

      if (this.k > 0) {
         if (this.k % 10 == 0 || this.k <= 5) {
            for (PropHuntGamer var2 : this.l.q().c()) {
               var2.a(Sound.BLOCK_NOTE_BLOCK_HAT, 1.0F, 1.0F);
               var2.a(this.l.e().bf(), this);
            }

            this.a(Sound.BLOCK_NOTE_BLOCK_HAT, 1.0F, 1.0F);
            this.sendTitle("", this.l.e().ap().a(this), 0, 40, 5);
         }

         this.k--;
      } else if (this.k == 0) {
         this.k = -1;
         this.a.teleport(this.l.getMap().g());
         this.sendTitle("", this.l.e().ah(), 0, 40, 0);
         this.l.q().c().forEach(var1 -> var1.sendTitle("", this.l.e().au(), 0, 40, 0));
      }
   }

   public void C() {
      if (this.g > 0) {
         if (this.g == 3) {
            this.sendActionBar(this.l.e().aM());
            this.a(Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 1.0F, 1.0F);
         }

         this.g--;
         if (this.g == 1) {
            this.sendActionBar(this.l.e().aN());
            this.a(Sound.BLOCK_NOTE_BLOCK_BASEDRUM, 1.0F, 1.2F);
         }
      } else {
         for (PropHuntGamer var2 : this.l.q().c()) {
            if (Locations.b(var2.toPlayer().getLocation(), this.a.getLocation()) <= 25.0) {
               this.g = 3;
               break;
            }
         }
      }
   }

   private void G() {
      PropHuntStatistics var1 = this.l.getManager().getData(this.getUUID());
      if (var1.a()) {
         var1.a(var1.getWins() + this.getWins());
         if (this.getWins() > 0) {
            var1.d(var1.getCurrentWinStreak() + 1);
            if (var1.getWinStreak() < var1.getCurrentWinStreak()) {
               var1.c(var1.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            var1.d(0);
         }

         var1.b(var1.getLoses() + this.getLoses());
         var1.e(var1.d() + this.c);
         var1.f(var1.e() + this.d);
         this.b(var1.b());
         this.l.getManager().BAsBombLobbersStorage().e().b(var1);
         this.l.getManager().BAsBombLobbersStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String var1) {
      if (this.f != null) {
         if (var1.equals("ability")) {
            return switch (PropHuntGamerSwitchTable.a[this.f.b().ordinal()]) {
               case 1 -> this.l.e().ak();
               case 2 -> this.l.e().aj();
               case 3 -> this.l.e().ai();
               default -> throw new IncompatibleClassChangeError();
            };
         }

         if (var1.equals("disguise")) {
            return this.l.e().bn().getOrDefault(this.f.c().getType().name(), this.f.b().name());
         }
      }
      return switch (var1) {
         case "kills" -> String.valueOf(this.b);
         case "team" -> this.e == null ? this.l.e().aD() : this.e.a();
         case "team_color" -> (this.e == null ? ChatColor.GOLD : (this.e == this.l.q() ? ChatColor.AQUA : ChatColor.RED)).toString();
         case "ability_cooldown" -> Strings.a(this.h, this.l.AAsBlockPartySettings().p());
         case "grace_period" -> Strings.a(this.k, this.l.AAsBlockPartySettings().o());
         default -> super.getVariable(var1);
      };
   }

   @Override
   public Boolean getCondition(String var1) {
      return !var1.equals("SEEKER") ? super.getCondition(var1) : this.e == null || this.e == this.l.r();
   }

   @Override
   public void leave() {
      this.G();
      this.l.getGamers().b(this);
      if (this.l.getPhase() == this.l.getPhaseLifecycle().getPlaying()) {
         if (this.f != null) {
            this.f.a((org.bukkit.entity.Player)null);
         }

         if (this.e != null) {
            this.e.c().remove(this);
            this.e.b().b(this.p());
         }

         this.l.y();
      }

      super.leave();
   }
}
