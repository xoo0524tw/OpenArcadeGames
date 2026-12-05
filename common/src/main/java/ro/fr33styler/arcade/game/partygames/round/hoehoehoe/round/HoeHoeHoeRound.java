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
   private int d;

   public HoeHoeHoeRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String a() {
      return this.game.getMessages().getHoeHoeHoeName();
   }

   public HoeHoeHoeMap b() {
      return this.game.getMap().getPartyGamesHoehoehoe();
   }

   @Override
   public PartyRoundGamer c() {
      return new HoeHoeHoeGamer(this.game.getMessages(), null);
   }

   @Override
   public void f() {
      this.d = this.game.getSettings().getHoeHoeHoePlayTime();
      int index = 0;
      PartyGamesTeamColor[] partyGamesTeamColors = PartyGamesTeamColor.values();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
            partyGamesGamer.setGamer(this.c());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
            partyGamesGamer.setGamer(new HoeHoeHoeGamer(this.game.getMessages(), partyGamesTeamColors[index++]));
         }

         partyGamesGamer.sendMessages(this.game.getMessages().getHoeHoeHoeStart(), this.game);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.getBossBar().setVisible(true);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            partyGamesGamer.toPlayer().getInventory().setItem(0, new ItemBuilder(Material.DIAMOND_HOE).setDisplayName(this.game.getMessages().getHoeHoeHoeItem().a((HoeHoeHoeGamer)partyGamesGamer.getGamer())).build());
         }
      }
   }

   @Override
   public void h() {
      super.h();
      this.game.getBossBar().setVisible(false);
   }

   @Override
   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.j();

         for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
            if (!partyGamesGamer.f()) {
               partyGamesGamer.sendActionBar(this.game.getMessages().getHoeHoeHoeYourColor(), (HoeHoeHoeGamer)partyGamesGamer.getGamer());
            }
         }

         this.game.getBossBar().setTitle(this.game.getMessages().getHoeHoeHoeTimeLeft().a(this));
      }

      super.a(longVal);
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("countdown")) {
         return this.game.isRoundEnding() ? String.valueOf(this.d) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
