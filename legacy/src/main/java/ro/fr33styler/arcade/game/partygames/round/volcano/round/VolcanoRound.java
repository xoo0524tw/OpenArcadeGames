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

public class VolcanoRound extends PartyRound {
   private final List<Block> d = new ArrayList<>();
   private final Map<Block, Integer> e = new HashMap<>();

   public VolcanoRound(PartyGamesGame var1) {
      super(var1);
   }

   public List<Block> k() {
      return this.d;
   }

   public Map<Block, Integer> l() {
      return this.e;
   }

   @Override
   public String a() {
      return this.c.e().aG();
   }

   @Override
   protected List<Text> e() {
      return this.c.e().br();
   }

   public VolcanoMap b() {
      return this.c.getMap().s();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (var2.f()) {
            var2.a(this.b().b());
         } else {
            var2.a(this.b().d());
         }

         var2.a(this.c());
         var2.b(this.c.e().bn(), this.c);
      }

      this.b().e().a(var1 -> {
         if (!var1.isEmpty()) {
            this.d.add(var1);
            this.e.put(var1, -1);
         }
      });
      Collections.shuffle(this.d);
      super.f();
   }

   @Override
   public void g() {
      super.g();

      for (PartyGamesGamer var2 : this.c.getGamers()) {
         if (!var2.f()) {
            Block var3 = var2.toPlayer().getLocation().getBlock().getRelative(BlockFace.DOWN);
            if (this.b().e().a(var3) && this.d.remove(var3)) {
               this.e.put(var3, 13);
            }
         }
      }

      if (this.c.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      super.h();
      this.d.clear();
      this.e.clear();
   }

   @Override
   public void a(long var1) {
      if (var1 % 10L == 0L) {
         Iterator var3 = this.e.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            Block var5 = (Block)var4.getKey();
            int var6 = (Integer)var4.getValue();
            if (var6 > 0) {
               if (var6 == 12) {
                  this.c.b().add(var5.getState());
                  var5.setType(Material.WOOL);
                  var5.setData((byte)4);
               }

               if (var6 == 8) {
                  var5.setType(Material.WOOL);
                  var5.setData((byte)1);
               }

               if (var6 == 4) {
                  var5.setType(Material.WOOL);
                  var5.setData((byte)14);
               }

               var4.setValue(var6 - 1);
            } else if (var6 == 0) {
               var5.setType(Material.AIR);
               var3.remove();
            }
         }
      }

      if (var1 % 20L == 0L) {
         this.j();

         for (int var7 = 0; var7 < Math.min(this.d.size(), this.c.AAsBlockPartySettings().t()); var7++) {
            this.e.put(this.d.remove(0), 13);
         }
      }

      super.a(var1);
   }

   @Override
   public String getVariable(String var1) {
      return var1.equals("blocks") ? String.valueOf(this.d.size()) : super.getVariable(var1);
   }
}
