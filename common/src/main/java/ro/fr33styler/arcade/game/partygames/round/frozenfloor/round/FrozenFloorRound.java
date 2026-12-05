package ro.fr33styler.arcade.game.partygames.round.frozenfloor.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.world.block.index.BlockDistanceIndex;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.map.FrozenFloorMap;
import ro.fr33styler.arcade.game.partygames.round.frozenfloor.player.FrozenFloorGamer;

import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class FrozenFloorRound extends PartyRound {
   private int remainingSeconds;
   private BlockDistanceIndex blockDistanceIndex;

   public FrozenFloorRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getFrozenFloorName();
   }

   public FrozenFloorMap getRoundMap() {
      return this.game.getMap().getPartyGamesFrozenFloor();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new FrozenFloorGamer();
   }

   @Override
   protected List<Text> getSidebarLines() {
      return this.game.getMessages().getFrozenFloorSidebar();
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getFrozenFloorPlayTime();
      this.game.setGameEnding(true);
      int index = 0;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.toPlayer().setWalkSpeed(0.0F);
            partyGamesGamer.teleport((Location)this.getRoundMap().getSpawns().get(index++ % this.getRoundMap().getSpawns().size()));
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getFrozenFloorStart(), this.game);
      }

      this.blockDistanceIndex = new BlockDistanceIndex(this.getRoundMap().getSpectator());
      this.getRoundMap().getFloorZone().forEachBlock(block -> {
         if (!block.isEmpty()) {
            this.blockDistanceIndex.add(block);
         }
      });
      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.setGameEnding(false);
      this.game.getBlockedActions().remove(GameAction.ATTACK);
      this.game.getBlockedActions().remove(GameAction.DAMAGE);
      this.game.getBlockedActions().remove(GameAction.INTERACT);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            Player player = partyGamesGamer.toPlayer();
            player.setWalkSpeed(0.2F);

            for (int index = 0; index < 9; index++) {
               player.getInventory().setItem(index, VersionAdapters.get().createItemStack(ArcadeMaterial.SNOWBALL, 16));
            }
         }
      }

      if (this.game.getGamers().getAliveCount() <= 1) {
         this.finishRound();
      }
   }

   @Override
   public void finishRound() {
      this.blockDistanceIndex = null;
      this.game.getBlockedActions().add(GameAction.ATTACK);
      this.game.getBlockedActions().add(GameAction.DAMAGE);
      this.game.getBlockedActions().add(GameAction.INTERACT);
      super.finishRound();
   }

   @Override
   public String getVariable(String text) {
      if (this.game.isRoundEnding() && text.equals("countdown")) {
         return String.valueOf(this.remainingSeconds);
      } else {
         return text.equals("alive") ? String.valueOf(this.game.getGamers().getAliveCount()) : super.getVariable(text);
      }
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 5L == 0L) {
         int index = this.blockDistanceIndex.size() / ((this.remainingSeconds + 1) * 4);
         if (this.remainingSeconds == 0) {
            index = this.blockDistanceIndex.size();
         }

         while (this.blockDistanceIndex.size() > 0 && index >= 1) {
            for (Block block : this.blockDistanceIndex.pollFarthest()) {
               this.game.getRollbackQueue().add(block.getState());
               block.setType(Material.AIR);
            }

            index--;
         }
      }

      if (longVal % 20L == 0L && this.remainingSeconds > 0) {
         this.remainingSeconds--;
      }

      super.onTick(longVal);
   }
}
