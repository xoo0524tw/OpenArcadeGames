package ro.fr33styler.arcade.game.blockparty.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;

import org.bukkit.World;

public class BlockPartySessions extends BaseSessions<BlockPartyGame, BlockPartyMap> {
   private final BlockPartyManager manager;

   public BlockPartySessions(BlockPartyManager manager2) {
      super(manager2);
      this.manager = manager2;
   }

   public BlockPartyManager getManager() {
      return this.manager;
   }

   @Override
   public void load() {
      this.manager.getStorage().getStorage().loadAll(blockPartyMap -> this.registerGame(new BlockPartyGame(this.manager, blockPartyMap)));
      this.manager.getStorage().getTemplateStorage().loadAll(this::registerTemplate);
   }

   protected BlockPartyMap createMap(String text) {
      BlockPartyMap blockPartyMap = new BlockPartyMap();
      blockPartyMap.setId(text);
      return blockPartyMap;
   }

   protected BlockPartyGame createGame(BlockPartyMap blockPartyMap) {
      return new BlockPartyGame(this.manager, blockPartyMap);
   }

   public BlockPartySession createSession(BlockPartyGame blockPartyGame) {
      return blockPartyGame == null ? null : new BlockPartySession(blockPartyGame);
   }

   protected void copyMap(BlockPartyMap blockPartyMap, World world, BlockPartyMap blockPartyMap2) {
      super.copyMap(blockPartyMap, world, blockPartyMap2);
      blockPartyMap2.getSpawns().clear();
      blockPartyMap2.getSpawns().addAll(Locations.withWorld(world, blockPartyMap.getSpawns()));
      blockPartyMap2.setSpectator(Locations.withWorld(world, blockPartyMap.getSpectator()));
      blockPartyMap2.setPlayZone(blockPartyMap.getPlayZone().withWorld(world));
      blockPartyMap2.setFloorZone(blockPartyMap.getFloorZone().withWorld(world));
      blockPartyMap2.getFloors().clear();

      for (BlockPartyFloorPattern blockPartyFloorPattern : blockPartyMap.getFloors()) {
         blockPartyMap2.getFloors().add(blockPartyFloorPattern.copy());
      }

      blockPartyMap2.setEndFloor(blockPartyMap.getEndFloor().copy());
      blockPartyMap2.setTopLobby(Locations.withWorld(world, blockPartyMap.getTopLobby()));
      blockPartyMap2.setTopFirst(Locations.withWorld(world, blockPartyMap.getTopFirst()));
      blockPartyMap2.setTopSecond(Locations.withWorld(world, blockPartyMap.getTopSecond()));
      blockPartyMap2.setTopThird(Locations.withWorld(world, blockPartyMap.getTopThird()));
   }
}
