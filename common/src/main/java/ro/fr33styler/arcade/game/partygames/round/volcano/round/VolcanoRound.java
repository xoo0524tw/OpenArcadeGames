package ro.fr33styler.arcade.game.partygames.round.volcano.round;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.volcano.map.VolcanoMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import ro.fr33styler.arcade.platform.compat.ArcadeColor;
import ro.fr33styler.arcade.platform.compat.ColoredBlockType;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class VolcanoRound extends PartyRound {
   private final List<Block> list = new ArrayList<>();
   private final Map<Block, Integer> map = new HashMap<>();

   public VolcanoRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public List<Block> getIntactFloorBlocks() {
      return this.list;
   }

   public Map<Block, Integer> getFallingFloorBlocks() {
      return this.map;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getVolcanoName();
   }

   @Override
   protected List<Text> getSidebarLines() {
      return this.game.getMessages().getVolcanoSidebar();
   }

   public VolcanoMap getRoundMap() {
      return this.game.getMap().getPartyGamesVolcano();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PartyRoundGamer();
   }

   @Override
   public void prepareRound() {
      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getVolcanoStart(), this.game);
      }

      this.getRoundMap().getFloorZone().forEachBlock(block -> {
         if (!block.isEmpty()) {
            this.list.add(block);
            this.map.put(block, -1);
         }
      });
      Collections.shuffle(this.list);
      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.isSpectator()) {
            Block block = partyGamesGamer.toPlayer().getLocation().getBlock().getRelative(BlockFace.DOWN);
            if (this.getRoundMap().getFloorZone().contains(block) && this.list.remove(block)) {
               this.map.put(block, 13);
            }
         }
      }

      if (this.game.getGamers().getAliveCount() <= 1) {
         this.finishRound();
      }
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.list.clear();
      this.map.clear();
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 10L == 0L) {
         Iterator iterator = this.map.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry = (Entry)iterator.next();
            Block block = (Block)entry.getKey();
            int index = (Integer)entry.getValue();
            if (index > 0) {
               if (index == 12) {
                  this.game.getRollbackQueue().add(block.getState());
                  VersionAdapters.get().setColoredBlock(this.game.getEngine().getPlatform(), block, ColoredBlockType.WOOL, ArcadeColor.YELLOW);
               }

               if (index == 8) {
                  VersionAdapters.get().setColoredBlock(this.game.getEngine().getPlatform(), block, ColoredBlockType.WOOL, ArcadeColor.ORANGE);
               }

               if (index == 4) {
                  VersionAdapters.get().setColoredBlock(this.game.getEngine().getPlatform(), block, ColoredBlockType.WOOL, ArcadeColor.RED);
               }

               entry.setValue(index - 1);
            } else if (index == 0) {
               block.setType(Material.AIR);
               iterator.remove();
            }
         }
      }

      if (longVal % 20L == 0L) {
         this.sortStandings();

         for (int index2 = 0; index2 < Math.min(this.list.size(), this.game.getSettings().getVolcanoBlocksPerSecond()); index2++) {
            this.map.put(this.list.remove(0), 13);
         }
      }

      super.onTick(longVal);
   }

   @Override
   public String getVariable(String text) {
      return text.equals("blocks") ? String.valueOf(this.list.size()) : super.getVariable(text);
   }
}
