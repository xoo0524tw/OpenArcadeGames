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
   private Location topLobby;
   @Setting("top-first")
   private Location topFirst;
   @Setting("top-second")
   private Location topSecond;
   @Setting("top-third")
   private Location topThird;
   @Setting("party-games.animal-slaughter")
   private AnimalSlaughterMap partyGamesAnimalSlaughter;
   @Setting("party-games.avalanche")
   private AvalancheMap partyGamesAvalanche;
   @Setting("party-games.frozen-floor")
   private FrozenFloorMap partyGamesFrozenFloor;
   @Setting("party-games.hoehoehoe")
   private HoeHoeHoeMap partyGamesHoehoehoe;
   @Setting("party-games.minecart-racing")
   private MinecartRacingMap partyGamesMinecartRacing;
   @Setting("party-games.jungle-jump")
   private JungleJumpMap partyGamesJungleJump;
   @Setting("party-games.the-floor-is-lava")
   private TheFloorIsLavaMap partyGamesTheFloorIsLava;
   @Setting("party-games.pig-fishing")
   private PigFishingMap partyGamesPigFishing;
   @Setting("party-games.punch-the-bats")
   private PunchTheBatsMap partyGamesPunchTheBats;
   @Setting("party-games.trampolino")
   private TrampolinoMap partyGamesTrampolino;
   @Setting("party-games.volcano")
   private VolcanoMap partyGamesVolcano;

   @Override
   public String getMode() {
      return "PartyGames";
   }

   public Location getTopLobby() {
      return this.topLobby;
   }

   public void setTopLobby(Location topLobby2) {
      this.topLobby = topLobby2;
   }

   public Location getTopFirst() {
      return this.topFirst;
   }

   public void setTopFirst(Location topFirst2) {
      this.topFirst = topFirst2;
   }

   public Location getTopSecond() {
      return this.topSecond;
   }

   public void setTopSecond(Location topSecond2) {
      this.topSecond = topSecond2;
   }

   public Location getTopThird() {
      return this.topThird;
   }

   public void setTopThird(Location topThird2) {
      this.topThird = topThird2;
   }

   public AnimalSlaughterMap getPartyGamesAnimalSlaughter() {
      return this.partyGamesAnimalSlaughter;
   }

   public void setPartyGamesAnimalSlaughter(AnimalSlaughterMap partyGamesAnimalSlaughter2) {
      this.partyGamesAnimalSlaughter = partyGamesAnimalSlaughter2;
   }

   public AvalancheMap getPartyGamesAvalanche() {
      return this.partyGamesAvalanche;
   }

   public void setPartyGamesAvalanche(AvalancheMap partyGamesAvalanche2) {
      this.partyGamesAvalanche = partyGamesAvalanche2;
   }

   public FrozenFloorMap getPartyGamesFrozenFloor() {
      return this.partyGamesFrozenFloor;
   }

   public void setPartyGamesFrozenFloor(FrozenFloorMap partyGamesFrozenFloor2) {
      this.partyGamesFrozenFloor = partyGamesFrozenFloor2;
   }

   public HoeHoeHoeMap getPartyGamesHoehoehoe() {
      return this.partyGamesHoehoehoe;
   }

   public void setPartyGamesHoehoehoe(HoeHoeHoeMap partyGamesHoehoehoe2) {
      this.partyGamesHoehoehoe = partyGamesHoehoehoe2;
   }

   public MinecartRacingMap getPartyGamesMinecartRacing() {
      return this.partyGamesMinecartRacing;
   }

   public void setPartyGamesMinecartRacing(MinecartRacingMap partyGamesMinecartRacing2) {
      this.partyGamesMinecartRacing = partyGamesMinecartRacing2;
   }

   public JungleJumpMap getPartyGamesJungleJump() {
      return this.partyGamesJungleJump;
   }

   public void setPartyGamesJungleJump(JungleJumpMap partyGamesJungleJump2) {
      this.partyGamesJungleJump = partyGamesJungleJump2;
   }

   public TheFloorIsLavaMap getPartyGamesTheFloorIsLava() {
      return this.partyGamesTheFloorIsLava;
   }

   public void setPartyGamesTheFloorIsLava(TheFloorIsLavaMap partyGamesTheFloorIsLava2) {
      this.partyGamesTheFloorIsLava = partyGamesTheFloorIsLava2;
   }

   public PigFishingMap getPartyGamesPigFishing() {
      return this.partyGamesPigFishing;
   }

   public void setPartyGamesPigFishing(PigFishingMap partyGamesPigFishing2) {
      this.partyGamesPigFishing = partyGamesPigFishing2;
   }

   public PunchTheBatsMap getPartyGamesPunchTheBats() {
      return this.partyGamesPunchTheBats;
   }

   public void setPartyGamesPunchTheBats(PunchTheBatsMap partyGamesPunchTheBats2) {
      this.partyGamesPunchTheBats = partyGamesPunchTheBats2;
   }

   public TrampolinoMap getPartyGamesTrampolino() {
      return this.partyGamesTrampolino;
   }

   public void setPartyGamesTrampolino(TrampolinoMap partyGamesTrampolino2) {
      this.partyGamesTrampolino = partyGamesTrampolino2;
   }

   public VolcanoMap getPartyGamesVolcano() {
      return this.partyGamesVolcano;
   }

   public void setPartyGamesVolcano(VolcanoMap partyGamesVolcano2) {
      this.partyGamesVolcano = partyGamesVolcano2;
   }

   public void clearRoundMap(PartyRoundType partyRoundType) {
      switch (PartyGamesRoundSwitchTable.ROUND_ORDINAL_MAP[partyRoundType.ordinal()]) {
         case 1:
            this.partyGamesAnimalSlaughter = null;
            break;
         case 2:
            this.partyGamesAvalanche = null;
            break;
         case 3:
            this.partyGamesFrozenFloor = null;
            break;
         case 4:
            this.partyGamesHoehoehoe = null;
            break;
         case 5:
            this.partyGamesMinecartRacing = null;
            break;
         case 6:
            this.partyGamesJungleJump = null;
            break;
         case 7:
            this.partyGamesTheFloorIsLava = null;
            break;
         case 8:
            this.partyGamesPigFishing = null;
            break;
         case 9:
            this.partyGamesPunchTheBats = null;
            break;
         case 10:
            this.partyGamesTrampolino = null;
            break;
         case 11:
            this.partyGamesVolcano = null;
      }
   }
}
