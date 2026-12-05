package ro.fr33styler.arcade.engine.network.autojoin;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.support.EngineUtils;

import java.util.List;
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

public class AutoJoinListener implements Listener {
   private final AutoJoinController autoJoinController;

   public AutoJoinListener(AutoJoinController autoJoinController2) {
      this.autoJoinController = autoJoinController2;
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void onPlayerJoin(PlayerJoinEvent event) {
      DefaultUser defaultUser = (DefaultUser)this.autoJoinController.getEngine().getUsers().c(event.getPlayer());
      event.setJoinMessage((java.lang.String)null);
      Player player = defaultUser.toPlayer();
      Session session = this.autoJoinController.findAvailableSession();
      if (session == null) {
         player.kickPlayer(defaultUser.getEngine().getMessages().getQuickjoinNotFound());
      } else {
         Result result = session.canPlay(defaultUser);
         if (result.successful()) {
            session.addPlayer(defaultUser);
         } else {
            player.kickPlayer(result.errorMessage());
         }
      }
   }

   @EventHandler
   public void onPlayerQuit(PlayerQuitEvent event) {
      event.setQuitMessage((java.lang.String)null);
   }

   @EventHandler
   public void onServerListPing(ServerListPingEvent event) {
      Session session = this.autoJoinController.findAvailableSession();
      if (session == null) {
         event.setMotd("§c§lYou need to have games to activate AutoJoin");
      } else {
         event.setMaxPlayers(session.getStatus().maximumPlayers());
         event.setMotd(session.getStatus().phaseName());
      }
   }

   @EventHandler
   public void onPlayerLogin(PlayerLoginEvent event) {
      if (this.autoJoinController.findAvailableSession() == null) {
         event.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, this.autoJoinController.getEngine().getMessages().getQuickjoinNotFound());
      } else {
         Result result = this.autoJoinController.findAvailableSession().canPlay(EngineUtils.ZERO_UUID, List.of());
         if (!result.successful()) {
            event.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, result.errorMessage());
         }
      }
   }

   @EventHandler
   public void onGameLeave(GameLeaveEvent event) {
      this.autoJoinController.getManager().sendToServer(event.getPlayer(), this.autoJoinController.getSettings().getReturnServer());
      if (this.autoJoinController.getSettings().isKickPlayerOnLeave()) {
         this.autoJoinController.getManager().kickPlayerDelayed(event.getPlayer());
      }
   }
}
