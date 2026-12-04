package ro.fr33styler.arcade.engine.setup;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.ui.hotbar.PlayerHotbar;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.platform.legacy.sound.LegacySounds;
import ro.fr33styler.arcade.platform.version.ServerVersion;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayDeque;
import java.util.Deque;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;

public class ArenaSetup {
   private static final SkinTexture c = new SkinTexture(
      "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmQ2OWUwNmU1ZGFkZmQ4NGU1ZjNkMWMyMTA2M2YyNTUzYjJmYTk0NWVlMWQ0ZDcxNTJmZGM1NDI1YmMxMmE5In19fQ=="
   );
   private static final SkinTexture d = new SkinTexture(
      "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTliZjMyOTJlMTI2YTEwNWI1NGViYTcxM2FhMWIxNTJkNTQxYTFkODkzODgyOWM1NjM2NGQxNzhlZDIyYmYifX19"
   );
   protected final DefaultUser a;
   private final String e;
   protected SetupStep b;
   private int f;
   private ItemStack[] g;
   private ItemStack h;
   private final PlayerHotbar i;
   private final Deque<SetupStep> j = new ArrayDeque<>();
   private final Deque<SetupStep> k = new ArrayDeque<>();

   protected ArenaSetup(DefaultUser var1, String var2) {
      this.a = var1;
      this.e = var2;
      this.i = new PlayerHotbar(var1.toPlayer());
   }

   public DefaultUser a() {
      return this.a;
   }

   public PlayerHotbar b() {
      return this.i;
   }

   public SetupStep c() {
      return this.b;
   }

   public void a(SetupStep var1) {
      if (var1 == null) {
         this.f();
      } else {
         this.i();
         this.k.addLast(this.b);
         this.b = var1;
         this.e();
      }
   }

   public void d() {
      Player var1 = this.a.toPlayer();
      this.g = var1.getInventory().getContents();
      this.h = this.a.getEngine().k().e(var1);
      var1.getInventory().clear();
      this.e();
   }

   public void e() {
      this.a(this.i);
      this.a((Runnable)this.b::c);
   }

   public void f() {
      this.a((Runnable)() -> this.a.sendMessage("§cThe setup has been finalized!"));
      this.h();
   }

   public int g() {
      return this.f;
   }

   public void a(int var1) {
      this.f = var1;
   }

   public void h() {
      this.a.toPlayer().getInventory().setContents(this.g);
      this.a.getEngine().k().b(this.a().toPlayer(), this.h);
      this.a.a((ro.fr33styler.arcade.engine.setup.ArenaSetup)null);
      this.a.toPlayer().updateInventory();
   }

   public void a(Block var1, Player var2, Action var3) {
      if (var1 == null) {
         var1 = var2.getLocation().getBlock();
      }

      int var4 = var1.getX();
      int var5 = var1.getY();
      int var6 = var1.getZ();
      if (EngineUtils.a(var3)) {
         this.a.a(var1);
         var2.sendMessage("§eFirst position set. §8(§b" + var4 + ", " + var5 + ", " + var6 + "§8)");
      } else if (EngineUtils.b(var3)) {
         this.a.b(var1);
         var2.sendMessage("§eSecond position set. §8(§b" + var4 + ", " + var5 + ", " + var6 + "§8)");
      }
   }

   private void a(PlayerHotbar var1) {
      var1.a();
      this.j();
      this.k();
      this.l();
      this.m();
      this.n();
   }

   private void i() {
      while (!this.j.isEmpty() && this.j.removeLast() instanceof RepeatableSetupStep var1) {
         var1.b();
      }
   }

   private void j() {
      if (this.b instanceof ClickSetupStep var1) {
         var1.a();
      }
   }

   private void b(SetupStep var1) {
      if (var1 instanceof RepeatableSetupStep var2) {
         var2.b();
         this.i();
      }
   }

   public void a(Runnable var1) {
      Player var2 = this.a.toPlayer();
      Players.a(var2);
      var2.sendMessage("§a" + Strings.a);
      var2.sendMessage("      §b§l" + this.e);
      var2.sendMessage("");
      var1.run();
      var2.sendMessage("§a" + Strings.a);
      var2.playSound(var2.getLocation(), LegacySounds.C, 1.0F, 1.0F);
   }

   private void k() {
      this.i.a(4, () -> {
         Player var1 = this.a.toPlayer();
         Location var2 = var1.getLocation();
         var2.setYaw(EngineUtils.a(var2.getYaw()));
         var2.setPitch(0.0F);
         var1.teleport(var2);
      }, new ItemBuilder(Material.INK_SACK, 4).a("§9§lCenter position!").a());
   }

   private void l() {
      if (!this.k.isEmpty()) {
         this.i.a(6, () -> {
            this.j.addLast(this.b);
            this.b = this.k.removeLast();
            this.b(this.b);
            this.e();
         }, new ItemBuilder(Material.SKULL_ITEM, 3).a(this.a.getEngine().k(), c).a("§e§l⇦ Previous step").a());
      }
   }

   private void m() {
      if (!this.j.isEmpty()) {
         this.i.a(7, () -> {
            this.k.addLast(this.b);
            this.b = this.j.removeLast();
            this.e();
         }, new ItemBuilder(Material.SKULL_ITEM, 3).a(this.a.getEngine().k(), d).a("§e§lNext step ⇨").a());
      }
   }

   private void n() {
      this.i.a(8, () -> {
         if (this.f > 0) {
            this.h();
            this.a.sendMessage("§cThe setup has been cancelled!");
         } else {
            this.f = 3;
            this.a.sendMessage("§aAre you sure that you want to cancel? Right-click again to confirm!");
         }
      }, new ItemBuilder(Material.BED, ServerVersion.b == 8 ? 0 : 14).a("§c§lCancel setup").a());
   }
}
