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
   private final TNTRunManager tntRunManager;

   public TNTRunListener(TNTRunManager tNTRunManager) {
      super(tNTRunManager);
      this.tntRunManager = tNTRunManager;
   }

   @EventHandler
   public void onPlayerInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.getActiveGamer(player, TNTRunGamer.class);
      if (tNTRunGamer != null && !tNTRunGamer.isSpectator() && EngineUtils.isRightClick(event.getAction()) && VersionAdapters.get().isMainHandInteract(this.tntRunManager.getEngine().getPlatform(), event)) {
         if (tNTRunGamer.getDoubleJumpsRemaining() > 0 && event.getItem() != null && event.getItem().getType() == Material.FEATHER) {
            TNTRunGame tNTRunGame = tNTRunGamer.getGame();
            player.setVelocity(player.getEyeLocation().getDirection().multiply(tNTRunGame.getSettings().getJumpDistance()).setY(tNTRunGame.getSettings().getJumpDistance()));
            tNTRunGamer.setDoubleJumpsRemaining(tNTRunGamer.getDoubleJumpsRemaining() - 1);
         }
      }
   }

   @EventHandler
   public void onPlayerToggleFlight(PlayerToggleFlightEvent event) {
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.getActiveGamer(player, TNTRunGamer.class);
      if (tNTRunGamer != null && !tNTRunGamer.isSpectator()) {
         event.setCancelled(true);
         player.setAllowFlight(false);
         player.setFlying(false);
         if (tNTRunGamer.getDoubleJumpsRemaining() > 0) {
            TNTRunGame tNTRunGame = tNTRunGamer.getGame();
            player.setVelocity(player.getEyeLocation().getDirection().multiply(tNTRunGame.getSettings().getJumpDistance()).setY(tNTRunGame.getSettings().getJumpDistance()));
            tNTRunGamer.setDoubleJumpsRemaining(tNTRunGamer.getDoubleJumpsRemaining() - 1);
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      TNTRunGamer tNTRunGamer = this.getActiveGamer(player, TNTRunGamer.class);
      if (tNTRunGamer != null && location != null && !Locations.isSameBlock(event.getFrom(), location)) {
         TNTRunGame tNTRunGame = tNTRunGamer.getGame();
         if (tNTRunGamer.isSpectator()) {
            if (!tNTRunGame.getMap().getPlayZone().contains(location)) {
               player.setFlying(true);
               tNTRunGamer.teleport(tNTRunGame.getMap().getSpectator());
            }
         } else if (tNTRunGame.getElapsedSeconds() >= tNTRunGame.getSettings().getSafeDuration()) {
            if (!tNTRunGame.getMap().getPlayZone().contains(location)) {
               tNTRunGamer.eliminate();
            } else {
               tNTRunGame.queueCrumbleBlock(location.getBlock());
               if (tNTRunGamer.getDoubleJumpsRemaining() > 0 && location.getBlock().getRelative(BlockFace.DOWN).isEmpty()) {
                  player.setAllowFlight(true);
               }
            }
         }
      }
   }
}
