package ro.fr33styler.arcade.game.tntrun.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.TNTRunManager;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.EquipmentSlot;

public class TNTRunListener extends GameListener {
   public TNTRunListener(TNTRunManager var1) {
      super(var1);
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      TNTRunGamer var3 = this.a(var2, TNTRunGamer.class);
      if (var3 != null && !var3.f() && EngineUtils.b(var1.getAction()) && var1.getHand() == EquipmentSlot.HAND) {
         if (var3.n() > 0 && var1.getItem() != null && var1.getItem().getType() == Material.FEATHER) {
            TNTRunGame var4 = var3.getGame();
            var2.setVelocity(var2.getEyeLocation().getDirection().multiply(var4.AAsBlockPartySettings().q()).setY(var4.AAsBlockPartySettings().q()));
            var3.d(var3.n() - 1);
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent var1) {
      Player var2 = var1.getPlayer();
      TNTRunGamer var3 = this.a(var2, TNTRunGamer.class);
      if (var3 != null && !var3.f()) {
         var1.setCancelled(true);
         var2.setAllowFlight(false);
         var2.setFlying(false);
         if (var3.n() > 0) {
            TNTRunGame var4 = var3.getGame();
            var2.setVelocity(var2.getEyeLocation().getDirection().multiply(var4.AAsBlockPartySettings().q()).setY(var4.AAsBlockPartySettings().q()));
            var3.d(var3.n() - 1);
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      TNTRunGamer var4 = this.a(var3, TNTRunGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var1.getFrom(), var2)) {
         TNTRunGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().f().a(var2)) {
               var3.setFlying(true);
               var4.a(var5.getMap().g());
            }
         } else if (var5.u() >= var5.AAsBlockPartySettings().p()) {
            if (!var5.getMap().f().a(var2)) {
               var4.o();
            } else {
               var5.a(var2.getBlock());
               if (var4.n() > 0 && var2.getBlock().getRelative(BlockFace.DOWN).isEmpty()) {
                  var3.setAllowFlight(true);
               }
            }
         }
      }
   }
}
