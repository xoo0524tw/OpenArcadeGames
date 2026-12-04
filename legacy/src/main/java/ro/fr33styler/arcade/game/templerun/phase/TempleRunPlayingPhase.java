package ro.fr33styler.arcade.game.templerun.phase;

import ro.fr33styler.arcade.game.templerun.TempleRunGame;
import ro.fr33styler.arcade.game.templerun.player.TempleRunGamer;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunBooster;
import ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.support.random.Randoms;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class TempleRunPlayingPhase implements Phase {
   private final TempleRunGame a;

   public TempleRunPlayingPhase(TempleRunGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.a(this.a.AAsBlockPartySettings().r());
      this.a.a((TempleRunGamer[])this.a.getGamers().a(new TempleRunGamer[this.a.getGamers().size()]));

      for (TempleRunGamer var2 : this.a.getGamers()) {
         var2.b(this.a.getMap().e());
         var2.a(this.a.getMap().e());
         this.a.p().a(var2.p());
         var2.a(LegacySounds.L, 1.0F, 2.0F);
      }

      this.a.getMap().g().b(Chunk::load);
      int var6 = Randoms.a().nextInt(10, 20);

      for (Location var3 : this.a.getMap().i()) {
         ItemStack var4;
         if (var6 > 0) {
            var6--;
            var4 = new ItemStack(Material.GOLD_NUGGET);
         } else {
            var6 = Randoms.a().nextInt(10, 20);
            TempleRunBooster var5 = (TempleRunBooster)Randoms.a(TempleRunBooster.values());
            var4 = new ItemStack(var5.a(), 1, (short)0, (byte)var5.b());
         }

         Item var8 = var3.getWorld().dropItem(var3, var4);
         var8.setVelocity(new Vector(0, 0, 0));
         this.a.w().put(var8.getUniqueId(), var8);
      }
   }

   public void stop() {
      this.a.w().values().forEach(Entity::remove);
      this.a.w().clear();
      this.a.p().a();
      this.a.q().a();
      this.a.a((ro.fr33styler.arcade.game.templerun.player.TempleRunGamer[])null);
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
         if (this.a.x() > 0) {
            this.a.a(this.a.x() - 1);
            this.a.z();

            for (TempleRunGamer var4 : this.a.getGamers()) {
               TempleRunPowerup var5 = var4.t();
               if (var5 != null) {
                  if (var5.b() > 0) {
                     var5.a(var5.b() - 1);
                  } else {
                     var4.a((ro.fr33styler.arcade.game.templerun.powerup.TempleRunPowerup)null);
                  }
               }

               var4.a(this.a.e().au(), var4);
            }
         } else {
            this.a.A();
         }
      }
   }
}
