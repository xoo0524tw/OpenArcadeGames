package ro.fr33styler.arcade.game.partygames.phase;

import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;

import java.util.Collections;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class PartyGamesPlayingPhase implements Phase {
   private final PartyGamesGame a;

   public PartyGamesPlayingPhase(PartyGamesGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.E().addAll(this.a.getGamers().c());
      this.a.b(0);
      Collections.shuffle(this.a.x());
      this.a.a((PartyRound)this.a.x().get(0));

      for (PartyGamesGamer var2 : this.a.getGamers()) {
         this.a.s().addPlayer(var2.toPlayer());
      }

      this.a.a(5);
      this.a.b(true);
      this.a.v().f();
   }

   public void stop() {
      this.a.F();
      this.a.a((ro.fr33styler.arcade.game.partygames.round.base.PartyRound)null);
      this.a.s().removeAll();
      this.a.D().forEach((var1, var2) -> {
         this.a.getManager().getSessions().e().remove(var1);
         this.a.getManager().a(var1, var2);
      });
      this.a.D().clear();
      this.a.a(this.a.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.a.getManager().F().g();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "countdown" -> String.valueOf(this.a.u());
         case "current" -> String.valueOf(this.a.w() + 1);
         case "games" -> String.valueOf(Math.min(this.a.x().size(), this.a.AAsBlockPartySettings().y()));
         case "first" -> !this.a.E().isEmpty() ? ((PartyGamesGamer)this.a.E().get(0)).p() : null;
         case "second" -> this.a.E().size() > 1 ? ((PartyGamesGamer)this.a.E().get(1)).p() : null;
         case "third" -> this.a.E().size() > 2 ? ((PartyGamesGamer)this.a.E().get(2)).p() : null;
         case "first_stars" -> !this.a.E().isEmpty() ? String.valueOf(((PartyGamesGamer)this.a.E().get(0)).m()) : null;
         case "second_stars" -> this.a.E().size() > 1 ? String.valueOf(((PartyGamesGamer)this.a.E().get(1)).m()) : null;
         case "third_stars" -> this.a.E().size() > 2 ? String.valueOf(((PartyGamesGamer)this.a.E().get(2)).m()) : null;
         default -> null;
      };
   }

   public Boolean getCondition(String var1) {
      return switch (var1) {
         case "FIRST" -> !this.a.E().isEmpty();
         case "SECOND" -> this.a.E().size() > 1;
         case "THIRD" -> this.a.E().size() > 2;
         default -> null;
      };
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.a.o()) {
            if (this.a.u() > 0) {
               this.a.a(this.a.u() - 1);
               this.a.s().setTitle(this.a.e().aL().a(this.a));
            } else {
               this.a.b(false);
               this.a.d(true);
               this.a.v().g();
            }
         } else if (this.a.p()) {
            if (this.a.u() > 0) {
               this.a.a(this.a.u() - 1);
               if (!this.a.v().d().isEmpty()) {
                  this.a.a(((PartyGamesGamer)this.a.v().d().get(0)).toPlayer().getEyeLocation());
               }
            } else {
               this.a.c(false);
               this.a.v().i();
            }
         } else if (!this.a.q()) {
            int var3 = this.a.w() + 1;
            if (var3 < Math.min(this.a.x().size(), this.a.AAsBlockPartySettings().y())) {
               this.a.b(var3);
               this.a.a((PartyRound)this.a.x().get(var3));
               this.a.a(5);
               this.a.b(true);
               this.a.v().f();
            } else {
               this.a.G();
            }
         }
      }

      if (this.a.q()) {
         this.a.v().a(var1);
      }
   }
}
