package ro.fr33styler.arcade.game.partygames.phase;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import org.bukkit.Location;

public class PartyGamesEndingPhase extends EndingPhase {
   private int tabRemovalTicks;
   private Location location;
   private final PartyGamesGame partyGamesGame;

   public PartyGamesEndingPhase(PartyGamesGame game22) {
      super(game22);
      this.partyGamesGame = game22;
   }

   @Override
   public void start() {
      super.start();
      this.partyGamesGame.setPodiumNpcs(new Npc[Math.min(3, this.partyGamesGame.getStandings().size())]);
      ServerPlatform serverPlatform = this.partyGamesGame.getManager().getEngine().getPlatform();
      if (!this.partyGamesGame.getStandings().isEmpty()) {
         this.partyGamesGame.getPodiumNpcs()[0] = serverPlatform.getNpcFactory().createPlayerNpc(this.partyGamesGame.getMap().getTopFirst(), ((PartyGamesGamer)this.partyGamesGame.getStandings().get(0)).toPlayer());
         this.location = Locations.copy(this.partyGamesGame.getMap().getTopFirst()).add(0.0, 1.75, 0.0);
      }

      if (this.partyGamesGame.getStandings().size() > 1) {
         this.partyGamesGame.getPodiumNpcs()[1] = serverPlatform.getNpcFactory().createPlayerNpc(this.partyGamesGame.getMap().getTopSecond(), ((PartyGamesGamer)this.partyGamesGame.getStandings().get(1)).toPlayer());
      }

      if (this.partyGamesGame.getStandings().size() > 2) {
         this.partyGamesGame.getPodiumNpcs()[2] = serverPlatform.getNpcFactory().createPlayerNpc(this.partyGamesGame.getMap().getTopThird(), ((PartyGamesGamer)this.partyGamesGame.getStandings().get(2)).toPlayer());
      }

      for (PartyGamesGamer partyGamesGamer : this.partyGamesGame.getGamers()) {
         partyGamesGamer.teleport(this.partyGamesGame.getMap().getTopLobby());

         for (Npc npc : this.partyGamesGame.getPodiumNpcs()) {
            npc.setVisible(partyGamesGamer.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.partyGamesGame.setPodiumNpcs((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.partyGamesGame.getStandings().clear();
      this.tabRemovalTicks = 0;
      this.location = null;
   }

   @Override
   protected void spawnFireworks() {
   }

   protected void removePodiumFromTabList() {
      for (PartyGamesGamer partyGamesGamer : this.partyGamesGame.getGamers()) {
         for (Npc npc : this.partyGamesGame.getPodiumNpcs()) {
            npc.removeFromTabList(partyGamesGamer.toPlayer());
         }
      }
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         this.partyGamesGame.celebrateAt(this.location);
         if (this.tabRemovalTicks++ == 3) {
            this.removePodiumFromTabList();
         }
      }

      super.onTick(longVal);
   }
}
