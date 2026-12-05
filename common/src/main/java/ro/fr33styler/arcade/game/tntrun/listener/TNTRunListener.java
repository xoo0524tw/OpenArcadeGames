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
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class TNTRunListener extends GameListener {
   private final TNTRunManager manager2;

   public TNTRunListener(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.manager2 = tNTRunManager;
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.a(player, TNTRunGamer.class);
      if (tNTRunGamer != null && !tNTRunGamer.f() && EngineUtils.b(event.getAction()) && VersionAdapters.get().isMainHandInteract(this.manager2.getEngine().getPlatform(), event)) {
         if (tNTRunGamer.n() > 0 && event.getItem() != null && event.getItem().getType() == Material.FEATHER) {
            TNTRunGame tNTRunGame = tNTRunGamer.getGame();
            player.setVelocity(player.getEyeLocation().getDirection().multiply(tNTRunGame.getSettings().getJumpDistance()).setY(tNTRunGame.getSettings().getJumpDistance()));
            tNTRunGamer.d(tNTRunGamer.n() - 1);
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleFlightEvent event) {
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.a(player, TNTRunGamer.class);
      if (tNTRunGamer != null && !tNTRunGamer.f()) {
         event.setCancelled(true);
         player.setAllowFlight(false);
         player.setFlying(false);
         if (tNTRunGamer.n() > 0) {
            TNTRunGame tNTRunGame = tNTRunGamer.getGame();
            player.setVelocity(player.getEyeLocation().getDirection().multiply(tNTRunGame.getSettings().getJumpDistance()).setY(tNTRunGame.getSettings().getJumpDistance()));
            tNTRunGamer.d(tNTRunGamer.n() - 1);
         }
      }
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.a(player, TNTRunGamer.class);
      if (tNTRunGamer != null && location != null && !Locations.a(event.getFrom(), location)) {
         TNTRunGame tNTRunGame = tNTRunGamer.getGame();
         if (tNTRunGamer.f()) {
            if (!tNTRunGame.getMap().getPlayZone().a(location)) {
               player.setFlying(true);
               tNTRunGamer.a(tNTRunGame.getMap().getSpectator());
            }
         } else if (tNTRunGame.u() >= tNTRunGame.getSettings().getSafeDuration()) {
            if (!tNTRunGame.getMap().getPlayZone().a(location)) {
               tNTRunGamer.o();
            } else {
               tNTRunGame.a(location.getBlock());
               if (tNTRunGamer.n() > 0 && location.getBlock().getRelative(BlockFace.DOWN).isEmpty()) {
                  player.setAllowFlight(true);
               }
            }
         }
      }
   }
}
