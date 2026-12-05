package ro.fr33styler.arcade.game.partygames.phase;

import ro.fr33styler.arcade.engine.game.phase.EndingPhase;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.platform.api.ServerPlatform;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import org.bukkit.Location;

public class PartyGamesEndingPhase extends EndingPhase {
   private int b;
   private Location location;
   private final PartyGamesGame game2;

   public PartyGamesEndingPhase(PartyGamesGame game22) {
      super(game22);
      this.game2 = game22;
   }

   @Override
   public void start() {
      super.start();
      this.game2.setPodiumNpcs(new Npc[Math.min(3, this.game2.getStandings().size())]);
      ServerPlatform serverPlatform = this.game2.getManager().getEngine().getPlatform();
      if (!this.game2.getStandings().isEmpty()) {
         this.game2.getPodiumNpcs()[0] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopFirst(), ((PartyGamesGamer)this.game2.getStandings().get(0)).toPlayer());
         this.location = Locations.a(this.game2.getMap().getTopFirst()).add(0.0, 1.75, 0.0);
      }

      if (this.game2.getStandings().size() > 1) {
         this.game2.getPodiumNpcs()[1] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopSecond(), ((PartyGamesGamer)this.game2.getStandings().get(1)).toPlayer());
      }

      if (this.game2.getStandings().size() > 2) {
         this.game2.getPodiumNpcs()[2] = serverPlatform.getNpcFactory().createPlayerNpc(this.game2.getMap().getTopThird(), ((PartyGamesGamer)this.game2.getStandings().get(2)).toPlayer());
      }

      for (PartyGamesGamer partyGamesGamer : this.game2.getGamers()) {
         partyGamesGamer.a(this.game2.getMap().getTopLobby());

         for (Npc npc : this.game2.getPodiumNpcs()) {
            npc.setVisible(partyGamesGamer.toPlayer(), true);
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.game2.setPodiumNpcs((ro.fr33styler.arcade.platform.api.npc.Npc[])null);
      this.game2.getStandings().clear();
      this.b = 0;
      this.location = null;
   }

   @Override
   protected void a() {
   }

   protected void b() {
      for (PartyGamesGamer partyGamesGamer : this.game2.getGamers()) {
         for (Npc npc : this.game2.getPodiumNpcs()) {
            npc.removeFromTabList(partyGamesGamer.toPlayer());
         }
      }
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         this.game2.celebrateAt(this.location);
         if (this.b++ == 3) {
            this.b();
         }
      }

      super.onTick(longVal);
   }
}
