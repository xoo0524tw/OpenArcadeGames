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
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.FallingBlock;

public class TrampolinoRound extends PartyRound {
   private int d;
   private final Map<Block, ArmorStand> e = new HashMap<>();

   public TrampolinoRound(PartyGamesGame var1) {
      super(var1);
   }

   public Map<Block, ArmorStand> k() {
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
      this.d = this.c.AAsBlockPartySettings().y();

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

      this.c.s().a(true);
   }

   @Override
   public void h() {
      super.h();
      this.e.values().forEach(var0 -> {
         if (var0.getPassenger() != null) {
            var0.getPassenger().remove();
         }

         var0.remove();
      });
      this.e.clear();
      this.c.s().a(false);
   }

   @Override
   public void a(long var1) {
      if (var1 % 20L == 0L) {
         this.j();
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.c.s().a(this.c.e().aW().a(this));
      }

      super.a(var1);
   }

   public void a(String var1) {
      Material var2 = Material.WEB;
      byte var3 = 0;
      Location var4 = this.b().d();
      int var5 = Randoms.a().nextInt(-15, 15);
      int var6 = Randoms.a().nextInt(-15, 15);
      Location var7 = Locations.a(var4).add(var5, 5.0, var6);
      if ("§a+1".equals(var1)) {
         var7.add(0.0, -3.0, 0.0);
         var2 = Material.WOOL;
         var3 = 5;
      } else if ("§a+3".equals(var1)) {
         var2 = Material.WOOL;
         var3 = 1;
      } else if ("§c+10".equals(var1)) {
         var7.add(0.0, 9.0, 0.0);
         var2 = Material.WOOL;
         var3 = 14;
      }

      ArmorStand var8 = (ArmorStand)var4.getWorld().spawn(var7, ArmorStand.class);
      var8.setGravity(false);
      var8.setVisible(false);
      var8.setMarker(false);
      this.c.j().k().a(var8, true);
      FallingBlock var9 = this.c.getManager().B().a(var7, var2, var3);
      var9.setDropItem(false);
      var9.setCustomName(var1);
      var9.setCustomNameVisible(true);
      this.c.j().k().a(var9, true);
      var8.setPassenger(var9);
      this.e.put(var7.getBlock().getRelative(BlockFace.UP), var8);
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
