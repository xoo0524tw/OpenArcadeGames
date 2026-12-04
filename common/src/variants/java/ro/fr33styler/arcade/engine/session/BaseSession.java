package ro.fr33styler.arcade.engine.session;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;
import ro.fr33styler.arcade.engine.session.status.DefaultSessionStatus;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.event.game.player.GameJoinEvent;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Status;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.player.User;

public abstract class BaseSession implements Session {
   private final DefaultSessionStatus a;

   public BaseSession(AbstractGame var1) {
      this.a = new DefaultSessionStatus(var1);
   }

   public abstract AbstractGame a();

   public String getId() {
      return this.a().getMap().getId();
   }

   public Status getStatus() {
      return this.a;
   }

   protected int b() {
      int var1 = 0;

      for (SessionRequest var3 : this.a().j().getGameManagerRegistry().c().values()) {
         if (var3.a() == this) {
            var1++;
         }
      }

      return var1;
   }

   public Result canPlay(UUID var1, Collection<UUID> var2) {
      if (this.a().getPhase() != this.a().getPhaseLifecycle().getWaiting()) {
         return new Result(false, this.a().e().I());
      } else {
         return !this.a().j().getGameManagerRegistry().c().containsKey(var1)
               && this.a().getGamers().size() + this.b() + var2.size() + 1 > this.a().getMap().getMaximumPlayers()
            ? new Result(false, this.a().e().H())
            : Result.SUCCESSFUL;
      }
   }

   public Result canPlay(User var1) {
      Player var2 = var1.toPlayer();
      if (this.a().getMap().d()
         && !var2.hasPermission(this.a().getManager().getId() + ".admin")
         && !var2.hasPermission(this.a().getManager().getId() + ".moderator")) {
         Party var3 = var1.getParty();
         if ((var3 == null || var3.getLeader().equals(var1.getUUID())) && !var2.hasPermission(this.a().getManager().getId() + ".private")) {
            return new Result(false, this.a().e().G());
         }
      }

      if (!this.a().j().getGameManagerRegistry().c().containsKey(var1.getUUID())) {
         if (var1.getGamer() instanceof BaseGamer var5 && !var5.g()) {
            return new Result(false, this.a().e().F());
         }

         Party var6 = var1.getParty();
         if (var6 != null) {
            if (!var6.getLeader().equals(var1.getUUID()) && !this.a().getGamers().contains(var6.getLeader())) {
               return new Result(false, this.a().j().g().M());
            }

            return this.canPlay(var1.getUUID(), var6.getMembers());
         }
      }

      return this.canPlay(var1.getUUID(), List.of());
   }

   public abstract void addPlayer(User var1);

   public Result canPlayStarted(UUID var1, Collection<UUID> var2) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canPlayStarted(User var1) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addPlayerStarted(User var1) {
   }

   protected <T extends BaseGamer> T a(User var1, Function<DefaultUser, T> var2) {
      Player var3 = var1.toPlayer();
      DefaultUser var4 = (DefaultUser)var1;
      if (var4.isInGame()) {
         var1.getGamer().leave();
      }

      DefaultEngine var5 = var4.getEngine();
      var4.i();
      Players.a(var5.k(), var3);
      var5.k().a(var3, 0.0);
      BaseGamer var6 = (BaseGamer)var2.apply(var4);
      var6.a(this.a().k());
      if (this.a().AAsBlockPartySettings().i()) {
         PlayerVisibility.a(var5.getPlugin(), var3, this.a().getGamers(), var5.getUsers());
         if (var6.f()) {
            PlayerVisibility.b(var5.getPlugin(), var3, this.a().getGamers());
         }
      }

      SessionRequest var7 = (SessionRequest)this.a().j().getGameManagerRegistry().c().remove(var6.getUUID());
      if (var7 != null) {
         var6.a(var7.c());
      }

      var4.a(var6);
      Bukkit.getPluginManager().callEvent(new GameJoinEvent(var4.getGamer()));
      Party var8 = var6.d();
      if (var8 != null && var4.getUUID().equals(var8.getLeader())) {
         for (UUID var10 : var8.getMembers()) {
            DefaultUser var11 = (DefaultUser)var5.getUsers().a(var10);
            if (var11 != null) {
               if (var11.isInGame()) {
                  if (var11.getGame() == this.a()) {
                     var5.getGameManagerRegistry().c().remove(var11.getUUID());
                  } else {
                     var11.getGamer().leave();
                  }
               }

               if (this.canPlay(var11).successful()) {
                  this.addPlayer(var11);
               }
            }
         }
      }

      return (T)var6;
   }

   public Result canSpectate(UUID var1) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canSpectate(User var1) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addSpectator(User var1) {
   }

   public Result canRejoin(UUID var1) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canRejoin(User var1) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addRejoin(User var1) {
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "id" -> this.getId();
         case "display_name" -> this.a().e().a();
         default -> this.a.getVariable(var1);
      };
   }
}
