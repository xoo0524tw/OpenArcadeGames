package ro.fr33styler.arcade.game.partygames.round.registry;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.target.SetupTarget;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.PartyGamesManager;
import ro.fr33styler.arcade.game.partygames.map.PartyGamesMap;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.round.AnimalSlaughterRound;
import ro.fr33styler.arcade.game.partygames.round.animalslaughter.setup.AnimalSlaughterSetup;
import ro.fr33styler.arcade.game.partygames.round.avalanche.round.AvalancheRound;
import ro.fr33styler.arcade.game.partygames.round.avalanche.setup.AvalancheSetup;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundSetup;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.round.FrozenFloorRound;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.setup.FrozenFloorSetup;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.round.HoeHoeHoeRound;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.setup.HoeHoeHoeSetup;
import ro.fr33styler.arcade.game.partygames.round.junglejump.round.JungleJumpRound;
import ro.fr33styler.arcade.game.partygames.round.junglejump.setup.JungleJumpSetup;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.round.MinecartRacingRound;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.round.PigFishingRound;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.round.PunchTheBatsRound;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.setup.PunchTheBatsSetup;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.round.TheFloorIsLavaRound;
import ro.fr33styler.arcade.game.partygames.round.thefloorislava.setup.TheFloorIsLavaSetup;
import ro.fr33styler.arcade.game.partygames.round.trampolino.round.TrampolinoRound;
import ro.fr33styler.arcade.game.partygames.round.trampolino.setup.TrampolinoSetup;
import ro.fr33styler.arcade.game.partygames.round.volcano.round.VolcanoRound;
import ro.fr33styler.arcade.game.partygames.round.volcano.setup.VolcanoSetup;

public enum PartyRoundType {
   ANIMAL_SLAUGHTER("AnimalSlaughter", AnimalSlaughterSetup::new, AnimalSlaughterRound::new, PartyGamesMap::i),
   AVALANCHE("Avalanche", AvalancheSetup::new, AvalancheRound::new, PartyGamesMap::j),
   FROZEN_FLOOR("FrozenFloor", FrozenFloorSetup::new, FrozenFloorRound::new, PartyGamesMap::k),
   HOEHOEHOE("HoeHoeHoe", HoeHoeHoeSetup::new, HoeHoeHoeRound::new, PartyGamesMap::l),
   MINECART_RACING("MinecartRacing", MinecartRacingSetup::new, MinecartRacingRound::new, PartyGamesMap::m),
   JUNGLE_JUMP("JungleJump", JungleJumpSetup::new, JungleJumpRound::new, PartyGamesMap::n),
   THE_FLOOR_IS_LAVA("TheFloorIsLava", TheFloorIsLavaSetup::new, TheFloorIsLavaRound::new, PartyGamesMap::o),
   PIG_FISHING("PigFishing", PigFishingSetup::new, PigFishingRound::new, PartyGamesMap::p),
   PUNCH_THE_BATS("PunchTheBats", PunchTheBatsSetup::new, PunchTheBatsRound::new, PartyGamesMap::q),
   TRAMPOLINO("Trampolino", TrampolinoSetup::new, TrampolinoRound::new, PartyGamesMap::r),
   VOLCANO("Volcano", VolcanoSetup::new, VolcanoRound::new, PartyGamesMap::s);

   private static final PartyRoundType[] l = new PartyRoundType[]{ANIMAL_SLAUGHTER, AVALANCHE, FROZEN_FLOOR, HOEHOEHOE, MINECART_RACING, JUNGLE_JUMP, THE_FLOOR_IS_LAVA, PIG_FISHING, PUNCH_THE_BATS, TRAMPOLINO, VOLCANO};
   private final String m;
   private final PartyRoundSetupFactory n;
   private final PartyRoundFactory o;
   private final PartyRoundMapAccessor p;
   private static final PartyRoundType[] q = new PartyRoundType[]{ANIMAL_SLAUGHTER, AVALANCHE, FROZEN_FLOOR, HOEHOEHOE, MINECART_RACING, JUNGLE_JUMP, THE_FLOOR_IS_LAVA, PIG_FISHING, PUNCH_THE_BATS, TRAMPOLINO, VOLCANO};

   PartyRoundType(String var3, PartyRoundSetupFactory var4, PartyRoundFactory var5, PartyRoundMapAccessor var6) {
      this.m = var3;
      this.p = var6;
      this.n = var4;
      this.o = var5;
   }

   public String a() {
      return this.m;
   }

   public PartyRoundMap a(PartyGamesMap var1) {
      return this.p.getMap(var1);
   }

   public PartyRound a(PartyGamesGame var1) {
      return this.o.newPartyGame(var1);
   }

   public PartyRoundSetup a(DefaultUser var1, PartyGamesManager var2, PartyGamesMap var3, SetupTarget var4) {
      return this.n.newSetup(var1, var2, var3, var4);
   }

   public static PartyRoundType a(String var0) {
      for (PartyRoundType var4 : l) {
         if (var4.a().equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public static String[] b() {
      String[] var0 = new String[l.length];

      for (int var1 = 0; var1 < l.length; var1++) {
         var0[var1] = l[var1].a();
      }

      return var0;
   }
}
