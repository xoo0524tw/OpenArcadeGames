package ro.fr33styler.arcade.game.partygames.round.trampolino.round;

import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.trampolino.map.TrampolinoMap;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class TrampolinoRound extends PartyRound {
   private int remainingSeconds;
   private final Map<Block, Entity> map = new HashMap<>();

   public TrampolinoRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Map<Block, Entity> getMarkers() {
      return this.map;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getTrampolinoName();
   }

   public TrampolinoMap getRoundMap() {
      return this.game.getMap().getPartyGamesTrampolino();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PartyRoundGamer();
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getTrampolinoPlayTime();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getTrampolinoStart(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.spawnMarker("BOOSTER");

      for (int index = 0; index < 7; index++) {
         this.spawnMarker("§a+1");
      }

      for (int index2 = 0; index2 < 5; index2++) {
         this.spawnMarker("§a+3");
      }

      for (int index3 = 0; index3 < 4; index3++) {
         this.spawnMarker("§c+10");
      }

      this.game.getBossBar().setVisible(true);
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.map.values().forEach(marker -> VersionAdapters.get().removeTrampolinoMarker(marker));
      this.map.clear();
      this.game.getBossBar().setVisible(false);
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         this.sortStandings();
         VersionAdapters.get().tickTrampolinoMarkers(this.map.values());

         if (this.remainingSeconds <= 0) {
            this.finishRound();
            return;
         }

         this.remainingSeconds--;
         this.game.getBossBar().setTitle(this.game.getMessages().getBossBarTimeLeft().render(this));
      }

      super.onTick(longVal);
   }

   public void spawnMarker(String text) {
      ArcadeColor colorOrNull = null;
      Location location = this.getRoundMap().getSpawn();
      int index = Randoms.current().nextInt(-15, 15);
      int index2 = Randoms.current().nextInt(-15, 15);
      Location location2 = Locations.copy(location).add(index, 6.0, index2);
      if ("§a+1".equals(text)) {
         location2.add(0.0, -3.0, 0.0);
         colorOrNull = ArcadeColor.LIME;
      } else if ("§a+3".equals(text)) {
         colorOrNull = ArcadeColor.ORANGE;
      } else if ("§c+10".equals(text)) {
         location2.add(0.0, 9.0, 0.0);
         colorOrNull = ArcadeColor.RED;
      }

      Entity marker = VersionAdapters.get().spawnTrampolinoMarker(
         location2,
         colorOrNull,
         text,
         this.game.getEngine().getPlatform(),
         this.game.getManager().getFallingBlockFactory()
      );
      this.map.put(location2.getBlock().getRelative(BlockFace.UP), marker);
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("countdown")) {
         return this.game.isRoundEnding() ? String.valueOf(this.remainingSeconds) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
