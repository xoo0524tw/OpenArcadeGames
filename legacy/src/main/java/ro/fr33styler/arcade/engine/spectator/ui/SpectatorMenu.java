package ro.fr33styler.arcade.engine.spectator.ui;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;
import ro.fr33styler.arcade.platform.api.ServerPlatform;

import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.text.Context;

public class SpectatorMenu {
   private final AbstractGame a;
   private final List<InventoryMenu> b = new ArrayList<>();
   private static final int[] c = new int[]{1, 2, 3, 4, 5, 6, 7, 10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25};

   public SpectatorMenu(AbstractGame var1) {
      this.a = var1;
   }

   public void a(DefaultUser var1) {
      if (!this.b.isEmpty()) {
         var1.a(this.b.get(0));
      }
   }

   public void a() {
      this.b.clear();
   }

   private Queue<BaseGamer> c() {
      ArrayDeque var1 = new ArrayDeque();

      for (BaseGamer var3 : this.a.getGamers()) {
         if (!var3.g()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private void a(int var1, InventoryMenu var2, InventoryMenu var3) {
      Context var4 = Contexts.a((VariableProvider)var1x -> var1x.equals("page") ? String.valueOf(var1 - 1) : null);
      var2.a(9, var1x -> var1x.a(var3), new ItemBuilder(Material.ARROW, 0).a(this.a.e().v().a(var4)).a());
      Context var5 = Contexts.a((VariableProvider)var1x -> var1x.equals("page") ? String.valueOf(var1) : null);
      var3.a(17, var1x -> var1x.a(var2), new ItemBuilder(Material.ARROW, 0).a(this.a.e().v().a(var5)).a());
   }

   private void a(InventoryMenu var1, HumanEntity var2) {
      BaseGamer var3 = (BaseGamer)this.a.getGamers().a(var2.getUniqueId());
      if (var3 == null) {
         var2.closeInventory();
      } else {
         var3.toUser().a(var1);
      }
   }

   private void a(int var1) {
      if (var1 == 1) {
         this.b.add(new InventoryMenu(this.a.e().t(), 27));
      }

      for (int var2 = this.b.size(); var2 < var1; var2++) {
         int var3 = var2 + 1;
         Context var4 = Contexts.a((VariableProvider)var1x -> var1x.equals("page") ? String.valueOf(var3) : null);
         InventoryMenu var5 = new InventoryMenu(this.a.e().u().a(var4), 27);
         if (!this.b.isEmpty()) {
            this.a(var3, var5, this.b.get(this.b.size() - 1));
         }

         this.b.add(var5);
      }
   }

   private void b(int var1) {
      ArrayList<HumanEntity> var2 = new ArrayList<>();

      while (this.b.size() > var1) {
         var2.addAll(this.b.remove(this.b.size() - 1).a().getViewers());
      }

      InventoryMenu var3 = this.b.get(var1 - 1);
      if (var1 == 1) {
         var3.a(this.a.e().t());
      }

      var3.a(17, null, null);

      for (HumanEntity var5 : var2) {
         this.a(var3, var5);
      }
   }

   private void c(int var1) {
      if (var1 != this.b.size()) {
         if (var1 > this.b.size()) {
            this.a(var1);
         } else {
            this.b(var1);
         }
      }
   }

   public void b() {
      Queue var1 = this.c();
      int var2 = var1.size() > 27 ? IntMath.divide(var1.size(), 21, RoundingMode.CEILING) : 1;
      this.c(var2);

      for (InventoryMenu var4 : this.b) {
         for (int var5 = 0; var5 < (var2 == 1 ? 27 : 21); var5++) {
            int var6 = var2 == 1 ? var5 : c[var5];
            if (!var1.isEmpty()) {
               this.a(var4, var6, (BaseGamer)var1.remove());
            } else {
               var4.a(var6, null, null);
            }
         }
      }
   }

   private void a(InventoryMenu var1, int var2, BaseGamer var3) {
      ItemBuilder var4 = new ItemBuilder(Material.SKULL_ITEM, 3);
      var4.a(this.a.e().w().a(var3));
      var4.a(TextRenderer.a(this.a.e().x(), var3));
      ServerPlatform var5 = this.a.j().k();
      var4.a(var5, var5.c(var3.toPlayer()));
      var1.a(var2, var2x -> {
         Player var3x = var2x.toPlayer();
         var3x.closeInventory();
         BaseGamer var4x = (BaseGamer)this.a.getGamers().c(var3x);
         if (var4x != null) {
            var4x.h().a(var3.toPlayer());
            if (!var3.f()) {
               if (var4x.h().c()) {
                  Player var5x = var3.toPlayer();
                  var3x.teleport(var5x.getLocation());
                  Bukkit.getScheduler().runTask(this.a.j().getPlugin(), () -> {
                     var3x.setGameMode(GameMode.SPECTATOR);
                     var3x.setSpectatorTarget(var5x);
                     var2x.a(this.a.j().k(), this.a.e().B(), this.a.e().C(), var3, 0, 50, 0);
                  });
               } else {
                  var3x.teleport(var3.toPlayer());
               }
            }
         }
      }, var4.a());
   }
}
