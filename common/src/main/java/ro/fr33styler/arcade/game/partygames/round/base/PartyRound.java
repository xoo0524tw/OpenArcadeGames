package ro.fr33styler.arcade.game.partygames.round.base;

import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public abstract class PartyRound implements Context {
   protected int a;
   protected List<PartyGamesGamer> list2;
   protected final PartyGamesGame game;

   protected PartyRound(PartyGamesGame game2) {
      this.game = game2;
   }

   public abstract String a();

   public abstract PartyRoundMap b();

   public abstract PartyRoundGamer c();

   public List<PartyGamesGamer> getList2() {
      return this.list2;
   }

   protected List<Text> e() {
      return this.game.getMessages().getPartyGameSidebar();
   }

   public void f() {
      this.list2 = new ArrayList<>(this.game.getStandings());
      this.b().getPlayZone().b(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
      this.game.getBossBar().setTitle(this.game.getMessages().getPartyGameBossBarStart().a(this.game));
      this.game.getBossBar().setVisible(true);
      this.game.getGamers().a(this.e());
   }

   public void g() {
      this.game.getBossBar().setVisible(false);
   }

   public void h() {
      this.j();
      if (!this.list2.isEmpty()) {
         PartyGamesGamer partyGamesGamer = this.list2.get(0);
         partyGamesGamer.c(partyGamesGamer.m() + 3);
      }

      if (this.list2.size() > 1) {
         PartyGamesGamer partyGamesGamer2 = this.list2.get(1);
         partyGamesGamer2.c(partyGamesGamer2.m() + 2);
      }

      if (this.list2.size() > 2) {
         PartyGamesGamer partyGamesGamer3 = this.list2.get(2);
         partyGamesGamer3.c(partyGamesGamer3.m() + 1);
      }

      for (PartyGamesGamer partyGamesGamer4 : this.game.getGamers()) {
         partyGamesGamer4.a(this.game.getMessages().getRoundTop());
      }

      this.game.getStandings().sort(Comparator.comparingInt(PartyGamesGamer::m).reversed());
      this.game.setRoundTicks(3);
      this.game.setRoundEnding(false);
      this.game.setRoundRunning(true);
      this.game.getGamers().a(this.game.getMessages().getSidebarPlaying());
   }

   public void i() {
      this.list2 = null;
      this.a = 0;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            if (partyGamesGamer.getSpectatorOptions().f()) {
               partyGamesGamer.a(false);
            }
         } else {
            Players.a(partyGamesGamer);
            partyGamesGamer.getGamer().a(partyGamesGamer);
         }
      }

      this.b().getPlayZone().b(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getManager().getEngine().getPlugin(), chunk));
   }

   protected void j() {
      this.list2.sort(Comparator.comparingInt(PartyGamesGamer::n).reversed());
   }

   public String getVariable(String text) {
      return switch (text) {
         case "left" -> String.valueOf(this.game.getGamers().a());
         case "elapsed" -> String.valueOf(this.a);
         case "first" -> !this.list2.isEmpty() ? this.list2.get(0).getName() : null;
         case "second" -> this.list2.size() > 1 ? this.list2.get(1).getName() : null;
         case "third" -> this.list2.size() > 2 ? this.list2.get(2).getName() : null;
         case "first_score" -> !this.list2.isEmpty() ? String.valueOf(this.list2.get(0).getGamer().a()) : null;
         case "second_score" -> this.list2.size() > 1 ? String.valueOf(this.list2.get(1).getGamer().a()) : null;
         case "third_score" -> this.list2.size() > 2 ? String.valueOf(this.list2.get(2).getGamer().a()) : null;
         default -> null;
      };
   }

   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> !this.list2.isEmpty();
         case "SECOND" -> this.list2.size() > 1;
         case "THIRD" -> this.list2.size() > 2;
         default -> null;
      };
   }

   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         this.a++;
         this.game.getGamers().a(this.e());
      }
   }
}
