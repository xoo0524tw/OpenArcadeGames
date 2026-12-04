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
   private final RemoteJoinController a;

   public GameServerListener(RemoteJoinController var1) {
      this.a = var1;
   }

   private DefaultEngine a() {
      return this.a.d();
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(PlayerJoinEvent var1) {
      DefaultUser var2 = (DefaultUser)this.a().getUsers().c(var1.getPlayer());
      var1.setJoinMessage((java.lang.String)null);
      Player var3 = var2.toPlayer();
      SessionRequest var4 = (SessionRequest)this.a().getGameManagerRegistry().c().get(var2.getUUID());
      if (var4 == null) {
         if (!var2.toPlayer().hasPermission(this.a().b() + ".reservation.exempt")) {
            var3.kickPlayer(this.a().g().f());
         }
      } else {
         Session var5 = var4.a();
         Result var6 = var4.b().a(var5, (ro.fr33styler.arcade.api.engine.player.User)var2);
         if (var6.successful()) {
            var4.b().a(var5, var2);
         } else {
            var3.kickPlayer(var6.errorMessage());
            this.a().getGameManagerRegistry().c().remove(var2.getUUID());
         }
      }
   }

   @EventHandler
   public void a(PlayerQuitEvent var1) {
      var1.setQuitMessage((java.lang.String)null);
   }

   @EventHandler
   public void a(ServerListPingEvent var1) {
      var1.setMotd("§c§lYou cannot join this way while remote join is enabled!");
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void a(PlayerLoginEvent var1) {
      Player var2 = var1.getPlayer();
      SessionRequest var3 = (SessionRequest)this.a().getGameManagerRegistry().c().get(var2.getUniqueId());
      if (var3 == null) {
         if (!var2.hasPermission(this.a().b() + ".reservation.exempt")) {
            var1.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, this.a().g().f());
         }
      } else {
         Session var4 = var3.a();
         Result var5 = var3.b().a(var4, var2.getUniqueId(), List.of());
         if (!var5.successful()) {
            var1.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, var5.errorMessage());
            this.a().getGameManagerRegistry().c().remove(var2.getUniqueId());
         }
      }
   }

   @EventHandler
   public void a(GameLeaveEvent var1) {
      Bukkit.getScheduler().runTask(this.a.g().a().getPlugin(), () -> {
         if (!var1.getGamer().toUser().isInGame()) {
            Player var2 = var1.getPlayer();
            this.a.g().a(var2, this.a.f().d().b());
            if (this.a.f().a()) {
               this.a.g().a(var2);
            }
         }
      });
   }
}
