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
   private final DefaultSessionStatus defaultSessionStatus;

   public BaseSession(AbstractGame abstractGame) {
      this.defaultSessionStatus = new DefaultSessionStatus(abstractGame);
   }

   public abstract AbstractGame getGame();

   public String getId() {
      return this.getGame().getMap().getId();
   }

   public Status getStatus() {
      return this.defaultSessionStatus;
   }

   protected int getReservedCount() {
      int index = 0;

      for (SessionRequest sessionRequest : this.getGame().getEngine().getGameManagerRegistry().getMap().values()) {
         if (sessionRequest.getSession() == this) {
            index++;
         }
      }

      return index;
   }

   public Result canPlay(UUID uuid, Collection<UUID> collection) {
      if (this.getGame().getPhase() != this.getGame().getPhaseLifecycle().getWaiting()) {
         return new Result(false, this.getGame().getMessages().getJoinIsStarted());
      } else {
         return !this.getGame().getEngine().getGameManagerRegistry().getMap().containsKey(uuid)
               && this.getGame().getGamers().size() + this.getReservedCount() + collection.size() + 1 > this.getGame().getMap().getMaximumPlayers()
            ? new Result(false, this.getGame().getMessages().getJoinIsFull())
            : Result.SUCCESSFUL;
      }
   }

   public Result canPlay(User user) {
      Player player = user.toPlayer();
      if (this.getGame().getMap().isUnlisted()
         && !player.hasPermission(this.getGame().getManager().getId() + ".admin")
         && !player.hasPermission(this.getGame().getManager().getId() + ".moderator")) {
         Party party = user.getParty();
         if ((party == null || party.getLeader().equals(user.getUUID())) && !player.hasPermission(this.getGame().getManager().getId() + ".private")) {
            return new Result(false, this.getGame().getMessages().getJoinGameIsPrivate());
         }
      }

      if (!this.getGame().getEngine().getGameManagerRegistry().getMap().containsKey(user.getUUID())) {
         if (user.getGamer() instanceof BaseGamer var5 && !var5.isActiveSpectator()) {
            return new Result(false, this.getGame().getMessages().getJoinAlreadyInGame());
         }

         Party party2 = user.getParty();
         if (party2 != null) {
            if (!party2.getLeader().equals(user.getUUID()) && !this.getGame().getGamers().contains(party2.getLeader())) {
               return new Result(false, this.getGame().getEngine().getMessages().getPartyOnlyLeader());
            }

            return this.canPlay(user.getUUID(), party2.getMembers());
         }
      }

      return this.canPlay(user.getUUID(), List.of());
   }

   public abstract void addPlayer(User var1);

   public Result canPlayStarted(UUID uuid, Collection<UUID> collection) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canPlayStarted(User user) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addPlayerStarted(User user) {
   }

   protected <T extends BaseGamer> T joinGamer(User user, Function<DefaultUser, T> function) {
      Player player = user.toPlayer();
      DefaultUser defaultUser = (DefaultUser)user;
      if (defaultUser.isInGame()) {
         user.getGamer().leave();
      }

      DefaultEngine defaultEngine = defaultUser.getEngine();
      defaultUser.saveSnapshot();
      Players.reset(defaultEngine.getPlatform(), player);
      defaultEngine.getPlatform().setWaypointReceiveRange(player, 0.0);
      BaseGamer baseGamer = (BaseGamer)function.apply(defaultUser);
      baseGamer.applyScoreboard(this.getGame().getScoreboard());
      if (this.getGame().getSettings().isTabPrivate()) {
         PlayerVisibility.syncVisibility(defaultEngine.getPlugin(), player, this.getGame().getGamers(), defaultEngine.getUsers());
         if (baseGamer.isSpectator()) {
            PlayerVisibility.hideFromRegistry(defaultEngine.getPlugin(), player, this.getGame().getGamers());
         }
      }

      SessionRequest sessionRequest = (SessionRequest)this.getGame().getEngine().getGameManagerRegistry().getMap().remove(baseGamer.getUUID());
      if (sessionRequest != null) {
         baseGamer.setParty(sessionRequest.getParty());
      }

      defaultUser.setGamer(baseGamer);
      Bukkit.getPluginManager().callEvent(new GameJoinEvent(defaultUser.getGamer()));
      Party party = baseGamer.getParty();
      if (party != null && defaultUser.getUUID().equals(party.getLeader())) {
         for (UUID uuid : party.getMembers()) {
            DefaultUser defaultUser2 = (DefaultUser)defaultEngine.getUsers().a(uuid);
            if (defaultUser2 != null) {
               if (defaultUser2.isInGame()) {
                  if (defaultUser2.getGame() == this.getGame()) {
                     defaultEngine.getGameManagerRegistry().getMap().remove(defaultUser2.getUUID());
                  } else {
                     defaultUser2.getGamer().leave();
                  }
               }

               if (this.canPlay(defaultUser2).successful()) {
                  this.addPlayer(defaultUser2);
               }
            }
         }
      }

      return (T)baseGamer;
   }

   public Result canSpectate(UUID uuid) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canSpectate(User user) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addSpectator(User user) {
   }

   public Result canRejoin(UUID uuid) {
      return Result.NOT_IMPLEMENTED;
   }

   public Result canRejoin(User user) {
      return Result.NOT_IMPLEMENTED;
   }

   public void addRejoin(User user) {
   }

   public String getVariable(String text) {
      return switch (text) {
         case "id" -> this.getId();
         case "display_name" -> this.getGame().getMessages().getDisplayName();
         default -> this.defaultSessionStatus.getVariable(text);
      };
   }
}
