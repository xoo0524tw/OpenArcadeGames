package ro.fr33styler.arcade.game.blockparty.session;

import ro.fr33styler.arcade.engine.session.BaseSession;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.player.BlockPartyGamer;

import java.util.Collection;
import java.util.UUID;
import org.bukkit.ChatColor;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.player.User;

public class BlockPartySession extends BaseSession {
   private final BlockPartyGame game;

   public BlockPartySession(BlockPartyGame game2) {
      super(game2);
      this.game = game2;
   }

   public BlockPartyGame getGame() {
      return this.game;
   }

   @Override
   public Result canPlay(UUID uuid, Collection<UUID> collection) {
      return this.game.getFloorPatterns().size() < 5
         ? new Result(false, ChatColor.RED + "You need at least 5 floors! You must add images of " + this.game.getMap().getFloorZone().getSizeX() + "x" + this.game.getMap().getFloorZone().getSizeZ())
         : super.canPlay(uuid, collection);
   }

   @Override
   public void addPlayer(User user) {
      this.joinGamer(user, defaultUser -> {
         BlockPartyGamer blockPartyGamer = new BlockPartyGamer(this.game, defaultUser);
         this.game.getGamers().add(blockPartyGamer);
         blockPartyGamer.sendMessages(this.game.getMessages().getStart());
         blockPartyGamer.teleport(this.game.getMap().getLobby());
         return blockPartyGamer;
      });
   }

   @Override
   public Result canSpectate(UUID uuid) {
      return this.game.getPhase() != this.game.getPhaseLifecycle().getPlaying() ? new Result(false, this.game.getMessages().getJoinIsNotStarted()) : Result.SUCCESSFUL;
   }

   @Override
   public Result canSpectate(User user) {
      if (user.getGamer() instanceof BlockPartyGamer var2) {
         BlockPartyGame blockPartyGame = var2.getGame();
         if (blockPartyGame.getPhase() != blockPartyGame.getPhaseLifecycle().getEnding() || !var2.isActiveSpectator()) {
            return new Result(false, blockPartyGame.getMessages().getJoinAlreadyInGame());
         }
      }

      return this.canSpectate(user.getUUID());
   }

   @Override
   public void addSpectator(User user) {
      BlockPartyGamer blockPartyGamer = this.joinGamer(user, defaultUser -> {
         BlockPartyGamer blockPartyGamer2 = new BlockPartyGamer(this.game, defaultUser);
         this.game.getGamers().add(blockPartyGamer2);
         blockPartyGamer2.teleport(this.game.getMap().getSpectator());
         blockPartyGamer2.setSpectator(true);
         blockPartyGamer2.getSpectatorOptions().setExternal(true);
         this.game.getSpectatorTeam().addEntry(blockPartyGamer2.getName());
         this.game.getBossBar().addPlayer(blockPartyGamer2.toPlayer());
         return blockPartyGamer2;
      });
      if (blockPartyGamer != null && this.game.getMusic() != null && blockPartyGamer.isMusicEnabled()) {
         this.game.getMusic().addPlayer(blockPartyGamer.toPlayer());
      }
   }
}
