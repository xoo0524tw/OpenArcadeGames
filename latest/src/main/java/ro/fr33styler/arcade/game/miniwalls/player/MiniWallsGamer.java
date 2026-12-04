package ro.fr33styler.arcade.game.miniwalls.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.item.material.Materials;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKit;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKits;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.EntityEffect;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Skeleton;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsGamer extends BaseGamer implements Context, MiniWallsTeamMember {
   private int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int h;
   private int i;
   private MiniWallsKit j;
   private ItemStack[] k;
   private ItemStack[] l;
   private MiniWallsTeamContext m;
   private MiniWallsTeamContext n;
   private final MiniWallsGame o;
   private MiniWallsKit p = MiniWallsKits.a;
   private MiniWallsGamer q;

   public MiniWallsGamer(MiniWallsGame var1, DefaultUser var2) {
      super(var2);
      this.o = var1;
   }

   public MiniWallsKit l() {
      return this.p;
   }

   public void a(MiniWallsKit var1) {
      this.p = var1;
   }

   public MiniWallsKit m() {
      return this.j;
   }

   public void b(MiniWallsKit var1) {
      this.j = var1;
   }

   public ItemStack[] n() {
      return this.k;
   }

   public void a(ItemStack[] var1) {
      this.k = var1;
   }

   public ItemStack[] o() {
      return this.l;
   }

   public void b(ItemStack[] var1) {
      this.l = var1;
   }

   public void c(int var1) {
      this.h = var1;
   }

   public MiniWallsGame getGame() {
      return this.o;
   }

   public int r() {
      return this.b;
   }

   public void d(int var1) {
      this.b = var1;
   }

   public int s() {
      return this.c;
   }

   public void e(int var1) {
      this.c = var1;
   }

   public int t() {
      return this.d;
   }

   public void f(int var1) {
      this.d = var1;
   }

   public int u() {
      return this.e;
   }

   public void g(int var1) {
      this.e = var1;
   }

   public int v() {
      return this.f;
   }

   public void h(int var1) {
      this.f = var1;
   }

   public int w() {
      return this.g;
   }

   public void i(int var1) {
      this.g = var1;
   }

   public MiniWallsTeamContext x() {
      return this.m;
   }

   public void a(MiniWallsTeamContext var1) {
      this.m = var1;
   }

   public MiniWallsTeamContext y() {
      return this.n;
   }

   public void b(MiniWallsTeamContext var1) {
      this.n = var1;
   }

   public void a(MiniWallsGamer var1) {
      this.q = var1;
   }

   public MiniWallsGamer z() {
      return this.q;
   }

   public void j(int var1) {
      this.i = var1;
   }

   private void c(boolean var1) {
      MiniWallsStatistics var2 = this.o.getManager().getData(this.getUUID());
      this.b(var2.b());
      if (var1) {
         this.o.getManager().a(this.getUUID(), this);
      } else if (var2.a()) {
         this.o.getManager().BAsBombLobbersStorage().e().c(var2);
      }
   }

   @Override
   public String getVariable(String var1) {
      return switch (var1) {
         case "respawn" -> String.valueOf(this.h);
         case "kit" -> this.p.a(this.o.e());
         case "color" -> (this.m == null ? ChatColor.GOLD : this.m.g().a().c()).toString();
         case "team" -> this.m == null ? this.o.e().aj() : this.m.g().a().a(this.o.e());
         case "deaths" -> String.valueOf(this.b);
         case "kills" -> String.valueOf(this.c);
         case "final_kills" -> String.valueOf(this.d);
         case "arrows_shot" -> String.valueOf(this.e);
         default -> super.getVariable(var1);
      };
   }

   @Override
   public void leave() {
      this.o.getGamers().b(this);
      if (this.o.getPhase() == this.o.getPhaseLifecycle().getPlaying()) {
         this.o.o().a(this.a);
         if (this.h().g()) {
            this.c(false);
         } else {
            this.m.j().remove(this);
            this.m.d().b(this.a.getName());

            for (MiniWallsGamer var2 : this.o.getGamers()) {
               if (var2.z() == this) {
                  var2.a((MiniWallsGamer)null);
               }
            }

            if (this.m.k()) {
               this.j = this.p;
               this.k = this.a.getInventory().getContents();
               this.l = this.a.getInventory().getArmorContents();
               this.o.A().put(this.a.getUniqueId(), new MiniWallsTeam(this));
               this.o.getManager().getSessions().e().put(this.a.getUniqueId(), this.o.getMap().getId());
               this.c(false);
            } else {
               this.c(true);
               this.o.E();
            }
         }
      } else {
         this.c(this.o.getPhase() != this.o.getPhaseLifecycle().getWaiting());
      }

      super.leave();
   }

   public MiniWallsGamer A() {
      double var1 = 0.0;
      MiniWallsGamer var3 = null;

      for (MiniWallsGamer var5 : this.o.getGamers()) {
         if (!var5.f() && var5.x() != this.m) {
            double var6 = this.a.getLocation().distanceSquared(this.a.getLocation());
            if (var3 == null || var1 > var6) {
               var3 = var5;
               var1 = var6;
            }
         }
      }

      return var3;
   }

   private void a(MiniWallsKit var1, int var2) {
      if (this.p == var1) {
         this.a.sendMessage(this.o.e().aC());
      } else {
         this.p = var1;
         this.a.sendMessage(this.o.e().aB().a(this));
         this.k(var2);
      }

      this.a.playSound(this.a.getLocation(), Sound.BLOCK_STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
   }

   private void c(MiniWallsTeamContext var1) {
      if (this.n == var1) {
         this.a.sendMessage(this.o.e().aE());
         this.a(Sound.ENTITY_ENDERMAN_TELEPORT, 1.0F, 1.0F);
      } else {
         this.n = var1;
         this.a(Sound.BLOCK_STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
         this.a.sendMessage(this.o.e().aF().a(var1));
         this.B();
      }
   }

   public void k(int var1) {
      int var2 = var1;

      for (MiniWallsKit var6 : MiniWallsKits.a()) {
         this.b().a(var2++, () -> this.a(var6, var1), var6.a(this.o.e(), this.p));
      }
   }

   public void B() {
      int var1 = 4;

      for (MiniWallsTeamContext var5 : this.o.D()) {
         ItemBuilder var6 = new ItemBuilder(var5.g().a().a());
         var6.a(this.o.e().aD().a(var5));
         if (this.n == var5) {
            var6.a(Enchantment.ARROW_INFINITE, 1).a(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
         }

         this.b().a(var1++, () -> this.c(var5), var6.a());
      }
   }

   public void C() {
      this.b++;
      this.a.playEffect(EntityEffect.HURT);
      Skeleton var1 = (Skeleton)this.a.getWorld().spawn(this.a.getLocation(), Skeleton.class, var1x -> {
         var1x.setSilent(true);
         var1x.getEquipment().clear();
         var1x.getEquipment().setArmorContents(this.a.getInventory().getArmorContents());
         var1x.getEquipment().setItemInMainHand(this.a.getInventory().getItemInMainHand());
         var1x.getEquipment().setItemInOffHand(this.a.getInventory().getItemInOffHand());
      });
      this.o.z().add(var1);
      var1.damage(var1.getHealth());
      if (this.q != null) {
         this.q.e(this.q.s() + 1);
         this.q.a(Sound.ENTITY_ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (!this.q.f()) {
            this.q.a.setHealth(Math.min(20.0, this.q.a.getHealth() + this.q.l().d()));
         }
      }

      if (this.m.k()) {
         this.j = this.p;
         this.k = this.a.getInventory().getContents();
         this.l = this.a.getInventory().getArmorContents();
         this.h = Locations.b(this.a.getLocation(), this.m.g().b()) <= this.o.AAsBlockPartySettings().w() ? 12 : 6;
         this.a(true);
         this.k(3);
      } else {
         this.b(true);
         this.m.j().remove(this);
         this.a.teleport(this.o.getMap().f());
         if (this.q != null) {
            this.q.f(this.q.t() + 1);
         }

         for (MiniWallsGamer var3 : this.o.getGamers()) {
            if (var3.q == var3) {
               var3.q = null;
            }
         }

         this.o.E();
      }

      this.q = null;
   }

   public void b(long var1) {
      if (var1 % 20L == 0L && this.f() && this.h().f()) {
         if (this.h > 0) {
            this.h--;
            this.sendTitle(this.o.e().aL(), this.o.e().aM().a(this), 0, 30, 0);
         } else {
            this.a(false);
            this.b().a();
            this.a.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
            if (this.j == this.p) {
               this.a.getInventory().setContents(this.k);
               this.a.getInventory().setItem(8, new ItemStack(Material.ARROW, this.p.b()));
            } else {
               this.p.a(this, false);

               for (ItemStack var6 : this.k) {
                  if (var6 != null && Materials.a(var6.getType())) {
                     this.a.getInventory().addItem(new ItemStack[]{var6});
                  }
               }
            }

            this.a.getInventory().setArmorContents(this.l);
            this.a.teleport(this.m.g().b());
         }
      }

      if (this.i > 0) {
         this.i--;
         if (this.f()) {
            this.a.setExp(0.0F);
         } else if (this.i == 0) {
            ItemStack var7 = this.a.getInventory().getItem(8);
            if (var7 == null) {
               var7 = new ItemStack(Material.ARROW);
               var7.setAmount(0);
            }

            var7.setAmount(var7.getAmount() + 1);
            if (var7.getAmount() < this.p.b()) {
               this.i = this.p.c() * 20;
            }

            this.a.playSound(this.a.getLocation(), Sound.ENTITY_ITEM_PICKUP, 1.0F, 1.0F);
            this.a.getInventory().setItem(8, var7);
            this.a.setExp(0.0F);
         } else if (var1 % 2L == 0L) {
            this.a.setExp(1.0F - this.i / (this.p.c() * 20.0F));
         }
      }
   }

   @Override
   public void a(Map<String, String> var1) {
      super.a(var1);
      this.p = MiniWallsKits.a((String)var1.get("kit"));
      if (!this.f()) {
         this.k(0);
      }
   }

   @Override
   public void b(Map<String, String> var1) {
      super.b(var1);
      var1.put("kit", this.p.a());
   }
}
