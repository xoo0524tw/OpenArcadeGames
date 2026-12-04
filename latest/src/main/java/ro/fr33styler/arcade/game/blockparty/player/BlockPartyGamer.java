package ro.fr33styler.arcade.game.blockparty.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.world.block.BlockFloodFill;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram;
import ro.fr33styler.arcade.game.blockparty.statistics.BlockPartyStatistics;
import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.Map;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class BlockPartyGamer extends BaseGamer {
   private int b;
   private int c;
   private boolean d;
   private final BlockPartyGame e;

   public BlockPartyGamer(BlockPartyGame var1, DefaultUser var2) {
      super(var2);
      this.e = var1;
   }

   public BlockPartyGame getGame() {
      return this.e;
   }

   public int m() {
      return this.b;
   }

   public void c(int var1) {
      this.b = var1;
   }

   public int n() {
      return this.c;
   }

   public void d(int var1) {
      this.c = var1;
   }

   public boolean o() {
      return this.d;
   }

   public void q() {
      Runnable var1 = () -> {
         this.d = !this.d;
         this.q();
         this.a(Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      };
      String var2 = this.d ? this.e.e().ag() : this.e.e().ah();
      this.b().a(7, var1, new ItemBuilder(Material.JUKEBOX).a(var2).a());
   }

   public void r() {
      this.b(this.getLoses() + 1);
      this.b(true);
      this.a(this.e.getMap().f());
      this.e.getGamers().a(this.e.e().al(), this);
   }

   public void s() {
      Block var1 = this.e.x().block();
      var1.setType(Material.AIR);
      this.e.y().b(this.e.x().hologram());
      this.e.a((ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram)null);
      switch (Randoms.a().nextInt(7)) {
         case 0:
            this.a(var1);
            break;
         case 1:
            this.t();
            break;
         case 2:
            this.u();
            break;
         case 3:
            this.v();
            break;
         case 4:
            this.w();
            break;
         case 5:
            this.x();
            break;
         case 6:
            this.y();
      }
   }

   private void a(Block var1) {
      BlockFloodFill.a(4, var1.getRelative(0, -1, 0), var1x -> {
         if (this.e.getMap().h().a(var1x) && Randoms.a().nextFloat() <= 0.9F) {
            var1x.setType(this.e.AAsBlockPartyDyeColor().a(this.e.AAsBlockPartySettings().s()));
         }
      });

      for (BlockPartyGamer var3 : this.e.getGamers()) {
         var3.a(Sound.ENTITY_GENERIC_EXPLODE, 1.0F, 1.0F);
         var3.a(this.e.e().bf(), this);
      }
   }

   private void t() {
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 210, 0, false, false, false));
      this.a(this.e.e().bg());
      this.z();
   }

   private void u() {
      this.a.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.FEATHER).a(this.e.e().bd()).a()});
      this.z();
   }

   private void v() {
      this.a.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.ENDER_PEARL).a(this.e.e().bc()).a()});
      this.z();
   }

   private void w() {
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 210, 0, false, false, false));
      this.a(this.e.e().bh());
      this.z();
   }

   private void x() {
      this.a.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 210, 250, false, false, false));
      this.a(this.e.e().bi());
      this.z();
   }

   private void y() {
      Cuboid var1 = this.e.getMap().h();
      int var2 = Randoms.a().nextInt(var1.c().getBlockX() - var1.b().getBlockX() + 1);
      int var3 = Randoms.a().nextInt(var1.c().getBlockZ() - var1.b().getBlockZ() + 1);
      this.a.teleport(Locations.a(var1.b()).add(var2, 1.0, var3));
      this.a(this.e.e().bj());
      this.z();
   }

   private void z() {
      for (BlockPartyGamer var2 : this.e.getGamers()) {
         var2.a(Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.0F);
         var2.a(this.e.e().be(), this);
      }
   }

   private void A() {
      BlockPartyStatistics var1 = this.e.getManager().getData(this.getUUID());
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
         var1.e(var1.d() + this.b);
         this.b(var1.b());
         this.e.getManager().BAsBombLobbersStorage().e().b(var1);
         this.e.getManager().BAsBombLobbersStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("power_ups")) {
         return String.valueOf(this.c);
      } else {
         return var1.equals("points") ? String.valueOf(this.b) : super.getVariable(var1);
      }
   }

   @Override
   public void a(Map<String, String> var1) {
      super.a(var1);
      this.d = Boolean.parseBoolean((String)var1.get("music"));
      this.q();
   }

   @Override
   public void b(Map<String, String> var1) {
      super.b(var1);
      var1.put("music", String.valueOf(this.d));
   }

   @Override
   public void leave() {
      this.A();
      this.e.getGamers().b(this);
      if (this.e.getPhase() == this.e.getPhaseLifecycle().getEnding()) {
         for (Npc var4 : this.e.v()) {
            var4.a(this.a);
            var4.a(this.a, false);
         }
      } else if (this.e.getPhase() == this.e.getPhaseLifecycle().getPlaying()) {
         if (this.e.getGamers().a() == 1) {
            this.e.H();
         } else {
            if (this.e.B() != null) {
               this.e.B().b(this.a);
            }

            this.e.q().b(this.a.getName());
            this.e.p().removePlayer(this.a);
         }
      }

      super.leave();
   }
}
