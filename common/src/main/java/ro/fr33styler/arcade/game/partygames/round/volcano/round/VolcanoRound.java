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

   public List<Block> getList17() {
      return this.list;
   }

   public Map<Block, Integer> getMap31() {
      return this.map;
   }

   @Override
   public String a() {
      return this.game.getMessages().getVolcanoName();
   }

   @Override
   protected List<Text> e() {
      return this.game.getMessages().getVolcanoSidebar();
   }

   public VolcanoMap b() {
      return this.game.getMap().getPartyGamesVolcano();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
         }

         partyGamesGamer.setGamer(this.c());
         partyGamesGamer.sendMessages(this.game.getMessages().getVolcanoStart(), this.game);
      }

      this.b().getFloorZone().a(block -> {
         if (!block.isEmpty()) {
            this.list.add(block);
            this.map.put(block, -1);
         }
      });
      Collections.shuffle(this.list);
      super.f();
   }

   @Override
   public void g() {
      super.g();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            Block block = partyGamesGamer.toPlayer().getLocation().getBlock().getRelative(BlockFace.DOWN);
            if (this.b().getFloorZone().a(block) && this.list.remove(block)) {
               this.map.put(block, 13);
            }
         }
      }

      if (this.game.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      super.h();
      this.list.clear();
      this.map.clear();
   }

   @Override
   public void a(long longVal) {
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
         this.j();

         for (int index2 = 0; index2 < Math.min(this.list.size(), this.game.getSettings().getVolcanoBlocksPerSecond()); index2++) {
            this.map.put(this.list.remove(0), 13);
         }
      }

      super.a(longVal);
   }

   @Override
   public String getVariable(String text) {
      return text.equals("blocks") ? String.valueOf(this.list.size()) : super.getVariable(text);
   }
}
