package ro.fr33styler.arcade.game.partygames.round.hoehoehoe.round;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.map.HoeHoeHoeMap;
import ro.fr33styler.arcade.game.partygames.round.hoehoehoe.player.HoeHoeHoeGamer;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import org.bukkit.Material;

public class HoeHoeHoeRound extends PartyRound {
   private int remainingSeconds;

   public HoeHoeHoeRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getHoeHoeHoeName();
   }

   public HoeHoeHoeMap getRoundMap() {
      return this.game.getMap().getPartyGamesHoehoehoe();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new HoeHoeHoeGamer(this.game.getMessages(), null);
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getHoeHoeHoePlayTime();
      int index = 0;
      PartyGamesTeamColor[] partyGamesTeamColors = PartyGamesTeamColor.values();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
            partyGamesGamer.setGamer(this.createRoundGamer());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
            partyGamesGamer.setGamer(new HoeHoeHoeGamer(this.game.getMessages(), partyGamesTeamColors[index++]));
         }

         partyGamesGamer.sendMessages(this.game.getMessages().getHoeHoeHoeStart(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.getBossBar().setVisible(true);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            partyGamesGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(Material.DIAMOND_HOE).setDisplayName(this.game.getMessages().getHoeHoeHoeItem().render((HoeHoeHoeGamer)partyGamesGamer.getGamer())).build());
         }
      }
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.game.getBossBar().setVisible(false);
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

         for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
            if (!partyGamesGamer.isSpectator()) {
               partyGamesGamer.sendActionBar(this.game.getMessages().getHoeHoeHoeYourColor(), (HoeHoeHoeGamer)partyGamesGamer.getGamer());
            }
         }

         this.game.getBossBar().setTitle(this.game.getMessages().getHoeHoeHoeTimeLeft().render(this));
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
