package ro.fr33styler.arcade.game.tnttag.listener;

import ro.fr33styler.arcade.engine.effect.firework.Fireworks;
import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tnttag.TNTTagGame;
import ro.fr33styler.arcade.game.tnttag.TNTTagManager;
import ro.fr33styler.arcade.game.tnttag.player.TNTTagGamer;

import org.bukkit.Location;
import org.bukkit.entity.Firework;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.inventory.meta.FireworkMeta;

public class TNTTagListener extends GameListener {
   public TNTTagListener(TNTTagManager tNTTagManager) {
      super(tNTTagManager);
   }

   @EventHandler
   public void a(EntityDamageEvent event) {
      TNTTagGamer tNTTagGamer = this.a(event.getEntity(), TNTTagGamer.class);
      if (tNTTagGamer != null && !tNTTagGamer.f()) {
         tNTTagGamer.toPlayer().setHealth(20.0);
         event.setDamage(0.1);
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      TNTTagGamer tNTTagGamer = this.a(player, TNTTagGamer.class);
      if (tNTTagGamer != null && location != null && !Locations.a(event.getFrom(), location)) {
         TNTTagGame tNTTagGame = tNTTagGamer.getGame();
         if (tNTTagGamer.f() && !tNTTagGame.getMap().getPlayZone().a(location)) {
            player.setFlying(true);
            tNTTagGamer.a(tNTTagGame.getMap().getSpectator());
         }
      }
   }

   @EventHandler
   public void a(EntityDamageByEntityEvent event) {
      TNTTagGamer tNTTagGamer = this.a(event.getEntity(), TNTTagGamer.class);
      if (tNTTagGamer != null && !tNTTagGamer.f()) {
         Player player = tNTTagGamer.toPlayer();
         TNTTagGamer tNTTagGamer2 = this.a(event.getDamager(), TNTTagGamer.class);
         if (tNTTagGamer2 != null && !tNTTagGamer2.f()) {
            TNTTagGame tNTTagGame = tNTTagGamer.getGame();
            if (tNTTagGamer2.q() && !tNTTagGamer.q()) {
               tNTTagGamer2.s();
               tNTTagGamer.a(tNTTagGamer2);
               tNTTagGamer.sendMessage(tNTTagGame.getMessages().getPlayerTagged(), tNTTagGamer2);
               tNTTagGamer2.sendMessage(tNTTagGame.getMessages().getPlayerYouTagged(), tNTTagGamer);
               Firework firework = Fireworks.a(player.getEyeLocation().add(0.0, 0.3, 0.0), tNTTagGame.getSettings().getFireworkType(), tNTTagGame.getSettings().getFireworkColors());
               FireworkMeta fireworkMeta = firework.getFireworkMeta();
               fireworkMeta.setPower(tNTTagGame.getSettings().getFireworkPower());
               firework.setFireworkMeta(fireworkMeta);
               if (tNTTagGame.getSettings().isAutoDetonate()) {
                  VersionAdapters.get().detonateFirework(tNTTagGame.getEngine().getPlatform(), firework);
               }
            }

            if (tNTTagGame.getSettings().isCustomKnockBack() && player.getNoDamageTicks() == 0) {
               tNTTagGamer.toPlayer().setVelocity(tNTTagGamer2.toPlayer().getEyeLocation().getDirection().multiply(tNTTagGame.getSettings().getCustomKnockBackMultiplier()).setY(0.2));
            }
         } else {
            event.setCancelled(true);
         }
      }
   }
}
