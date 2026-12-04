package ro.fr33styler.arcade.game.bomblobbers.phase;

import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.party.Party;

public class BombLobbersPlayingPhase implements Phase {
   private final BombLobbersGame a;

   public BombLobbersPlayingPhase(BombLobbersGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.a(this.a.AAsBlockPartySettings().u());
      this.a.a((BombLobbersGamer[])this.a.getGamers().a(new BombLobbersGamer[this.a.getGamers().size()]));
      this.a.getMap().f().b(var1 -> var1.addPluginChunkTicket(this.a.j().getPlugin()));
      this.a();
      this.a.p().h();
      this.a.q().h();
   }

   private void a() {
      List var1 = this.a.getGamers().d();
      int var2 = var1.size() / 2;
      int var3 = var1.size() % 2;
      BombLobbersTeam[] var4 = new BombLobbersTeam[]{this.a.p(), this.a.q()};
      Randoms.b(var4);
      this.a(var4, var1, var2, var3);
      Collections.shuffle(var1);

      for (BombLobbersTeam var8 : var4) {
         int var9 = var8.a() < var3 ? var2 + 1 : var2;

         while (!var1.isEmpty() && var8.g().size() < var9) {
            var8.g().add((BombLobbersGamer)var1.remove(var1.size() - 1));
         }
      }
   }

   private void a(BombLobbersTeam[] var1, List<BombLobbersGamer> var2, int var3, int var4) {
      HashMap<java.util.UUID, List<BombLobbersGamer>> var5 = new HashMap<>();

      for (BombLobbersGamer var7 : var2) {
         Party var8 = var7.d();
         if (var8 != null && var8.size() > 1 && var2.size() > var8.size()) {
            var5.computeIfAbsent(var8.getLeader(), var0 -> new ArrayList<>()).add(var7);
         }
      }

      for (List var14 : var5.values()) {
         for (BombLobbersTeam var11 : var1) {
            int var12 = var11.a() < var4 ? var3 + 1 : var3;
            if (var12 - var11.g().size() >= var14.size()) {
               var11.g().addAll(var14);
               var2.removeAll(var14);
               Randoms.b(var1);
               break;
            }
         }
      }
   }

   public void stop() {
      this.a.p().i();
      this.a.q().i();
      this.a.r().values().forEach(Entity::remove);
      this.a.r().clear();
      this.a.a((ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer[])null);
      this.a.getMap().f().b(var1 -> var1.removePluginChunkTicket(this.a.j().getPlugin()));
      this.a.a(this.a.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.a.getManager().F().g();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.a.w() <= 0) {
            this.a.a((ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam)null);
            return;
         }

         this.a.getGamers().a(this.a.e().at());
         this.a.a(this.a.w() - 1);
      }

      for (BombLobbersGamer var4 : this.a.getGamers()) {
         var4.q();
      }
   }
}
