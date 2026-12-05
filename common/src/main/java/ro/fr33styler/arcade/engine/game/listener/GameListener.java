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
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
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
   private final AbstractGameManager manager;

   public GameListener(AbstractGameManager manager2) {
      this.manager = manager2;
   }

   protected <T extends BaseGamer> T a(Entity entity, Class<T> clazz) {
      DefaultUser defaultUser = (DefaultUser)this.manager.getEngine().getUsers().a(entity);
      if (defaultUser != null && defaultUser.isInGame()) {
         Game game = defaultUser.getGame();
         Gamer gamer = defaultUser.getGamer();
         if (game.getManager() == this.manager
            && clazz.isInstance(gamer)
            && (game.getPhase() == game.getPhaseLifecycle().getPlaying() || game.getPhase() == game.getPhaseLifecycle().getEnding())) {
            return (T)clazz.cast(gamer);
         }
      }

      return null;
   }

   @EventHandler
   public void a(PlayerJoinEvent event) {
      this.manager.loadPlayerData(event.getPlayer());
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void a(PlayerQuitEvent event) {
      this.manager.unloadPlayerData(event.getPlayer().getUniqueId());
   }

   @EventHandler
   public void a(GameJoinEvent event) {
      Game game = event.getGame();
      if (game.getManager() == this.manager && event.getGamer() instanceof BaseGamer var3) {
         if (game.getPhase() instanceof CountdownPhase var6) {
            var6.a(var3);
         }

         BaseGameStatistics baseGameStatistics = this.manager.getData(var3.getUUID());
         if (baseGameStatistics != null && baseGameStatistics.a()) {
            var3.a(baseGameStatistics.getMap());
         }
      }
   }

   @EventHandler
   public void a(GameLeaveEvent event) {
      Game game = event.getGame();
      if (game.getManager() == this.manager && event.getGamer() instanceof BaseGamer var3 && game.getPhase() instanceof CountdownPhase var4) {
         var4.b(var3);
      }
   }

   @EventHandler
   public void a(PlayerInteractAtEntityEvent event) {
      Player player = event.getPlayer();
      BaseGamer baseGamer = this.a(player, BaseGamer.class);
      if (baseGamer != null && baseGamer.g()) {
         AbstractGame abstractGame = baseGamer.getGame();
         BaseGamer baseGamer2 = (BaseGamer)abstractGame.getGamers().a(event.getRightClicked());
         if (baseGamer2 != null && !baseGamer2.f()) {
            baseGamer.getSpectatorOptions().setPlayer(baseGamer2.toPlayer());
            player.setGameMode(GameMode.SPECTATOR);
            player.setSpectatorTarget(baseGamer2.toPlayer());
         }
      }
   }

   @EventHandler
   public void a(PlayerToggleSneakEvent event) {
      Player player = event.getPlayer();
      BaseGamer baseGamer = this.a(player, BaseGamer.class);
      if (baseGamer != null && event.isSneaking() && player.getSpectatorTarget() != null && baseGamer.f()) {
         player.setGameMode(GameMode.SURVIVAL);
         player.setAllowFlight(true);
         player.setFlying(true);
         baseGamer.sendTitle(baseGamer.getGame().getMessages().getSpectatorSpectateExitTitle(), "", 0, 35, 0);
      }
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(AsyncPlayerChatEvent event) {
      Player player = event.getPlayer();
      BaseGamer baseGamer = this.a(player, BaseGamer.class);
      if (baseGamer != null && baseGamer.getGame().getSettings().isChatPrivate() && !event.isCancelled()) {
         if (baseGamer.getGame().getPhase() != baseGamer.getGame().getPhaseLifecycle().getPlaying()) {
            return;
         }

         event.setCancelled(true);
         Bukkit.getScheduler().runTask(this.manager.getEngine().getPlugin(), () -> {
            AbstractGame abstractGame = baseGamer.getGame();
            Context context = Contexts.a(baseGamer, var1xx -> var1xx.equals("message") ? event.getMessage() : null);
            if (baseGamer.g()) {
               String text = abstractGame.getMessages().getChatInGameSpectator().a(context);
               if (abstractGame.getEngine().hasPlaceholderResolver()) {
                  text = abstractGame.getEngine().getPlaceholderResolver().a(player, text);
               }

               for (BaseGamer baseGamer2 : abstractGame.getGamers()) {
                  if (baseGamer2.g()) {
                     baseGamer2.sendMessage(text);
                  }
               }

               Bukkit.getConsoleSender().sendMessage(text);
            } else {
               String text2 = abstractGame.getMessages().getChatInGame().a(context);
               if (abstractGame.getEngine().hasPlaceholderResolver()) {
                  text2 = abstractGame.getEngine().getPlaceholderResolver().a(player, text2);
               }

               abstractGame.getGamers().a(text2);
               Bukkit.getConsoleSender().sendMessage(text2);
            }
         });
      }
   }

   @EventHandler
   public void a(SignChangeEvent event) {
      Player player = event.getPlayer();
      String text = event.getLine(0);
      if (text != null && text.length() > 2) {
         text = text.substring(1, text.length() - 1);
         if (this.manager.getName().equals(text) && player.hasPermission(this.manager.getId() + ".admin")) {
            Block block = event.getBlock();
            String text2 = event.getLine(1);
            event.setCancelled(true);
            if ("QuickJoin".equals(text2)) {
               this.manager.createQuickJoinSign(block);
               this.manager.getStorage().getStorage3().getQuickJoinSigns().add(event.getBlock());
               this.manager.getStorage().getStorage3().d();
               player.sendMessage("§aThe sign has been added!");
            } else {
               Session session = this.manager.getSessions().getSession(text2);
               if (session == null) {
                  player.sendMessage("§cThe game doesn't exists.");
               } else if (VersionAdapters.get().isWallSign(block)) {
                  this.manager.getStorage().getStorage3().a(block, text2);
                  this.manager.getStorage().getStorage3().d();
                  this.manager.createJoinSign(block, text2);
                  player.sendMessage("§aThe sign has been added!");
               } else {
                  player.sendMessage("§cOnly wall signs are allowed!");
               }
            }
         }
      }
   }

   @EventHandler
   public void a(BlockBreakEvent event) {
      Player player = event.getPlayer();
      if (player.hasPermission(this.manager.getId() + ".admin")) {
         Block block = event.getBlock();
         SignStorage signStorage = this.manager.getStorage().getStorage3();
         if (signStorage.a(block) || signStorage.getQuickJoinSigns().remove(block)) {
            this.manager.getEngine().getDisplayManager().b(block);
            signStorage.d();
            player.sendMessage("§aThe sign has been removed!");
         }
      }
   }
}
