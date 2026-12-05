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

   public PartyGamesSessions(PartyGamesManager partyGamesManager) {
      super(partyGamesManager);
      this.a = partyGamesManager;
   }

   public PartyGamesManager getManager() {
      return this.a;
   }

   protected PartyGamesMap h(String text) {
      PartyGamesMap partyGamesMap = new PartyGamesMap();
      partyGamesMap.setId(text);
      return partyGamesMap;
   }

   protected PartyGamesGame a(PartyGamesMap partyGamesMap) {
      return new PartyGamesGame(this.a, partyGamesMap);
   }

   @Override
   public void a() {
      this.a.getStorage().getStorage().a(partyGamesMap -> {
         PartyGamesGame partyGamesGame = new PartyGamesGame(this.a, partyGamesMap);

         for (PartyRoundType partyRoundType : PartyRoundType.values()) {
            if (partyRoundType.a(partyGamesMap) != null) {
               partyGamesGame.getRoundQueue().add(partyRoundType.a(partyGamesGame));
            }
         }

         this.registerGame(partyGamesGame);
      });
      this.a.getStorage().getStorage5().a(this::b);
   }

   public PartyGamesSession createSession(PartyGamesGame partyGamesGame) {
      return partyGamesGame == null ? null : new PartyGamesSession(partyGamesGame);
   }

   protected void a(PartyGamesMap partyGamesMap, World world, PartyGamesMap partyGamesMap2) {
      super.a(partyGamesMap, world, partyGamesMap2);
      partyGamesMap2.setTopLobby(Locations.a(world, partyGamesMap.getTopLobby()));
      partyGamesMap2.setTopFirst(Locations.a(world, partyGamesMap.getTopFirst()));
      partyGamesMap2.setTopSecond(Locations.a(world, partyGamesMap.getTopSecond()));
      partyGamesMap2.setTopThird(Locations.a(world, partyGamesMap.getTopThird()));
      if (partyGamesMap.getPartyGamesAnimalSlaughter() != null) {
         AnimalSlaughterMap animalSlaughterMap = new AnimalSlaughterMap();
         animalSlaughterMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesAnimalSlaughter().getSpectator()));
         animalSlaughterMap.setPlayZone(partyGamesMap.getPartyGamesAnimalSlaughter().getPlayZone().a(world));
         animalSlaughterMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesAnimalSlaughter().getSpawn()));
         partyGamesMap2.setPartyGamesAnimalSlaughter(animalSlaughterMap);
      }

      if (partyGamesMap.getPartyGamesAvalanche() != null) {
         AvalancheMap avalancheMap = new AvalancheMap();
         avalancheMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesAvalanche().getSpectator()));
         avalancheMap.setPlayZone(partyGamesMap.getPartyGamesAvalanche().getPlayZone().a(world));
         avalancheMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesAvalanche().getSpawn()));
         avalancheMap.setFloorZone(partyGamesMap.getPartyGamesAvalanche().getFloorZone().a(world));
         partyGamesMap2.setPartyGamesAvalanche(avalancheMap);
      }

      if (partyGamesMap.getPartyGamesFrozenFloor() != null) {
         FrozenFloorMap frozenFloorMap = new FrozenFloorMap();
         frozenFloorMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesFrozenFloor().getSpectator()));
         frozenFloorMap.setPlayZone(partyGamesMap.getPartyGamesFrozenFloor().getPlayZone().a(world));
         frozenFloorMap.getSpawns().addAll(Locations.a(world, partyGamesMap.getPartyGamesFrozenFloor().getSpawns()));
         frozenFloorMap.setFloorZone(partyGamesMap.getPartyGamesFrozenFloor().getFloorZone().a(world));
         partyGamesMap2.setPartyGamesFrozenFloor(frozenFloorMap);
      }

      if (partyGamesMap.getPartyGamesHoehoehoe() != null) {
         HoeHoeHoeMap hoeHoeHoeMap = new HoeHoeHoeMap();
         hoeHoeHoeMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesHoehoehoe().getSpectator()));
         hoeHoeHoeMap.setPlayZone(partyGamesMap.getPartyGamesHoehoehoe().getPlayZone().a(world));
         hoeHoeHoeMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesHoehoehoe().getSpawn()));
         hoeHoeHoeMap.setFloorZone(partyGamesMap.getPartyGamesHoehoehoe().getFloorZone().a(world));
         partyGamesMap2.setPartyGamesHoehoehoe(hoeHoeHoeMap);
      }

      if (partyGamesMap.getPartyGamesMinecartRacing() != null) {
         MinecartRacingMap minecartRacingMap = new MinecartRacingMap();
         minecartRacingMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesMinecartRacing().getSpectator()));
         minecartRacingMap.setPlayZone(partyGamesMap.getPartyGamesMinecartRacing().getPlayZone().a(world));
         minecartRacingMap.setBreakZone(partyGamesMap.getPartyGamesMinecartRacing().getBreakZone().a(world));
         minecartRacingMap.setFinishZone(partyGamesMap.getPartyGamesMinecartRacing().getFinishZone().a(world));

         for (Entry entry : partyGamesMap.getPartyGamesMinecartRacing().getColorsData().entrySet()) {
            MinecartRacingLane minecartRacingLane = new MinecartRacingLane();
            minecartRacingLane.setColor(((MinecartRacingLane)entry.getValue()).getColor());
            minecartRacingLane.setSpawn(Locations.a(world, ((MinecartRacingLane)entry.getValue()).getSpawn()));
            minecartRacingLane.setMinecart(Locations.a(world, ((MinecartRacingLane)entry.getValue()).getMinecart()));
            minecartRacingMap.getColorsData().put((String)entry.getKey(), minecartRacingLane);
         }

         partyGamesMap2.setPartyGamesMinecartRacing(minecartRacingMap);
      }

      if (partyGamesMap.getPartyGamesJungleJump() != null) {
         JungleJumpMap jungleJumpMap = new JungleJumpMap();
         jungleJumpMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesJungleJump().getSpectator()));
         jungleJumpMap.setPlayZone(partyGamesMap.getPartyGamesJungleJump().getPlayZone().a(world));
         jungleJumpMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesJungleJump().getSpawn()));
         jungleJumpMap.setBarrierZone(partyGamesMap.getPartyGamesJungleJump().getBarrierZone().a(world));
         jungleJumpMap.setFinishZone(partyGamesMap.getPartyGamesJungleJump().getFinishZone().a(world));
         jungleJumpMap.setCheckpointZone(partyGamesMap.getPartyGamesJungleJump().getCheckpointZone().a(world));
         partyGamesMap2.setPartyGamesJungleJump(jungleJumpMap);
      }

      if (partyGamesMap.getPartyGamesTheFloorIsLava() != null) {
         TheFloorIsLavaMap theFloorIsLavaMap = new TheFloorIsLavaMap();
         theFloorIsLavaMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesTheFloorIsLava().getSpectator()));
         theFloorIsLavaMap.setPlayZone(partyGamesMap.getPartyGamesTheFloorIsLava().getPlayZone().a(world));
         theFloorIsLavaMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesTheFloorIsLava().getSpawn()));
         theFloorIsLavaMap.setBarrierZone(partyGamesMap.getPartyGamesTheFloorIsLava().getBarrierZone().a(world));
         theFloorIsLavaMap.setFinishZone(partyGamesMap.getPartyGamesTheFloorIsLava().getFinishZone().a(world));
         theFloorIsLavaMap.setCheckpointZone(partyGamesMap.getPartyGamesTheFloorIsLava().getCheckpointZone().a(world));
         partyGamesMap2.setPartyGamesTheFloorIsLava(theFloorIsLavaMap);
      }

      if (partyGamesMap.getPartyGamesPigFishing() != null) {
         PigFishingMap pigFishingMap = new PigFishingMap();
         pigFishingMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesPigFishing().getSpectator()));
         pigFishingMap.setPlayZone(partyGamesMap.getPartyGamesPigFishing().getPlayZone().a(world));
         pigFishingMap.setPigSpawn(Locations.a(world, partyGamesMap.getPartyGamesPigFishing().getPigSpawn()));

         for (Entry entry2 : partyGamesMap.getPartyGamesPigFishing().getColorsData().entrySet()) {
            PigFishingLane pigFishingLane = new PigFishingLane();
            pigFishingLane.setColor(((PigFishingLane)entry2.getValue()).getColor());
            pigFishingLane.setSpawn(Locations.a(world, ((PigFishingLane)entry2.getValue()).getSpawn()));
            pigFishingLane.setHoleZone(((PigFishingLane)entry2.getValue()).getHoleZone().a(world));
            pigFishingLane.setSafeZone(((PigFishingLane)entry2.getValue()).getSafeZone().a(world));
            pigFishingMap.getColorsData().put((String)entry2.getKey(), pigFishingLane);
         }

         partyGamesMap2.setPartyGamesPigFishing(pigFishingMap);
      }

      if (partyGamesMap.getPartyGamesPunchTheBats() != null) {
         PunchTheBatsMap punchTheBatsMap = new PunchTheBatsMap();
         punchTheBatsMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesPunchTheBats().getSpectator()));
         punchTheBatsMap.setPlayZone(partyGamesMap.getPartyGamesPunchTheBats().getPlayZone().a(world));
         punchTheBatsMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesPunchTheBats().getSpawn()));
         punchTheBatsMap.setBatZone(partyGamesMap.getPartyGamesPunchTheBats().getBatZone().a(world));
         partyGamesMap2.setPartyGamesPunchTheBats(punchTheBatsMap);
      }

      if (partyGamesMap.getPartyGamesTrampolino() != null) {
         TrampolinoMap trampolinoMap = new TrampolinoMap();
         trampolinoMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesTrampolino().getSpectator()));
         trampolinoMap.setPlayZone(partyGamesMap.getPartyGamesTrampolino().getPlayZone().a(world));
         trampolinoMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesTrampolino().getSpawn()));
         trampolinoMap.setFloorZone(partyGamesMap.getPartyGamesTrampolino().getFloorZone().a(world));
         partyGamesMap2.setPartyGamesTrampolino(trampolinoMap);
      }

      if (partyGamesMap.getPartyGamesVolcano() != null) {
         VolcanoMap volcanoMap = new VolcanoMap();
         volcanoMap.setSpectator(Locations.a(world, partyGamesMap.getPartyGamesVolcano().getSpectator()));
         volcanoMap.setPlayZone(partyGamesMap.getPartyGamesVolcano().getPlayZone().a(world));
         volcanoMap.setSpawn(Locations.a(world, partyGamesMap.getPartyGamesVolcano().getSpawn()));
         volcanoMap.setFloorZone(partyGamesMap.getPartyGamesVolcano().getFloorZone().a(world));
         partyGamesMap2.setPartyGamesVolcano(volcanoMap);
      }
   }
}
