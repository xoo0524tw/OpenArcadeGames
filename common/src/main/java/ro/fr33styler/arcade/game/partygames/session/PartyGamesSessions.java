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
   private final PartyGamesManager manager;

   public PartyGamesSessions(PartyGamesManager partyGamesManager) {
      super(partyGamesManager);
      this.manager = partyGamesManager;
   }

   public PartyGamesManager getManager() {
      return this.manager;
   }

   protected PartyGamesMap createMap(String text) {
      PartyGamesMap partyGamesMap = new PartyGamesMap();
      partyGamesMap.setId(text);
      return partyGamesMap;
   }

   protected PartyGamesGame createGame(PartyGamesMap partyGamesMap) {
      return new PartyGamesGame(this.manager, partyGamesMap);
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(partyGamesMap -> {
         PartyGamesGame partyGamesGame = new PartyGamesGame(this.manager, partyGamesMap);

         for (PartyRoundType partyRoundType : PartyRoundType.values()) {
            if (partyRoundType.getRoundMap(partyGamesMap) != null) {
               partyGamesGame.getRoundQueue().add(partyRoundType.createRound(partyGamesGame));
            }
         }

         this.registerGame(partyGamesGame);
      });
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   public PartyGamesSession createSession(PartyGamesGame partyGamesGame) {
      return partyGamesGame == null ? null : new PartyGamesSession(partyGamesGame);
   }

   protected void copyMap(PartyGamesMap partyGamesMap, World world, PartyGamesMap partyGamesMap2) {
      super.copyMap(partyGamesMap, world, partyGamesMap2);
      partyGamesMap2.setTopLobby(Locations.withWorld(world, partyGamesMap.getTopLobby()));
      partyGamesMap2.setTopFirst(Locations.withWorld(world, partyGamesMap.getTopFirst()));
      partyGamesMap2.setTopSecond(Locations.withWorld(world, partyGamesMap.getTopSecond()));
      partyGamesMap2.setTopThird(Locations.withWorld(world, partyGamesMap.getTopThird()));
      if (partyGamesMap.getPartyGamesAnimalSlaughter() != null) {
         AnimalSlaughterMap animalSlaughterMap = new AnimalSlaughterMap();
         animalSlaughterMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesAnimalSlaughter().getSpectator()));
         animalSlaughterMap.setPlayZone(partyGamesMap.getPartyGamesAnimalSlaughter().getPlayZone().withWorld(world));
         animalSlaughterMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesAnimalSlaughter().getSpawn()));
         partyGamesMap2.setPartyGamesAnimalSlaughter(animalSlaughterMap);
      }

      if (partyGamesMap.getPartyGamesAvalanche() != null) {
         AvalancheMap avalancheMap = new AvalancheMap();
         avalancheMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesAvalanche().getSpectator()));
         avalancheMap.setPlayZone(partyGamesMap.getPartyGamesAvalanche().getPlayZone().withWorld(world));
         avalancheMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesAvalanche().getSpawn()));
         avalancheMap.setFloorZone(partyGamesMap.getPartyGamesAvalanche().getFloorZone().withWorld(world));
         partyGamesMap2.setPartyGamesAvalanche(avalancheMap);
      }

      if (partyGamesMap.getPartyGamesFrozenFloor() != null) {
         FrozenFloorMap frozenFloorMap = new FrozenFloorMap();
         frozenFloorMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesFrozenFloor().getSpectator()));
         frozenFloorMap.setPlayZone(partyGamesMap.getPartyGamesFrozenFloor().getPlayZone().withWorld(world));
         frozenFloorMap.getSpawns().addAll(Locations.withWorld(world, partyGamesMap.getPartyGamesFrozenFloor().getSpawns()));
         frozenFloorMap.setFloorZone(partyGamesMap.getPartyGamesFrozenFloor().getFloorZone().withWorld(world));
         partyGamesMap2.setPartyGamesFrozenFloor(frozenFloorMap);
      }

      if (partyGamesMap.getPartyGamesHoehoehoe() != null) {
         HoeHoeHoeMap hoeHoeHoeMap = new HoeHoeHoeMap();
         hoeHoeHoeMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesHoehoehoe().getSpectator()));
         hoeHoeHoeMap.setPlayZone(partyGamesMap.getPartyGamesHoehoehoe().getPlayZone().withWorld(world));
         hoeHoeHoeMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesHoehoehoe().getSpawn()));
         hoeHoeHoeMap.setFloorZone(partyGamesMap.getPartyGamesHoehoehoe().getFloorZone().withWorld(world));
         partyGamesMap2.setPartyGamesHoehoehoe(hoeHoeHoeMap);
      }

      if (partyGamesMap.getPartyGamesMinecartRacing() != null) {
         MinecartRacingMap minecartRacingMap = new MinecartRacingMap();
         minecartRacingMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesMinecartRacing().getSpectator()));
         minecartRacingMap.setPlayZone(partyGamesMap.getPartyGamesMinecartRacing().getPlayZone().withWorld(world));
         minecartRacingMap.setBreakZone(partyGamesMap.getPartyGamesMinecartRacing().getBreakZone().withWorld(world));
         minecartRacingMap.setFinishZone(partyGamesMap.getPartyGamesMinecartRacing().getFinishZone().withWorld(world));

         for (Entry entry : partyGamesMap.getPartyGamesMinecartRacing().getColorsData().entrySet()) {
            MinecartRacingLane minecartRacingLane = new MinecartRacingLane();
            minecartRacingLane.setColor(((MinecartRacingLane)entry.getValue()).getColor());
            minecartRacingLane.setSpawn(Locations.withWorld(world, ((MinecartRacingLane)entry.getValue()).getSpawn()));
            minecartRacingLane.setMinecart(Locations.withWorld(world, ((MinecartRacingLane)entry.getValue()).getMinecart()));
            minecartRacingMap.getColorsData().put((String)entry.getKey(), minecartRacingLane);
         }

         partyGamesMap2.setPartyGamesMinecartRacing(minecartRacingMap);
      }

      if (partyGamesMap.getPartyGamesJungleJump() != null) {
         JungleJumpMap jungleJumpMap = new JungleJumpMap();
         jungleJumpMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesJungleJump().getSpectator()));
         jungleJumpMap.setPlayZone(partyGamesMap.getPartyGamesJungleJump().getPlayZone().withWorld(world));
         jungleJumpMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesJungleJump().getSpawn()));
         jungleJumpMap.setBarrierZone(partyGamesMap.getPartyGamesJungleJump().getBarrierZone().withWorld(world));
         jungleJumpMap.setFinishZone(partyGamesMap.getPartyGamesJungleJump().getFinishZone().withWorld(world));
         jungleJumpMap.setCheckpointZone(partyGamesMap.getPartyGamesJungleJump().getCheckpointZone().withWorld(world));
         partyGamesMap2.setPartyGamesJungleJump(jungleJumpMap);
      }

      if (partyGamesMap.getPartyGamesTheFloorIsLava() != null) {
         TheFloorIsLavaMap theFloorIsLavaMap = new TheFloorIsLavaMap();
         theFloorIsLavaMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesTheFloorIsLava().getSpectator()));
         theFloorIsLavaMap.setPlayZone(partyGamesMap.getPartyGamesTheFloorIsLava().getPlayZone().withWorld(world));
         theFloorIsLavaMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesTheFloorIsLava().getSpawn()));
         theFloorIsLavaMap.setBarrierZone(partyGamesMap.getPartyGamesTheFloorIsLava().getBarrierZone().withWorld(world));
         theFloorIsLavaMap.setFinishZone(partyGamesMap.getPartyGamesTheFloorIsLava().getFinishZone().withWorld(world));
         theFloorIsLavaMap.setCheckpointZone(partyGamesMap.getPartyGamesTheFloorIsLava().getCheckpointZone().withWorld(world));
         partyGamesMap2.setPartyGamesTheFloorIsLava(theFloorIsLavaMap);
      }

      if (partyGamesMap.getPartyGamesPigFishing() != null) {
         PigFishingMap pigFishingMap = new PigFishingMap();
         pigFishingMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesPigFishing().getSpectator()));
         pigFishingMap.setPlayZone(partyGamesMap.getPartyGamesPigFishing().getPlayZone().withWorld(world));
         pigFishingMap.setPigSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesPigFishing().getPigSpawn()));

         for (Entry entry2 : partyGamesMap.getPartyGamesPigFishing().getColorsData().entrySet()) {
            PigFishingLane pigFishingLane = new PigFishingLane();
            pigFishingLane.setColor(((PigFishingLane)entry2.getValue()).getColor());
            pigFishingLane.setSpawn(Locations.withWorld(world, ((PigFishingLane)entry2.getValue()).getSpawn()));
            pigFishingLane.setHoleZone(((PigFishingLane)entry2.getValue()).getHoleZone().withWorld(world));
            pigFishingLane.setSafeZone(((PigFishingLane)entry2.getValue()).getSafeZone().withWorld(world));
            pigFishingMap.getColorsData().put((String)entry2.getKey(), pigFishingLane);
         }

         partyGamesMap2.setPartyGamesPigFishing(pigFishingMap);
      }

      if (partyGamesMap.getPartyGamesPunchTheBats() != null) {
         PunchTheBatsMap punchTheBatsMap = new PunchTheBatsMap();
         punchTheBatsMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesPunchTheBats().getSpectator()));
         punchTheBatsMap.setPlayZone(partyGamesMap.getPartyGamesPunchTheBats().getPlayZone().withWorld(world));
         punchTheBatsMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesPunchTheBats().getSpawn()));
         punchTheBatsMap.setBatZone(partyGamesMap.getPartyGamesPunchTheBats().getBatZone().withWorld(world));
         partyGamesMap2.setPartyGamesPunchTheBats(punchTheBatsMap);
      }

      if (partyGamesMap.getPartyGamesTrampolino() != null) {
         TrampolinoMap trampolinoMap = new TrampolinoMap();
         trampolinoMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesTrampolino().getSpectator()));
         trampolinoMap.setPlayZone(partyGamesMap.getPartyGamesTrampolino().getPlayZone().withWorld(world));
         trampolinoMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesTrampolino().getSpawn()));
         trampolinoMap.setFloorZone(partyGamesMap.getPartyGamesTrampolino().getFloorZone().withWorld(world));
         partyGamesMap2.setPartyGamesTrampolino(trampolinoMap);
      }

      if (partyGamesMap.getPartyGamesVolcano() != null) {
         VolcanoMap volcanoMap = new VolcanoMap();
         volcanoMap.setSpectator(Locations.withWorld(world, partyGamesMap.getPartyGamesVolcano().getSpectator()));
         volcanoMap.setPlayZone(partyGamesMap.getPartyGamesVolcano().getPlayZone().withWorld(world));
         volcanoMap.setSpawn(Locations.withWorld(world, partyGamesMap.getPartyGamesVolcano().getSpawn()));
         volcanoMap.setFloorZone(partyGamesMap.getPartyGamesVolcano().getFloorZone().withWorld(world));
         partyGamesMap2.setPartyGamesVolcano(volcanoMap);
      }
   }
}
