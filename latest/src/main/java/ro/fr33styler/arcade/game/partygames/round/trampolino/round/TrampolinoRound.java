package ro.fr33styler.arcade.game.partygames.round.trampolino.round;

import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.trampolino.map.TrampolinoMap;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;

public class TrampolinoRound extends PartyRound {
   private int d;
   private final Map<Block, FallingBlock> e = new HashMap<>();

   public TrampolinoRound(PartyGamesGame var1) {
      super(var1);
   }

   public Map<Block, FallingBlock> k() {
      return this.e;
   }

   @Override
   public String a() {
      return this.c.e().aF();
   }

   public TrampolinoMap b() {
      return this.c.getMap().r();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      this.d = this.c.AAsBlockPartySettings().x();

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
         }

         var2.a(this.c());
         var2.b(this.c.e().bl(), this.c);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.a("BOOSTER");

      for (int var1 = 0; var1 < 7; var1++) {
         this.a("§a+1");
      }

      for (int var2 = 0; var2 < 5; var2++) {
         this.a("§a+3");
      }

      for (int var3 = 0; var3 < 4; var3++) {
         this.a("§c+10");
      }

      this.c.s().setVisible(true);
   }

   @Override
   public void h() {
      super.h();
      this.e.values().forEach(Entity::remove);
      this.e.clear();
      this.c.s().setVisible(false);
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         this.j();

         for (FallingBlock var4 : this.e.values()) {
            var4.setTicksLived(1);
         }

         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.c.s().setTitle(this.c.e().aW().a(this));
      }

      super.a(var1);
   }

   public void a(String var1) {
      Material var2 = Material.COBWEB;
      Location var3 = this.b().d();
      int var4 = Randoms.a().nextInt(-15, 15);
      int var5 = Randoms.a().nextInt(-15, 15);
      Location var6 = Locations.a(var3).add(var4, 6.0, var5);
      if ("§a+1".equals(var1)) {
         var6.add(0.0, -3.0, 0.0);
         var2 = Material.LIME_WOOL;
      } else if ("§a+3".equals(var1)) {
         var2 = Material.ORANGE_WOOL;
      } else if ("§c+10".equals(var1)) {
         var6.add(0.0, 9.0, 0.0);
         var2 = Material.RED_WOOL;
      }

      FallingBlock var7 = var3.getWorld().spawnFallingBlock(var6, var2.createBlockData());
      var7.setGravity(false);
      var7.setTicksLived(1);
      var7.setDropItem(false);
      var7.setInvulnerable(true);
      var7.setCustomName(var1);
      var7.setCustomNameVisible(true);
      this.e.put(var6.getBlock().getRelative(BlockFace.UP), var7);
   }

   @Override
   public String getVariable(String var1) {
      if (var1.equals("countdown")) {
         return this.c.q() ? String.valueOf(this.d) : null;
      } else {
         return super.getVariable(var1);
      }
   }
}
