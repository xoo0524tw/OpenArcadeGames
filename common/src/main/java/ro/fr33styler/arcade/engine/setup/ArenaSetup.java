package ro.fr33styler.arcade.engine.setup;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.engine.ui.hotbar.PlayerHotbar;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayDeque;
import java.util.Deque;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class ArenaSetup {
   protected final DefaultUser user;
   private final String e;
   protected SetupStep setupStep;
   private int f;
   private ItemStack[] g;
   private ItemStack h;
   private final PlayerHotbar hotbar;
   private final Deque<SetupStep> j = new ArrayDeque<>();
   private final Deque<SetupStep> k = new ArrayDeque<>();

   protected ArenaSetup(DefaultUser user2, String text) {
      this.user = user2;
      this.e = text;
      this.hotbar = new PlayerHotbar(user2.toPlayer());
   }

   public DefaultUser getUser() {
      return this.user;
   }

   public PlayerHotbar getHotbar() {
      return this.hotbar;
   }

   public SetupStep getSetupStep() {
      return this.setupStep;
   }

   public void a(SetupStep setupStep2) {
      if (setupStep2 == null) {
         this.f();
      } else {
         this.i();
         this.k.addLast(this.setupStep);
         this.setupStep = setupStep2;
         this.e();
      }
   }

   public void d() {
      Player player = this.user.toPlayer();
      this.g = player.getInventory().getContents();
      this.h = VersionAdapters.get().getOffHandItem(this.user.getEngine().getPlatform(), player);
      player.getInventory().clear();
      this.e();
   }

   public void e() {
      this.a(this.hotbar);
      this.a((Runnable)this.setupStep::c);
   }

   public void f() {
      this.a((Runnable)() -> this.user.sendMessage("§cThe setup has been finalized!"));
      this.h();
   }

   public int g() {
      return this.f;
   }

   public void a(int index) {
      this.f = index;
   }

   public void h() {
      this.user.toPlayer().getInventory().setContents(this.g);
      VersionAdapters.get().setOffHandItem(this.user.getEngine().getPlatform(), this.user.toPlayer(), this.h);
      this.user.a((ro.fr33styler.arcade.engine.setup.ArenaSetup)null);
      if (!VersionAdapters.get().isLatestVariant()) {
         this.user.toPlayer().updateInventory();
      }
   }

   public void a(Block block, Player player, Action action) {
      if (block == null) {
         block = player.getLocation().getBlock();
      }

      int index = block.getX();
      int index2 = block.getY();
      int index3 = block.getZ();
      if (EngineUtils.a(action)) {
         this.user.a(block);
         player.sendMessage("§eFirst position set. §8(§b" + index + ", " + index2 + ", " + index3 + "§8)");
      } else if (EngineUtils.b(action)) {
         this.user.b(block);
         player.sendMessage("§eSecond position set. §8(§b" + index + ", " + index2 + ", " + index3 + "§8)");
      }
   }

   private void a(PlayerHotbar playerHotbar) {
      playerHotbar.a();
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
      if (this.setupStep instanceof ClickSetupStep var1) {
         var1.a();
      }
   }

   private void b(SetupStep setupStep2) {
      if (setupStep2 instanceof RepeatableSetupStep var2) {
         var2.b();
         this.i();
      }
   }

   public void a(Runnable runnable) {
      Player player = this.user.toPlayer();
      Players.a(player);
      player.sendMessage("§a" + Strings.a);
      player.sendMessage("      §b§l" + this.e);
      player.sendMessage("");
      runnable.run();
      player.sendMessage("§a" + Strings.a);
      VersionAdapters.get().playSound(player, ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
   }

   private void k() {
      this.hotbar.a(4, () -> {
         Player player = this.user.toPlayer();
         Location location = player.getLocation();
         location.setYaw(EngineUtils.a(location.getYaw()));
         location.setPitch(0.0F);
         player.teleport(location);
      }, new ItemBuilder(ArcadeMaterial.BLUE_DYE).setDisplayName("§9§lCenter position!").build());
   }

   private void l() {
      if (!this.k.isEmpty()) {
         this.hotbar.a(6, () -> {
            this.j.addLast(this.setupStep);
            this.setupStep = this.k.removeLast();
            this.b(this.setupStep);
            this.e();
         }, new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setArrowSkullTexture(this.user.getEngine().getPlatform(), false).setDisplayName("§e§l⇦ Previous step").build());
      }
   }

   private void m() {
      if (!this.j.isEmpty()) {
         this.hotbar.a(7, () -> {
            this.k.addLast(this.setupStep);
            this.setupStep = this.j.removeLast();
            this.e();
         }, new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setArrowSkullTexture(this.user.getEngine().getPlatform(), true).setDisplayName("§e§lNext step ⇨").build());
      }
   }

   private void n() {
      this.hotbar.a(8, () -> {
         if (this.f > 0) {
            this.h();
            this.user.sendMessage("§cThe setup has been cancelled!");
         } else {
            this.f = 3;
            this.user.sendMessage("§aAre you sure that you want to cancel? Right-click again to confirm!");
         }
      }, new ItemBuilder(ArcadeMaterial.RED_BED).setDisplayName("§c§lCancel setup").build());
   }
}
