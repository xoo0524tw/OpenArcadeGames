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
   public void a() {
      this.manager.getStorage().getStorage().a(blockPartyMap -> this.registerGame(new BlockPartyGame(this.manager, blockPartyMap)));
      this.manager.getStorage().getStorage5().a(this::b);
   }

   protected BlockPartyMap h(String text) {
      BlockPartyMap blockPartyMap = new BlockPartyMap();
      blockPartyMap.setId(text);
      return blockPartyMap;
   }

   protected BlockPartyGame a(BlockPartyMap blockPartyMap) {
      return new BlockPartyGame(this.manager, blockPartyMap);
   }

   public BlockPartySession createSession(BlockPartyGame blockPartyGame) {
      return blockPartyGame == null ? null : new BlockPartySession(blockPartyGame);
   }

   protected void a(BlockPartyMap blockPartyMap, World world, BlockPartyMap blockPartyMap2) {
      super.a(blockPartyMap, world, blockPartyMap2);
      blockPartyMap2.getSpawns().clear();
      blockPartyMap2.getSpawns().addAll(Locations.a(world, blockPartyMap.getSpawns()));
      blockPartyMap2.setSpectator(Locations.a(world, blockPartyMap.getSpectator()));
      blockPartyMap2.setPlayZone(blockPartyMap.getPlayZone().a(world));
      blockPartyMap2.setFloorZone(blockPartyMap.getFloorZone().a(world));
      blockPartyMap2.getFloors().clear();

      for (BlockPartyFloorPattern blockPartyFloorPattern : blockPartyMap.getFloors()) {
         blockPartyMap2.getFloors().add(blockPartyFloorPattern.e());
      }

      blockPartyMap2.setEndFloor(blockPartyMap.getEndFloor().e());
      blockPartyMap2.setTopLobby(Locations.a(world, blockPartyMap.getTopLobby()));
      blockPartyMap2.setTopFirst(Locations.a(world, blockPartyMap.getTopFirst()));
      blockPartyMap2.setTopSecond(Locations.a(world, blockPartyMap.getTopSecond()));
      blockPartyMap2.setTopThird(Locations.a(world, blockPartyMap.getTopThird()));
   }
}
