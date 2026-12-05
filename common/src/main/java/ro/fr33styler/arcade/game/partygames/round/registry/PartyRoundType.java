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
   ANIMAL_SLAUGHTER("AnimalSlaughter", AnimalSlaughterSetup::new, AnimalSlaughterRound::new, PartyGamesMap::getPartyGamesAnimalSlaughter),
   AVALANCHE("Avalanche", AvalancheSetup::new, AvalancheRound::new, PartyGamesMap::getPartyGamesAvalanche),
   FROZEN_FLOOR("FrozenFloor", FrozenFloorSetup::new, FrozenFloorRound::new, PartyGamesMap::getPartyGamesFrozenFloor),
   HOEHOEHOE("HoeHoeHoe", HoeHoeHoeSetup::new, HoeHoeHoeRound::new, PartyGamesMap::getPartyGamesHoehoehoe),
   MINECART_RACING("MinecartRacing", MinecartRacingSetup::new, MinecartRacingRound::new, PartyGamesMap::getPartyGamesMinecartRacing),
   JUNGLE_JUMP("JungleJump", JungleJumpSetup::new, JungleJumpRound::new, PartyGamesMap::getPartyGamesJungleJump),
   THE_FLOOR_IS_LAVA("TheFloorIsLava", TheFloorIsLavaSetup::new, TheFloorIsLavaRound::new, PartyGamesMap::getPartyGamesTheFloorIsLava),
   PIG_FISHING("PigFishing", PigFishingSetup::new, PigFishingRound::new, PartyGamesMap::getPartyGamesPigFishing),
   PUNCH_THE_BATS("PunchTheBats", PunchTheBatsSetup::new, PunchTheBatsRound::new, PartyGamesMap::getPartyGamesPunchTheBats),
   TRAMPOLINO("Trampolino", TrampolinoSetup::new, TrampolinoRound::new, PartyGamesMap::getPartyGamesTrampolino),
   VOLCANO("Volcano", VolcanoSetup::new, VolcanoRound::new, PartyGamesMap::getPartyGamesVolcano);

   private static final PartyRoundType[] VALUES = values();
   private final String id;
   private final PartyRoundSetupFactory partyRoundSetupFactory;
   private final PartyRoundFactory partyRoundFactory;
   private final PartyRoundMapAccessor partyRoundMapAccessor;
   private static final PartyRoundType[] ENUM_VALUES = values();

   PartyRoundType(String text, PartyRoundSetupFactory partyRoundSetupFactory2, PartyRoundFactory partyRoundFactory2, PartyRoundMapAccessor partyRoundMapAccessor2) {
      this.id = text;
      this.partyRoundMapAccessor = partyRoundMapAccessor2;
      this.partyRoundSetupFactory = partyRoundSetupFactory2;
      this.partyRoundFactory = partyRoundFactory2;
   }

   public String getId() {
      return this.id;
   }

   public PartyRoundMap getRoundMap(PartyGamesMap partyGamesMap) {
      return this.partyRoundMapAccessor.getMap(partyGamesMap);
   }

   public PartyRound createRound(PartyGamesGame partyGamesGame) {
      return this.partyRoundFactory.newPartyGame(partyGamesGame);
   }

   public PartyRoundSetup createSetup(DefaultUser defaultUser, PartyGamesManager partyGamesManager, PartyGamesMap partyGamesMap, SetupTarget setupTarget) {
      return this.partyRoundSetupFactory.newSetup(defaultUser, partyGamesManager, partyGamesMap, setupTarget);
   }

   public static PartyRoundType byId(String text) {
      for (PartyRoundType partyRoundType : VALUES) {
         if (partyRoundType.getId().equals(text)) {
            return partyRoundType;
         }
      }

      return null;
   }

   public static String[] getIds() {
      String[] texts = new String[VALUES.length];

      for (int index = 0; index < VALUES.length; index++) {
         texts[index] = VALUES[index].getId();
      }

      return texts;
   }
}
