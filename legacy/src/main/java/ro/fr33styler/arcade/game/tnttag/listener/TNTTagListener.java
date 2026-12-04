package ro.fr33styler.arcade.game.tnttag.listener;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import org.bukkit.Location;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.meta.FireworkMeta;

public class TNTTagListener extends GameListener {
   public TNTTagListener(TNTTagManager var1) {
      super(var1);
   }

   @EventHandler
   public void a(EntityDamageEvent var1) {
      TNTTagGamer var2 = this.a(var1.getEntity(), TNTTagGamer.class);
      if (var2 != null && !var2.f()) {
         var2.toPlayer().setHealth(20.0);
         var1.setDamage(0.1);
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      TNTTagGamer var4 = this.a(var3, TNTTagGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var1.getFrom(), var2)) {
         TNTTagGame var5 = var4.getGame();
         if (var4.f() && !var5.getMap().f().a(var2)) {
            var3.setFlying(true);
            var4.a(var5.getMap().g());
         }
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent var1) {
      TNTTagGamer var2 = this.a(var1.getEntity(), TNTTagGamer.class);
      if (var2 != null && !var2.f()) {
         Player var3 = var2.toPlayer();
         TNTTagGamer var4 = this.a(var1.getDamager(), TNTTagGamer.class);
         if (var4 != null && !var4.f()) {
            TNTTagGame var5 = var2.getGame();
            if (var4.q() && !var2.q()) {
               var4.s();
               var2.a(var4);
               var2.a(var5.e().ak(), var4);
               var4.a(var5.e().al(), var2);
               Firework var6 = Fireworks.a(var3.getEyeLocation().add(0.0, 0.3, 0.0), var5.AAsBlockPartySettings().w(), var5.AAsBlockPartySettings().x());
               FireworkMeta var7 = var6.getFireworkMeta();
               var7.setPower(var5.AAsBlockPartySettings().y());
               var6.setFireworkMeta(var7);
               if (var5.AAsBlockPartySettings().z()) {
                  var5.j().k().a(var6);
               }
            }

            if (var5.AAsBlockPartySettings().A() && var3.getNoDamageTicks() == 0) {
               var2.toPlayer().setVelocity(var4.toPlayer().getEyeLocation().getDirection().multiply(var5.AAsBlockPartySettings().B()).setY(0.2));
            }
         } else {
            var1.setCancelled(true);
         }
      }
   }
}
