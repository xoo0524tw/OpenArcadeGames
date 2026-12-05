package ro.fr33styler.arcade.game.blockparty.listener;

import ro.fr33styler.arcade.engine.game.listener.GameListener;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.BlockPartyManager;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.platform.compat.ArcadeParticle;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BlockPartyListener extends GameListener {
   public BlockPartyListener(BlockPartyManager blockPartyManager) {
      super(blockPartyManager);
   }

   @EventHandler
   public void a(PlayerMoveEvent event) {
      Location location = event.getTo();
      Player player = event.getPlayer();
      BlockPartyGamer blockPartyGamer = this.a(player, BlockPartyGamer.class);
      if (blockPartyGamer != null && location != null && !Locations.a(event.getFrom(), location)) {
         BlockPartyGame blockPartyGame = blockPartyGamer.getGame();
         if (blockPartyGamer.f()) {
            if (!blockPartyGame.getMap().getPlayZone().a(location)) {
               player.setFlying(true);
               blockPartyGamer.a(blockPartyGame.getMap().getSpectator());
            }
         } else if (!blockPartyGame.isFloorCleared() && !blockPartyGame.isDancingActive()) {
            if (blockPartyGame.getMap().getFloorZone().b().getY() > player.getLocation().getY() + 10.0) {
               blockPartyGamer.r();
               blockPartyGame.checkEndCondition();
            }
         } else if (player.hasPotionEffect(PotionEffectType.JUMP) && location.getY() > event.getFrom().getY()) {
            event.setTo(event.getFrom());
         }
      }
   }

   @EventHandler
   public void a(PlayerTeleportEvent event) {
      if (event.getCause() == TeleportCause.ENDER_PEARL) {
         BlockPartyGamer blockPartyGamer = this.a(event.getPlayer(), BlockPartyGamer.class);
         if (blockPartyGamer == null || blockPartyGamer.f()) {
            return;
         }

         Location location = event.getTo();
         if (location != null && !blockPartyGamer.getGame().getMap().getFloorZone().a(location, 3)) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      BlockPartyGamer blockPartyGamer = this.a(player, BlockPartyGamer.class);
      if (blockPartyGamer != null && !blockPartyGamer.f()) {
         BlockPartyGame blockPartyGame = blockPartyGamer.getGame();
         if (EngineUtils.b(event.getAction())) {
            ItemStack item = event.getItem();
            if (item == null) {
               return;
            }

            if (item.getType() == Material.ENDER_PEARL) {
               player.launchProjectile(EnderPearl.class);
               Players.a(blockPartyGame.getEngine().getPlatform(), player, event);
            } else if (item.getType() == Material.FEATHER) {
               player.setVelocity(player.getEyeLocation().getDirection().multiply(2));
               Players.a(blockPartyGame.getEngine().getPlatform(), player, event);
            }
         }

         if (VersionAdapters.get().isMainHandInteract(blockPartyGame.getEngine().getPlatform(), event) && event.getAction() == Action.LEFT_CLICK_BLOCK) {
            Block block = event.getClickedBlock();
            if (blockPartyGame.getBlockHologram() != null && blockPartyGame.getBlockHologram().block().equals(block)) {
               blockPartyGamer.s();
               blockPartyGamer.d(blockPartyGamer.n() + 1);
               VersionAdapters.get().spawnParticle(block.getWorld(), ArcadeParticle.LAVA, block.getLocation(), 50, 2.0, 5.0, 2.0, 0.0);
            }
         }
      }
   }
}
