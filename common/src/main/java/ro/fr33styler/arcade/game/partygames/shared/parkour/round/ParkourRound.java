package ro.fr33styler.arcade.game.partygames.shared.parkour.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.player.ParkourGamer;

import java.util.List;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class ParkourRound extends PartyRound {
   private int remainingSeconds;

   public ParkourRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public abstract ParkourMap getRoundMap();

   public abstract List<Text> getStartMessages();

   public ParkourGamer createRoundGamer() {
      return new ParkourGamer();
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getParkourPlayTime();
      this.game.getBlockedActions().remove(GameAction.INTERACT);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         ParkourGamer parkourGamer = this.createRoundGamer();
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
            parkourGamer.setLocation(this.getRoundMap().getSpawn());
            partyGamesGamer.toPlayer().setWalkSpeed(0.4F);
         }

         partyGamesGamer.setGamer(parkourGamer);
         partyGamesGamer.sendMessages(this.getStartMessages(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.getBossBar().setVisible(true);
      this.getRoundMap().getBarrierZone().forEachBlock(block -> {
         this.game.getRollbackQueue().add(block.getState());
         block.setType(Material.AIR);
      });
      JavaPlugin javaPlugin = this.game.getManager().getEngine().getPlugin();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            PlayerVisibility.restoreVisibility(javaPlugin, partyGamesGamer.toPlayer(), this.game.getGamers(), this.game.getGamers());
         }
      }
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.game.getBossBar().setVisible(false);
      this.game.getBlockedActions().add(GameAction.INTERACT);
      JavaPlugin javaPlugin = this.game.getManager().getEngine().getPlugin();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            PlayerVisibility.syncVisibility(javaPlugin, partyGamesGamer.toPlayer(), this.game.getGamers(), this.game.getGamers());
         }
      }
   }

   @Override
   protected void sortStandings() {
      this.roundStandings.sort((partyGamesGamer, partyGamesGamer2) -> {
         if (partyGamesGamer2.getGamer() instanceof ParkourGamer var2) {
            if (partyGamesGamer.getGamer() instanceof ParkourGamer var5) {
               if (var5.isFinished() && var2.isFinished()) {
                  return Integer.compare(var5.getFinishRank(), var2.getFinishRank());
               } else if (!var5.isFinished() && !var2.isFinished()) {
                  return Integer.compare(var2.getScore(), var5.getScore());
               } else {
                  return var5.isFinished() ? -1 : 1;
               }
            } else {
               return -1;
            }
         } else {
            return 1;
         }
      });
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.remainingSeconds <= 0) {
            this.finishRound();
            return;
         }

         this.remainingSeconds--;
         this.sortStandings();
         this.game.getBossBar().setTitle(this.game.getMessages().getBossBarTimeLeft().render(this));
      }

      super.onTick(longVal);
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
