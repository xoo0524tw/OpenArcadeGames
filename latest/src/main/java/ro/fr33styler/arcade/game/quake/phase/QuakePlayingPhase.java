package ro.fr33styler.arcade.game.quake.phase;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.quake.QuakeGame;
import ro.fr33styler.arcade.game.quake.player.QuakeGamer;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class QuakePlayingPhase implements Phase {
   private final QuakeGame a;

   public QuakePlayingPhase(QuakeGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.a(this.a.AAsBlockPartySettings().v());
      this.a.a((QuakeGamer[])this.a.getGamers().a(new QuakeGamer[this.a.getGamers().size()]));
      int var1 = 0;
      List var2 = this.a.getMap().e();
      Collections.shuffle(var2);

      for (QuakeGamer var4 : this.a.getGamers()) {
         var4.a((Location)var2.get(var1++ % var2.size()));
         this.a.p().a(var4.p());
         var4.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 2.0F);
         var4.toPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 1, false, false, false));
         Integer var5 = this.a.AAsBlockPartySettings().x() == 0 ? null : this.a.AAsBlockPartySettings().x();
         var4.toPlayer().getInventory().setItem(0, new ItemBuilder(this.a.AAsBlockPartySettings().w()).a(var5).a(this.a.e().af()).a(this.a.e().ag()).a());
         var4.toPlayer().getInventory().setItem(1, new ItemBuilder(Material.COMPASS).a(this.a.e().ai()).a());
      }
   }

   public void stop() {
      this.a.p().a();
      this.a.a((ro.fr33styler.arcade.game.quake.player.QuakeGamer[])null);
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
         if (this.a.v() > 0) {
            Arrays.sort(this.a.u(), Comparator.comparingInt(QuakeGamer::m).reversed());

            for (QuakeGamer var4 : this.a.getGamers()) {
               var4.r();
               var4.a(this.a.e().aw(), var4);
            }

            this.a.a(this.a.v() - 1);
         } else {
            this.a.w();
         }
      }

      for (QuakeGamer var6 : this.a.getGamers()) {
         if (var6.o() > 0) {
            var6.e(var6.o() - 1);
            if (var6.o() > 0) {
               var6.b(this.a.e().ah());
            } else {
               var6.sendActionBar("");
            }
         }

         if (var6.q() > 0) {
            var6.f(var6.q() - 1);
         }
      }
   }
}
