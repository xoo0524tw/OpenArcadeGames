package ro.fr33styler.arcade.game.blockparty.phase;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import org.bukkit.Color;

public class BlockPartyEndingPhase extends EndingPhase {
   private int tabRemovalTicks;
   private final BlockPartyGame blockPartyGame;

   public BlockPartyEndingPhase(BlockPartyGame game22) {
      super(game22);
      this.blockPartyGame = game22;
   }

   @Override
   public void start() {
      super.start();
      this.blockPartyGame.setPodiumNpcs(new Npc[Math.min(3, this.blockPartyGame.getStandings().length)]);
      ServerPlatform serverPlatform = this.blockPartyGame.getManager().getEngine().getPlatform();
      if (this.blockPartyGame.getStandings().length > 0) {
         this.blockPartyGame.getPodiumNpcs()[0] = serverPlatform.getNpcFactory().createPlayerNpc(this.blockPartyGame.getMap().getTopFirst(), this.blockPartyGame.getStandings()[0].toPlayer());
      }

      if (this.blockPartyGame.getStandings().length > 1) {
         this.blockPartyGame.getPodiumNpcs()[1] = serverPlatform.getNpcFactory().createPlayerNpc(this.blockPartyGame.getMap().getTopSecond(), this.blockPartyGame.getStandings()[1].toPlayer());
      }

      if (this.blockPartyGame.getStandings().length > 2) {
         this.blockPartyGame.getPodiumNpcs()[2] = serverPlatform.getNpcFactory().createPlayerNpc(this.blockPartyGame.getMap().getTopThird(), this.blockPartyGame.getStandings()[2].toPlayer());
      }

      for (BlockPartyGamer blockPartyGamer : this.blockPartyGame.getGamers()) {
         blockPartyGamer.teleport(this.blockPartyGame.getMap().getTopLobby());

         for (Npc npc : this.blockPartyGame.getPodiumNpcs()) {
            npc.setVisible(blockPartyGamer.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.blockPartyGame.setPodiumNpcs((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.blockPartyGame.setStandings((ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer[])null);
      this.tabRemovalTicks = 0;
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L && this.tabRemovalTicks++ == 3) {
         this.removePodiumFromTabList();
      }

      super.onTick(longVal);
   }

   protected void removePodiumFromTabList() {
      for (BlockPartyGamer blockPartyGamer : this.blockPartyGame.getGamers()) {
         for (Npc npc : this.blockPartyGame.getPodiumNpcs()) {
            npc.removeFromTabList(blockPartyGamer.toPlayer());
         }
      }
   }

   @Override
   protected void spawnFireworks() {
      for (Npc npc : this.blockPartyGame.getPodiumNpcs()) {
         Fireworks.detonateColored(this.blockPartyGame.getEngine().getPlatform(), npc.getLocation(), Color.YELLOW);
      }
   }
}
