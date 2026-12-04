package ro.fr33styler.arcade.game.splegg.phase;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.game.splegg.SpleggGame;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;

import java.util.Collections;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class SpleggPlayingPhase implements Phase {
   private final SpleggGame a;

   public SpleggPlayingPhase(SpleggGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.a(this.a.AAsBlockPartySettings().r());
      this.a.a((SpleggGamer[])this.a.getGamers().a(new SpleggGamer[this.a.getGamers().size()]));
      int var1 = 0;
      List var2 = this.a.getMap().e();
      Collections.shuffle(var2);

      for (SpleggGamer var4 : this.a.getGamers()) {
         var4.a((Location)var2.get(var1++ % var2.size()));
         var4.toPlayer().getInventory().setItem(0, new ItemBuilder(Material.IRON_SHOVEL).a(this.a.e().aj()).a());
      }
   }

   public void stop() {
      this.a.u().values().forEach(Entity::remove);
      this.a.u().clear();
      this.a.a((ro.fr33styler.arcade.game.splegg.player.SpleggGamer[])null);
      this.a.getMap().g().b(var1 -> var1.removePluginChunkTicket(this.a.getManager().d().getPlugin()));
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
            this.a.a(this.a.v() - 1);
            this.a.getGamers().a(this.a.e().at());
         } else {
            this.a.x();
         }
      }

      for (SpleggGamer var4 : this.a.getGamers()) {
         if (!var4.f() && var1 % this.a.AAsBlockPartySettings().q() == 0L && var4.q() > 0) {
            Player var5 = var4.toPlayer();
            Location var6 = var5.getEyeLocation();
            var4.a(Sound.ENTITY_GHAST_SHOOT, 0.4F, 2.0F);
            var4.e(var4.q() - 1);
            var4.d(var4.n() + 1);
            Vector var7 = var6.getDirection();
            var5.getWorld().spawn(var6.add(var7), Egg.class, var3 -> {
               var3.setShooter(var5);
               var3.setVelocity(var7.multiply(this.a.AAsBlockPartySettings().o()));
               this.a.u().put(var3.getUniqueId(), var3);
            });
         }
      }
   }
}
