package ro.fr33styler.arcade.game.partygames.map;

import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.map.AnimalSlaughterMap;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.junglejump.map.JungleJumpMap;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingMap;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingMap;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.map.PunchTheBatsMap;
import ro.fr33styler.arcade.game.partygames.round.registry.PartyRoundType;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.map.TheFloorIsLavaMap;
import ro.fr33styler.arcade.game.partygames.round.trampolino.map.TrampolinoMap;
import ro.fr33styler.arcade.game.partygames.round.volcano.map.VolcanoMap;

import org.bukkit.Location;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PartyGamesMap extends BaseGameMap {
   @Setting("top-lobby")
   private Location a;
   @Setting("top-first")
   private Location b;
   @Setting("top-second")
   private Location c;
   @Setting("top-third")
   private Location d;
   @Setting("party-games.animal-slaughter")
   private AnimalSlaughterMap e;
   @Setting("party-games.avalanche")
   private AvalancheMap f;
   @Setting("party-games.frozen-floor")
   private FrozenFloorMap g;
   @Setting("party-games.hoehoehoe")
   private HoeHoeHoeMap h;
   @Setting("party-games.minecart-racing")
   private MinecartRacingMap i;
   @Setting("party-games.jungle-jump")
   private JungleJumpMap j;
   @Setting("party-games.the-floor-is-lava")
   private TheFloorIsLavaMap k;
   @Setting("party-games.pig-fishing")
   private PigFishingMap l;
   @Setting("party-games.punch-the-bats")
   private PunchTheBatsMap m;
   @Setting("party-games.trampolino")
   private TrampolinoMap n;
   @Setting("party-games.volcano")
   private VolcanoMap o;

   @Override
   public String a() {
      return "PartyGames";
   }

   public Location e() {
      return this.a;
   }

   public void b(Location var1) {
      this.a = var1;
   }

   public Location f() {
      return this.b;
   }

   public void c(Location var1) {
      this.b = var1;
   }

   public Location g() {
      return this.c;
   }

   public void d(Location var1) {
      this.c = var1;
   }

   public Location h() {
      return this.d;
   }

   public void e(Location var1) {
      this.d = var1;
   }

   public AnimalSlaughterMap i() {
      return this.e;
   }

   public void a(AnimalSlaughterMap var1) {
      this.e = var1;
   }

   public AvalancheMap j() {
      return this.f;
   }

   public void a(AvalancheMap var1) {
      this.f = var1;
   }

   public FrozenFloorMap k() {
      return this.g;
   }

   public void a(FrozenFloorMap var1) {
      this.g = var1;
   }

   public HoeHoeHoeMap l() {
      return this.h;
   }

   public void a(HoeHoeHoeMap var1) {
      this.h = var1;
   }

   public MinecartRacingMap m() {
      return this.i;
   }

   public void a(MinecartRacingMap var1) {
      this.i = var1;
   }

   public JungleJumpMap n() {
      return this.j;
   }

   public void a(JungleJumpMap var1) {
      this.j = var1;
   }

   public TheFloorIsLavaMap o() {
      return this.k;
   }

   public void a(TheFloorIsLavaMap var1) {
      this.k = var1;
   }

   public PigFishingMap p() {
      return this.l;
   }

   public void a(PigFishingMap var1) {
      this.l = var1;
   }

   public PunchTheBatsMap q() {
      return this.m;
   }

   public void a(PunchTheBatsMap var1) {
      this.m = var1;
   }

   public TrampolinoMap r() {
      return this.n;
   }

   public void a(TrampolinoMap var1) {
      this.n = var1;
   }

   public VolcanoMap s() {
      return this.o;
   }

   public void a(VolcanoMap var1) {
      this.o = var1;
   }

   public void a(PartyRoundType var1) {
      switch (PartyGamesRoundSwitchTable.a[var1.ordinal()]) {
         case 1:
            this.e = null;
            break;
         case 2:
            this.f = null;
            break;
         case 3:
            this.g = null;
            break;
         case 4:
            this.h = null;
            break;
         case 5:
            this.i = null;
            break;
         case 6:
            this.j = null;
            break;
         case 7:
            this.k = null;
            break;
         case 8:
            this.l = null;
            break;
         case 9:
            this.m = null;
            break;
         case 10:
            this.n = null;
            break;
         case 11:
            this.o = null;
      }
   }
}
