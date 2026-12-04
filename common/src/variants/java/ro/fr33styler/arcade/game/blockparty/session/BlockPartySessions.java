package ro.fr33styler.arcade.game.blockparty.session;

import ro.fr33styler.arcade.engine.session.BaseSessions;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.map.BlockPartyMap;

import org.bukkit.World;

public class BlockPartySessions extends BaseSessions<BlockPartyGame, BlockPartyMap> {
   private final BlockPartyManager a;

   public BlockPartySessions(BlockPartyManager var1) {
      super(var1);
      this.a = var1;
   }

   public BlockPartyManager b() {
      return this.a;
   }

   @Override
   public void a() {
      this.a.BAsBombLobbersStorage().a().a(var1 -> this.aAsVoid(new BlockPartyGame(this.a, var1)));
      this.a.BAsBombLobbersStorage().f().a(this::b);
   }

   protected BlockPartyMap h(String var1) {
      BlockPartyMap var2 = new BlockPartyMap();
      var2.a(var1);
      return var2;
   }

   protected BlockPartyGame a(BlockPartyMap var1) {
      return new BlockPartyGame(this.a, var1);
   }

   public BlockPartySession aAsSession(BlockPartyGame var1) {
      return var1 == null ? null : new BlockPartySession(var1);
   }

   protected void a(BlockPartyMap var1, World var2, BlockPartyMap var3) {
      super.a(var1, var2, var3);
      var3.e().clear();
      var3.e().addAll(Locations.a(var2, var1.e()));
      var3.b(Locations.a(var2, var1.f()));
      var3.b(var1.g().a(var2));
      var3.c(var1.h().a(var2));
      var3.i().clear();

      for (BlockPartyFloorPattern var5 : var1.i()) {
         var3.i().add(var5.e());
      }

      var3.a(var1.j().e());
      var3.c(Locations.a(var2, var1.k()));
      var3.d(Locations.a(var2, var1.l()));
      var3.e(Locations.a(var2, var1.m()));
      var3.f(Locations.a(var2, var1.n()));
   }
}
