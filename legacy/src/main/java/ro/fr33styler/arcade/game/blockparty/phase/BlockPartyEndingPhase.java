package ro.fr33styler.arcade.game.blockparty.phase;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import org.bukkit.Color;

public class BlockPartyEndingPhase extends EndingPhase {
   private int b;
   private final BlockPartyGame c;

   public BlockPartyEndingPhase(BlockPartyGame var1) {
      super(var1);
      this.c = var1;
   }

   @Override
   public void start() {
      super.start();
      this.c.a(new Npc[Math.min(3, this.c.E().length)]);
      ServerPlatform var1 = this.c.getManager().d().k();
      if (this.c.E().length > 0) {
         this.c.v()[0] = var1.a().a(this.c.getMap().l(), this.c.E()[0].toPlayer());
      }

      if (this.c.E().length > 1) {
         this.c.v()[1] = var1.a().a(this.c.getMap().m(), this.c.E()[1].toPlayer());
      }

      if (this.c.E().length > 2) {
         this.c.v()[2] = var1.a().a(this.c.getMap().n(), this.c.E()[2].toPlayer());
      }

      for (BlockPartyGamer var3 : this.c.getGamers()) {
         var3.a(this.c.getMap().k());

         for (Npc var7 : this.c.v()) {
            var7.a(var3.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.c.a((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.c.a((ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer[])null);
      this.b = 0;
   }

   @Override
   public void onTick(long var1) {
      if (var1 % 20L == 0L && this.b++ == 3) {
         this.b();
      }

      super.onTick(var1);
   }

   protected void b() {
      for (BlockPartyGamer var2 : this.c.getGamers()) {
         for (Npc var6 : this.c.v()) {
            var6.a(var2.toPlayer());
         }
      }
   }

   @Override
   protected void a() {
      for (Npc var4 : this.c.v()) {
         Fireworks.a(var4.b(), Color.YELLOW);
      }
   }
}
