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
   private final BlockPartyGame game2;

   public BlockPartyEndingPhase(BlockPartyGame game22) {
      super(game22);
      this.game2 = game22;
   }

   @Override
   public void start() {
      super.start();
      this.game2.setPodiumNpcs(new Npc[Math.min(3, this.game2.getStandings().length)]);
      ServerPlatform serverPlatform = this.game2.getManager().getEngine().getPlatform();
      if (this.game2.getStandings().length > 0) {
         this.game2.getPodiumNpcs()[0] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopFirst(), this.game2.getStandings()[0].toPlayer());
      }

      if (this.game2.getStandings().length > 1) {
         this.game2.getPodiumNpcs()[1] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopSecond(), this.game2.getStandings()[1].toPlayer());
      }

      if (this.game2.getStandings().length > 2) {
         this.game2.getPodiumNpcs()[2] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopThird(), this.game2.getStandings()[2].toPlayer());
      }

      for (BlockPartyGamer blockPartyGamer : this.game2.getGamers()) {
         blockPartyGamer.a(this.game2.getMap().getTopLobby());

         for (Npc npc : this.game2.getPodiumNpcs()) {
            npc.setVisible(blockPartyGamer.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.game2.setPodiumNpcs((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.game2.setStandings((ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer[])null);
      this.b = 0;
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L && this.b++ == 3) {
         this.b();
      }

      super.onTick(longVal);
   }

   protected void b() {
      for (BlockPartyGamer blockPartyGamer : this.game2.getGamers()) {
         for (Npc npc : this.game2.getPodiumNpcs()) {
            npc.removeFromTabList(blockPartyGamer.toPlayer());
         }
      }
   }

   @Override
   protected void a() {
      for (Npc npc : this.game2.getPodiumNpcs()) {
         Fireworks.a(this.game2.getEngine().getPlatform(), npc.getLocation(), Color.YELLOW);
      }
   }
}
