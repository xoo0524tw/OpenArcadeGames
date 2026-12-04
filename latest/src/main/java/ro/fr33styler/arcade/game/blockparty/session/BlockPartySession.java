package ro.fr33styler.arcade.game.blockparty.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;

import java.util.Collection;
import java.util.UUID;
import org.bukkit.ChatColor;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class BlockPartySession extends BaseSession {
   private final BlockPartyGame a;

   public BlockPartySession(BlockPartyGame var1) {
      super(var1);
      this.a = var1;
   }

   public BlockPartyGame a() {
      return this.a;
   }

   @Override
   public Result canPlay(UUID var1, Collection<UUID> var2) {
      return this.a.z().size() < 5
         ? new Result(false, ChatColor.RED + "You need at least 5 floors! You must add images of " + this.a.getMap().h().d() + "x" + this.a.getMap().h().f())
         : super.canPlay(var1, var2);
   }

   @Override
   public void addPlayer(User var1) {
      this.a(var1, var1x -> {
         BlockPartyGamer var2 = new BlockPartyGamer(this.a, var1x);
         this.a.getGamers().a(var2);
         var2.a(this.a.e().bk());
         var2.a(this.a.getMap().b());
         return var2;
      });
   }

   @Override
   public Result canSpectate(UUID var1) {
      return this.a.getPhase() != this.a.getPhaseLifecycle().getPlaying() ? new Result(false, this.a.e().J()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User var1) {
      if (var1.getGamer() instanceof BlockPartyGamer var2) {
         BlockPartyGame var4 = var2.getGame();
         if (var4.getPhase() != var4.getPhaseLifecycle().getEnding() || !var2.g()) {
            return new Result(false, var4.e().F());
         }
      }

      return this.canSpectate(var1.getUUID());
   }

   @Override
   public void addSpectator(User var1) {
      BlockPartyGamer var2 = this.a(var1, var1x -> {
         BlockPartyGamer var2x = new BlockPartyGamer(this.a, var1x);
         this.a.getGamers().a(var2x);
         var2x.a(this.a.getMap().f());
         var2x.b(true);
         var2x.h().e(true);
         this.a.i().a(var2x.p());
         this.a.p().addPlayer(var2x.toPlayer());
         return var2x;
      });
      if (var2 != null && this.a.B() != null && var2.o()) {
         this.a.B().a(var2.toPlayer());
      }
   }
}
