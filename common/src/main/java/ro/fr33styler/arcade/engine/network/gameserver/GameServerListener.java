package ro.fr33styler.arcade.engine.network.gameserver;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;

import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.server.ServerListPingEvent;
import ro.fr33styler.arcade.api.engine.event.game.player.GameLeaveEvent;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class GameServerListener implements Listener {
   private final RemoteJoinController remoteJoinController;

   public GameServerListener(RemoteJoinController remoteJoinController2) {
      this.remoteJoinController = remoteJoinController2;
   }

   private DefaultEngine a() {
      return this.remoteJoinController.d();
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(PlayerJoinEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.a().getUsers().c(event.getPlayer());
      event.setJoinMessage((java.lang.String)null);
      Player player = defaultUser.toPlayer();
      SessionRequest sessionRequest = (SessionRequest)this.a().getGameManagerRegistry().getMap().get(defaultUser.getUUID());
      if (sessionRequest == null) {
         if (!defaultUser.toPlayer().hasPermission(this.a().getNamespace() + ".reservation.exempt")) {
            player.kickPlayer(this.a().getMessages().getGameNoReservation());
         }
      } else {
         Session session = sessionRequest.getSession();
         Result result = sessionRequest.getSessionRequestType().a(session, (ro.fr33styler.arcade.api.engine.player.User)defaultUser);
         if (result.successful()) {
            sessionRequest.getSessionRequestType().a(session, defaultUser);
         } else {
            player.kickPlayer(result.errorMessage());
            this.a().getGameManagerRegistry().getMap().remove(defaultUser.getUUID());
         }
      }
   }

   @EventHandler
   public void a(PlayerQuitEvent event) {
      event.setQuitMessage((java.lang.String)null);
   }

   @EventHandler
   public void a(ServerListPingEvent event) {
      event.setMotd("§c§lYou cannot join this way while remote join is enabled!");
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void a(PlayerLoginEvent event) {
      Player player = event.getPlayer();
      SessionRequest sessionRequest = (SessionRequest)this.a().getGameManagerRegistry().getMap().get(player.getUniqueId());
      if (sessionRequest == null) {
         if (!player.hasPermission(this.a().getNamespace() + ".reservation.exempt")) {
            event.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, this.a().getMessages().getGameNoReservation());
         }
      } else {
         Session session = sessionRequest.getSession();
         Result result = sessionRequest.getSessionRequestType().a(session, player.getUniqueId(), List.of());
         if (!result.successful()) {
            event.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, result.errorMessage());
            this.a().getGameManagerRegistry().getMap().remove(player.getUniqueId());
         }
      }
   }

   @EventHandler
   public void a(GameLeaveEvent event) {
      Bukkit.getScheduler().runTask(this.remoteJoinController.getManager25().getEngine().getPlugin(), () -> {
         if (!event.getGamer().toUser().isInGame()) {
            Player player = event.getPlayer();
            this.remoteJoinController.getManager25().a(player, this.remoteJoinController.getSettings7().getServer().getReturnServer());
            if (this.remoteJoinController.getSettings7().isKickPlayerOnLeave()) {
               this.remoteJoinController.getManager25().a(player);
            }
         }
      });
   }
}
