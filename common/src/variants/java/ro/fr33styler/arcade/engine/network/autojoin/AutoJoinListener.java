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
   private final AutoJoinController a;

   public AutoJoinListener(AutoJoinController var1) {
      this.a = var1;
   }

   @EventHandler(priority = EventPriority.HIGH)
   public void a(PlayerJoinEvent var1) {
      DefaultUser var2 = (DefaultUser)this.a.d().getUsers().c(var1.getPlayer());
      var1.setJoinMessage((java.lang.String)null);
      Player var3 = var2.toPlayer();
      Session var4 = this.a.c();
      if (var4 == null) {
         var3.kickPlayer(var2.getEngine().g().c());
      } else {
         Result var5 = var4.canPlay(var2);
         if (var5.successful()) {
            var4.addPlayer(var2);
         } else {
            var3.kickPlayer(var5.errorMessage());
         }
      }
   }

   @EventHandler
   public void a(PlayerQuitEvent var1) {
      var1.setQuitMessage((java.lang.String)null);
   }

   @EventHandler
   public void a(ServerListPingEvent var1) {
      Session var2 = this.a.c();
      if (var2 == null) {
         var1.setMotd("§c§lYou need to have games to activate AutoJoin");
      } else {
         var1.setMaxPlayers(var2.getStatus().maximumPlayers());
         var1.setMotd(var2.getStatus().phaseName());
      }
   }

   @EventHandler
   public void a(PlayerLoginEvent var1) {
      if (this.a.c() == null) {
         var1.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, this.a.d().g().c());
      } else {
         Result var2 = this.a.c().canPlay(EngineUtils.b, List.of());
         if (!var2.successful()) {
            var1.disallow(org.bukkit.event.player.PlayerLoginEvent.Result.KICK_OTHER, var2.errorMessage());
         }
      }
   }

   @EventHandler
   public void a(GameLeaveEvent var1) {
      this.a.f().a(var1.getPlayer(), this.a.e().a());
      if (this.a.e().b()) {
         this.a.f().a(var1.getPlayer());
      }
   }
}
