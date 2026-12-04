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
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;

public class BlockPartyListener extends GameListener {
   public BlockPartyListener(BlockPartyManager var1) {
      super(var1);
   }

   @EventHandler
   public void a(PlayerMoveEvent var1) {
      Location var2 = var1.getTo();
      Player var3 = var1.getPlayer();
      BlockPartyGamer var4 = this.a(var3, BlockPartyGamer.class);
      if (var4 != null && var2 != null && !Locations.a(var1.getFrom(), var2)) {
         BlockPartyGame var5 = var4.getGame();
         if (var4.f()) {
            if (!var5.getMap().g().a(var2)) {
               var3.setFlying(true);
               var4.a(var5.getMap().f());
            }
         } else if (!var5.D() && !var5.C()) {
            if (var5.getMap().h().b().getY() > var3.getLocation().getY() + 10.0) {
               var4.r();
               var5.G();
            }
         } else if (var3.hasPotionEffect(PotionEffectType.JUMP) && var2.getY() > var1.getFrom().getY()) {
            var1.setTo(var1.getFrom());
         }
      }
   }

   @EventHandler
   public void a(PlayerTeleportEvent var1) {
      if (var1.getCause() == TeleportCause.ENDER_PEARL) {
         BlockPartyGamer var2 = this.a(var1.getPlayer(), BlockPartyGamer.class);
         if (var2 == null || var2.f()) {
            return;
         }

         Location var3 = var1.getTo();
         if (var3 != null && !var2.getGame().getMap().h().a(var3, 3)) {
            var1.setCancelled(true);
         }
      }
   }

   @EventHandler
   public void a(PlayerInteractEvent var1) {
      Player var2 = var1.getPlayer();
      BlockPartyGamer var3 = this.a(var2, BlockPartyGamer.class);
      if (var3 != null && !var3.f()) {
         BlockPartyGame var4 = var3.getGame();
         if (EngineUtils.b(var1.getAction())) {
            ItemStack var5 = var1.getItem();
            if (var5 == null) {
               return;
            }

            if (var5.getType() == Material.ENDER_PEARL) {
               var2.launchProjectile(EnderPearl.class);
               Players.a(var2, var1);
            } else if (var5.getType() == Material.FEATHER) {
               var2.setVelocity(var2.getEyeLocation().getDirection().multiply(2));
               Players.a(var2, var1);
            }
         }

         if (var1.getHand() == EquipmentSlot.HAND && var1.getAction() == Action.LEFT_CLICK_BLOCK) {
            Block var6 = var1.getClickedBlock();
            if (var4.x() != null && var4.x().block().equals(var6)) {
               var3.s();
               var3.d(var3.n() + 1);
               var6.getWorld().spawnParticle(Particle.LAVA, var6.getLocation(), 50, 2.0, 5.0, 2.0);
            }
         }
      }
   }
}
