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
   private int d;
   private BlockDistanceIndex blockDistanceIndex;

   public FrozenFloorRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String a() {
      return this.game.getMessages().getFrozenFloorName();
   }

   public FrozenFloorMap b() {
      return this.game.getMap().getPartyGamesFrozenFloor();
   }

   @Override
   public PartyRoundGamer c() {
      return new FrozenFloorGamer();
   }

   @Override
   protected List<Text> e() {
      return this.game.getMessages().getFrozenFloorSidebar();
   }

   @Override
   public void f() {
      this.d = this.game.getSettings().getFrozenFloorPlayTime();
      this.game.setGameEnding(true);
      int index = 0;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.toPlayer().setWalkSpeed(0.0F);
            partyGamesGamer.a((Location)this.b().getSpawns().get(index++ % this.b().getSpawns().size()));
         }

         partyGamesGamer.setGamer(this.c());
         partyGamesGamer.sendMessages(this.game.getMessages().getFrozenFloorStart(), this.game);
      }

      this.blockDistanceIndex = new BlockDistanceIndex(this.b().getSpectator());
      this.b().getFloorZone().a(block -> {
         if (!block.isEmpty()) {
            this.blockDistanceIndex.a(block);
         }
      });
      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.setGameEnding(false);
      this.game.getBlockedActions().remove(GameAction.ATTACK);
      this.game.getBlockedActions().remove(GameAction.DAMAGE);
      this.game.getBlockedActions().remove(GameAction.INTERACT);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            Player player = partyGamesGamer.toPlayer();
            player.setWalkSpeed(0.2F);

            for (int index = 0; index < 9; index++) {
               player.getInventory().setItem(index, VersionAdapters.get().createItemStack(ArcadeMaterial.SNOWBALL, 16));
            }
         }
      }

      if (this.game.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      this.blockDistanceIndex = null;
      this.game.getBlockedActions().add(GameAction.ATTACK);
      this.game.getBlockedActions().add(GameAction.DAMAGE);
      this.game.getBlockedActions().add(GameAction.INTERACT);
      super.h();
   }

   @Override
   public String getVariable(String text) {
      if (this.game.isRoundEnding() && text.equals("countdown")) {
         return String.valueOf(this.d);
      } else {
         return text.equals("alive") ? String.valueOf(this.game.getGamers().a()) : super.getVariable(text);
      }
   }

   @Override
   public void a(long longVal) {
      if (longVal % 5L == 0L) {
         int index = this.blockDistanceIndex.b() / ((this.d + 1) * 4);
         if (this.d == 0) {
            index = this.blockDistanceIndex.b();
         }

         while (this.blockDistanceIndex.b() > 0 && index >= 1) {
            for (Block block : this.blockDistanceIndex.c()) {
               this.game.getRollbackQueue().add(block.getState());
               block.setType(Material.AIR);
            }

            index--;
         }
      }

      if (longVal % 20L == 0L && this.d > 0) {
         this.d--;
      }

      super.a(longVal);
   }
}
