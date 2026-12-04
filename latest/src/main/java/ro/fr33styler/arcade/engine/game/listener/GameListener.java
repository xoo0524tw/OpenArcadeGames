package ro.fr33styler.arcade.engine.game.listener;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.phase.CountdownPhase;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.sign.SignStorage;
import ro.fr33styler.arcade.engine.statistics.model.BaseGameStatistics;
import ro.fr33styler.arcade.engine.text.context.Contexts;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.block.data.type.WallSign;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import ro.fr33styler.arcade.api.engine.event.game.player.GameJoinEvent;
import ro.fr33styler.arcade.api.engine.event.game.player.GameLeaveEvent;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.text.Context;

public class GameListener implements Listener {
   private final AbstractGameManager a;

   public GameListener(AbstractGameManager var1) {
      this.a = var1;
   }

   protected <T extends BaseGamer> T a(Entity var1, Class<T> var2) {
      DefaultUser var3 = (DefaultUser)this.a.d().getUsers().a(var1);
      if (var3 != null && var3.isInGame()) {
         Game var4 = var3.getGame();
         Gamer var5 = var3.getGamer();
         if (var4.getManager() == this.a
            && var2.isInstance(var5)
            && (var4.getPhase() == var4.getPhaseLifecycle().getPlaying() || var4.getPhase() == var4.getPhaseLifecycle().getEnding())) {
            return (T)var2.cast(var5);
         }
      }

      return null;
   }

   @EventHandler
   public void a(PlayerJoinEvent var1) {
      this.a.a(var1.getPlayer());
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void a(PlayerQuitEvent var1) {
      this.a.b(var1.getPlayer().getUniqueId());
   }

   @EventHandler
   public void a(GameJoinEvent var1) {
      Game var2 = var1.getGame();
      if (var2.getManager() == this.a && var1.getGamer() instanceof BaseGamer var3) {
         if (var2.getPhase() instanceof CountdownPhase var6) {
            var6.a(var3);
         }

         BaseGameStatistics var7 = this.a.getData(var3.getUUID());
         if (var7 != null && var7.a()) {
            var3.a(var7.b());
         }
      }
   }

   @EventHandler
   public void a(GameLeaveEvent var1) {
      Game var2 = var1.getGame();
      if (var2.getManager() == this.a && var1.getGamer() instanceof BaseGamer var3 && var2.getPhase() instanceof CountdownPhase var4) {
         var4.b(var3);
      }
   }

   @EventHandler
   public void a(PlayerInteractAtEntityEvent var1) {
      Player var2 = var1.getPlayer();
      BaseGamer var3 = this.a(var2, BaseGamer.class);
      if (var3 != null && var3.g()) {
         AbstractGame var4 = var3.getGame();
         BaseGamer var5 = (BaseGamer)var4.getGamers().a(var1.getRightClicked());
         if (var5 != null && !var5.f()) {
            var3.h().a(var5.toPlayer());
            var2.setGameMode(GameMode.SPECTATOR);
            var2.setSpectatorTarget(var5.toPlayer());
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleSneakEvent var1) {
      Player var2 = var1.getPlayer();
      BaseGamer var3 = this.a(var2, BaseGamer.class);
      if (var3 != null && var1.isSneaking() && var2.getSpectatorTarget() != null && var3.f()) {
         var2.setGameMode(GameMode.SURVIVAL);
         var2.setAllowFlight(true);
         var2.setFlying(true);
         var3.sendTitle(var3.getGame().e().A(), "", 0, 35, 0);
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(AsyncPlayerChatEvent var1) {
      Player var2 = var1.getPlayer();
      BaseGamer var3 = this.a(var2, BaseGamer.class);
      if (var3 != null && var3.getGame().AAsBlockPartySettings().h() && !var1.isCancelled()) {
         if (var3.getGame().getPhase() != var3.getGame().getPhaseLifecycle().getPlaying()) {
            return;
         }

         var1.setCancelled(true);
         Bukkit.getScheduler().runTask(this.a.d().getPlugin(), () -> {
            AbstractGame var3x = var3.getGame();
            Context var4 = Contexts.a(var3, var1xx -> var1xx.equals("message") ? var1.getMessage() : null);
            if (var3.g()) {
               String var5 = var3x.e().aa().a(var4);
               if (var3x.j().m()) {
                  var5 = var3x.j().n().a(var2, var5);
               }

               for (BaseGamer var7 : var3x.getGamers()) {
                  if (var7.g()) {
                     var7.sendMessage(var5);
                  }
               }

               Bukkit.getConsoleSender().sendMessage(var5);
            } else {
               String var8 = var3x.e().Z().a(var4);
               if (var3x.j().m()) {
                  var8 = var3x.j().n().a(var2, var8);
               }

               var3x.getGamers().a(var8);
               Bukkit.getConsoleSender().sendMessage(var8);
            }
         });
      }
   }

   @EventHandler
   public void a(SignChangeEvent var1) {
      Player var2 = var1.getPlayer();
      String var3 = var1.getLine(0);
      if (var3 != null && var3.length() > 2) {
         var3 = var3.substring(1, var3.length() - 1);
         if (this.a.getName().equals(var3) && var2.hasPermission(this.a.getId() + ".admin")) {
            Block var4 = var1.getBlock();
            String var5 = var1.getLine(1);
            var1.setCancelled(true);
            if ("QuickJoin".equals(var5)) {
               this.a.a(var4);
               this.a.BAsBombLobbersStorage().c().b().add(var1.getBlock());
               this.a.BAsBombLobbersStorage().c().d();
               var2.sendMessage("§aThe sign has been added!");
            } else {
               Session var6 = this.a.getSessions().getSession(var5);
               if (var6 == null) {
                  var2.sendMessage("§cThe game doesn't exists.");
               } else if (var4.getBlockData() instanceof WallSign) {
                  this.a.BAsBombLobbersStorage().c().a(var4, var5);
                  this.a.BAsBombLobbersStorage().c().d();
                  this.a.a(var4, var5);
                  var2.sendMessage("§aThe sign has been added!");
               } else {
                  var2.sendMessage("§cOnly wall signs are allowed!");
               }
            }
         }
      }
   }

   @EventHandler
   public void a(BlockBreakEvent var1) {
      Player var2 = var1.getPlayer();
      if (var2.hasPermission(this.a.getId() + ".admin")) {
         Block var3 = var1.getBlock();
         SignStorage var4 = this.a.BAsBombLobbersStorage().c();
         if (var4.a(var3) || var4.b().remove(var3)) {
            this.a.d().h().b(var3);
            var4.d();
            var2.sendMessage("§aThe sign has been removed!");
         }
      }
   }
}
