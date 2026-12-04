package ro.fr33styler.arcade.game.partygames.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.map.AnimalSlaughterMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.junglejump.map.JungleJumpMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.map.PunchTheBatsMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.map.TheFloorIsLavaMap;
import ro.fr33styler.arcade.game.partygames.round.trampolino.map.TrampolinoMap;
import ro.fr33styler.arcade.game.partygames.round.volcano.map.VolcanoMap;

import java.util.Map.Entry;
import org.bukkit.World;

public class PartyGamesSessions extends BaseSessions<PartyGamesGame, PartyGamesMap> {
   private final PartyGamesManager a;

   public PartyGamesSessions(PartyGamesManager var1) {
      super(var1);
      this.a = var1;
   }

   public PartyGamesManager b() {
      return this.a;
   }

   protected PartyGamesMap h(String var1) {
      PartyGamesMap var2 = new PartyGamesMap();
      var2.a(var1);
      return var2;
   }

   protected PartyGamesGame a(PartyGamesMap var1) {
      return new PartyGamesGame(this.a, var1);
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> {
         PartyGamesGame var2 = new PartyGamesGame(this.a, var1);

         for (PartyRoundType var6 : PartyRoundType.values()) {
            if (var6.a(var1) != null) {
               var2.x().add(var6.a(var2));
            }
         }

         this.aAsVoid(var2);
      });
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   public PartyGamesSession aAsSession(PartyGamesGame var1) {
      return var1 == null ? null : new PartyGamesSession(var1);
   }

   protected void a(PartyGamesMap var1, World var2, PartyGamesMap var3) {
      super.a(var1, var2, var3);
      var3.b(Locations.a(var2, var1.e()));
      var3.c(Locations.a(var2, var1.f()));
      var3.d(Locations.a(var2, var1.g()));
      var3.e(Locations.a(var2, var1.h()));
      if (var1.i() != null) {
         AnimalSlaughterMap var4 = new AnimalSlaughterMap();
         var4.a(Locations.a(var2, var1.i().b()));
         var4.a(var1.i().c().a(var2));
         var4.b(Locations.a(var2, var1.i().d()));
         var3.a(var4);
      }

      if (var1.j() != null) {
         AvalancheMap var8 = new AvalancheMap();
         var8.a(Locations.a(var2, var1.j().b()));
         var8.a(var1.j().c().a(var2));
         var8.b(Locations.a(var2, var1.j().d()));
         var8.b(var1.j().e().a(var2));
         var3.a(var8);
      }

      if (var1.k() != null) {
         FrozenFloorMap var9 = new FrozenFloorMap();
         var9.a(Locations.a(var2, var1.k().b()));
         var9.a(var1.k().c().a(var2));
         var9.d().addAll(Locations.a(var2, var1.k().d()));
         var9.b(var1.k().e().a(var2));
         var3.a(var9);
      }

      if (var1.l() != null) {
         HoeHoeHoeMap var10 = new HoeHoeHoeMap();
         var10.a(Locations.a(var2, var1.l().b()));
         var10.a(var1.l().c().a(var2));
         var10.b(Locations.a(var2, var1.l().d()));
         var10.b(var1.l().e().a(var2));
         var3.a(var10);
      }

      if (var1.m() != null) {
         MinecartRacingMap var11 = new MinecartRacingMap();
         var11.a(Locations.a(var2, var1.m().b()));
         var11.a(var1.m().c().a(var2));
         var11.b(var1.m().d().a(var2));
         var11.c(var1.m().e().a(var2));

         for (Entry var6 : var1.m().f().entrySet()) {
            MinecartRacingLane var7 = new MinecartRacingLane();
            var7.a(((MinecartRacingLane)var6.getValue()).a());
            var7.a(Locations.a(var2, ((MinecartRacingLane)var6.getValue()).b()));
            var7.b(Locations.a(var2, ((MinecartRacingLane)var6.getValue()).c()));
            var11.f().put((String)var6.getKey(), var7);
         }

         var3.a(var11);
      }

      if (var1.n() != null) {
         JungleJumpMap var12 = new JungleJumpMap();
         var12.a(Locations.a(var2, var1.n().b()));
         var12.a(var1.n().c().a(var2));
         var12.b(Locations.a(var2, var1.n().d()));
         var12.c(var1.n().f().a(var2));
         var12.b(var1.n().e().a(var2));
         var12.d(var1.n().g().a(var2));
         var3.a(var12);
      }

      if (var1.o() != null) {
         TheFloorIsLavaMap var13 = new TheFloorIsLavaMap();
         var13.a(Locations.a(var2, var1.o().b()));
         var13.a(var1.o().c().a(var2));
         var13.b(Locations.a(var2, var1.o().d()));
         var13.c(var1.o().f().a(var2));
         var13.b(var1.o().e().a(var2));
         var13.d(var1.o().g().a(var2));
         var3.a(var13);
      }

      if (var1.p() != null) {
         PigFishingMap var14 = new PigFishingMap();
         var14.a(Locations.a(var2, var1.p().b()));
         var14.a(var1.p().c().a(var2));
         var14.b(Locations.a(var2, var1.p().d()));

         for (Entry var19 : var1.p().e().entrySet()) {
            PigFishingLane var20 = new PigFishingLane();
            var20.a(((PigFishingLane)var19.getValue()).a());
            var20.a(Locations.a(var2, ((PigFishingLane)var19.getValue()).b()));
            var20.a(((PigFishingLane)var19.getValue()).c().a(var2));
            var20.b(((PigFishingLane)var19.getValue()).d().a(var2));
            var14.e().put((String)var19.getKey(), var20);
         }

         var3.a(var14);
      }

      if (var1.q() != null) {
         PunchTheBatsMap var15 = new PunchTheBatsMap();
         var15.a(Locations.a(var2, var1.q().b()));
         var15.a(var1.q().c().a(var2));
         var15.b(Locations.a(var2, var1.q().d()));
         var15.b(var1.q().e().a(var2));
         var3.a(var15);
      }

      if (var1.r() != null) {
         TrampolinoMap var16 = new TrampolinoMap();
         var16.a(Locations.a(var2, var1.r().b()));
         var16.a(var1.r().c().a(var2));
         var16.b(Locations.a(var2, var1.r().d()));
         var16.b(var1.r().e().a(var2));
         var3.a(var16);
      }

      if (var1.s() != null) {
         VolcanoMap var17 = new VolcanoMap();
         var17.a(Locations.a(var2, var1.s().b()));
         var17.a(var1.s().c().a(var2));
         var17.b(Locations.a(var2, var1.s().d()));
         var17.b(var1.s().e().a(var2));
         var3.a(var17);
      }
   }
}
