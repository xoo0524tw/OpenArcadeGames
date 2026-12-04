package ro.fr33styler.arcade.game.partygames.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.statistics.PartyGamesStatistics;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeam;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamMember;
import ro.fr33styler.arcade.platform.api.npc.Npc;

import java.util.List;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PartyGamesGamer extends BaseGamer implements PartyGamesTeamMember {
   private int b;
   private PartyRoundGamer c;
   private final PartyGamesGame d;

   public PartyGamesGamer(PartyGamesGame var1, DefaultUser var2) {
      super(var2);
      this.d = var1;
   }

   public PartyGamesGame getGame() {
      return this.d;
   }

   public int m() {
      return this.b;
   }

   public void c(int var1) {
      this.b = var1;
   }

   public int n() {
      return this.c.a();
   }

   public PartyRoundGamer o() {
      return this.c;
   }

   public void a(PartyRoundGamer var1) {
      this.c = var1;
   }

   @Override
   public String getVariable(String var1) {
      if (this.c instanceof Context var2) {
         String var4 = var2.getVariable(var1);
         if (var4 != null) {
            return var4;
         }
      }

      if (var1.equals("stars")) {
         return String.valueOf(this.b);
      } else {
         return var1.equals("score") ? String.valueOf(this.o().a()) : super.getVariable(var1);
      }
   }

   @Override
   public Boolean getCondition(String var1) {
      if (!var1.equals("IN_TOP")) {
         return super.getCondition(var1);
      }

      List var2 = !this.d.o() && !this.d.q() ? this.d.E() : this.d.v().d();

      for (int var3 = 0; var3 < Math.min(var2.size(), 3); var3++) {
         if (var2.get(var3) == this) {
            return true;
         }
      }

      return false;
   }

   private void c(boolean var1) {
      PartyGamesStatistics var2 = this.d.getManager().getData(this.getUUID());
      this.b(var2.b());
      if (var1) {
         this.d.getManager().a(this.getUUID(), this);
      } else if (var2.a()) {
         this.d.getManager().BAsBombLobbersStorage().e().b(var2);
      }
   }

   @Override
   public void leave() {
      this.d.getGamers().b(this);
      this.d.E().remove(this);
      if (this.d.getPhase() == this.d.getPhaseLifecycle().getEnding()) {
         for (Npc var4 : this.d.t()) {
            var4.a(this.a);
            var4.a(this.a, false);
         }
      }

      if (this.d.getPhase() == this.d.getPhaseLifecycle().getPlaying()) {
         this.d.v().d().remove(this);
         if (!this.g()) {
            this.o().a(this);
            this.d.D().put(this.a.getUniqueId(), new PartyGamesTeam(this));
            this.d.getManager().getSessions().e().put(this.a.getUniqueId(), this.d.getMap().getId());
         }

         this.c(false);
         this.d.s().removePlayer(this.a);
      } else {
         this.c(true);
      }

      super.leave();
   }
}
