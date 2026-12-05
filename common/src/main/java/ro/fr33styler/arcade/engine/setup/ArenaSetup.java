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
   private final String title;
   protected SetupStep setupStep;
   private int cancelCountdown;
   private ItemStack[] savedInventoryContents;
   private ItemStack savedOffHandItem;
   private final PlayerHotbar hotbar;
   private final Deque<SetupStep> redoStack = new ArrayDeque<>();
   private final Deque<SetupStep> undoStack = new ArrayDeque<>();

   protected ArenaSetup(DefaultUser user2, String text) {
      this.user = user2;
      this.title = text;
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

   public void advanceStep(SetupStep setupStep2) {
      if (setupStep2 == null) {
         this.finish();
      } else {
         this.clearRedoHistory();
         this.undoStack.addLast(this.setupStep);
         this.setupStep = setupStep2;
         this.refreshStep();
      }
   }

   public void start() {
      Player player = this.user.toPlayer();
      this.savedInventoryContents = player.getInventory().getContents();
      this.savedOffHandItem = VersionAdapters.get().getOffHandItem(this.user.getEngine().getPlatform(), player);
      player.getInventory().clear();
      this.refreshStep();
   }

   public void refreshStep() {
      this.rebuildHotbar(this.hotbar);
      this.sendPanel((Runnable)this.setupStep::sendInstructions);
   }

   public void finish() {
      this.sendPanel((Runnable)() -> this.user.sendMessage("§cThe setup has been finalized!"));
      this.cleanup();
   }

   public int getCancelCountdown() {
      return this.cancelCountdown;
   }

   public void setCancelCountdown(int index) {
      this.cancelCountdown = index;
   }

   public void cleanup() {
      this.user.toPlayer().getInventory().setContents(this.savedInventoryContents);
      VersionAdapters.get().setOffHandItem(this.user.getEngine().getPlatform(), this.user.toPlayer(), this.savedOffHandItem);
      this.user.setArenaSetup((ro.fr33styler.arcade.engine.setup.ArenaSetup)null);
      if (!VersionAdapters.get().isLatestVariant()) {
         this.user.toPlayer().updateInventory();
      }
   }

   public void handleSelection(Block block, Player player, Action action) {
      if (block == null) {
         block = player.getLocation().getBlock();
      }

      int index = block.getX();
      int index2 = block.getY();
      int index3 = block.getZ();
      if (EngineUtils.isLeftClick(action)) {
         this.user.setSelectionPos1(block);
         player.sendMessage("§eFirst position set. §8(§b" + index + ", " + index2 + ", " + index3 + "§8)");
      } else if (EngineUtils.isRightClick(action)) {
         this.user.setSelectionPos2(block);
         player.sendMessage("§eSecond position set. §8(§b" + index + ", " + index2 + ", " + index3 + "§8)");
      }
   }

   private void rebuildHotbar(PlayerHotbar playerHotbar) {
      playerHotbar.clear();
      this.applyClickStepItems();
      this.addCenterTool();
      this.addPreviousStepButton();
      this.addNextStepButton();
      this.addCancelButton();
   }

   private void clearRedoHistory() {
      while (!this.redoStack.isEmpty() && this.redoStack.removeLast() instanceof RepeatableSetupStep var1) {
         var1.onUndo();
      }
   }

   private void applyClickStepItems() {
      if (this.setupStep instanceof ClickSetupStep var1) {
         var1.configureHotbar();
      }
   }

   private void undoStepIfRepeatable(SetupStep setupStep2) {
      if (setupStep2 instanceof RepeatableSetupStep var2) {
         var2.onUndo();
         this.clearRedoHistory();
      }
   }

   public void sendPanel(Runnable runnable) {
      Player player = this.user.toPlayer();
      Players.clearChat(player);
      player.sendMessage("§a" + Strings.SEPARATOR_LINE);
      player.sendMessage("      §b§l" + this.title);
      player.sendMessage("");
      runnable.run();
      player.sendMessage("§a" + Strings.SEPARATOR_LINE);
      VersionAdapters.get().playSound(player, ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
   }

   private void addCenterTool() {
      this.hotbar.setSlot(4, () -> {
         Player player = this.user.toPlayer();
         Location location = player.getLocation();
         location.setYaw(EngineUtils.snapYaw(location.getYaw()));
         location.setPitch(0.0F);
         player.teleport(location);
      }, new ItemBuilder(ArcadeMaterial.BLUE_DYE).setDisplayName("§9§lCenter position!").build());
   }

   private void addPreviousStepButton() {
      if (!this.undoStack.isEmpty()) {
         this.hotbar.setSlot(6, () -> {
            this.redoStack.addLast(this.setupStep);
            this.setupStep = this.undoStack.removeLast();
            this.undoStepIfRepeatable(this.setupStep);
            this.refreshStep();
         }, new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setArrowSkullTexture(this.user.getEngine().getPlatform(), false).setDisplayName("§e§l⇦ Previous step").build());
      }
   }

   private void addNextStepButton() {
      if (!this.redoStack.isEmpty()) {
         this.hotbar.setSlot(7, () -> {
            this.undoStack.addLast(this.setupStep);
            this.setupStep = this.redoStack.removeLast();
            this.refreshStep();
         }, new ItemBuilder(ArcadeMaterial.PLAYER_HEAD).setArrowSkullTexture(this.user.getEngine().getPlatform(), true).setDisplayName("§e§lNext step ⇨").build());
      }
   }

   private void addCancelButton() {
      this.hotbar.setSlot(8, () -> {
         if (this.cancelCountdown > 0) {
            this.cleanup();
            this.user.sendMessage("§cThe setup has been cancelled!");
         } else {
            this.cancelCountdown = 3;
            this.user.sendMessage("§aAre you sure that you want to cancel? Right-click again to confirm!");
         }
      }, new ItemBuilder(ArcadeMaterial.RED_BED).setDisplayName("§c§lCancel setup").build());
   }
}
