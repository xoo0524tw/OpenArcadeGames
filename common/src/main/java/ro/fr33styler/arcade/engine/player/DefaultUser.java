package ro.fr33styler.arcade.engine.player;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.leaderboard.config.LeaderboardToggleSettings;
import ro.fr33styler.arcade.engine.leaderboard.display.LeaderboardDisplay;
import ro.fr33styler.arcade.engine.leaderboard.display.LeaderboardToggleDisplay;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardGroup;
import ro.fr33styler.arcade.engine.leaderboard.model.LeaderboardToggle;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.state.PlayerSnapshot;
import ro.fr33styler.arcade.engine.session.search.DefaultSessionSearcher;
import ro.fr33styler.arcade.engine.setup.ArenaSetup;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.ui.menu.InventoryMenu;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;

import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.Game;
import ro.fr33styler.arcade.api.engine.game.gamer.Gamer;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.api.engine.player.User;
import ro.fr33styler.arcade.api.engine.text.Context;

public class DefaultUser extends PlayerHandle implements User {
   private Gamer gamer;
   private ArenaSetup arenaSetup;
   private InventoryMenu menu;
   private InventoryMenu openMenu;
   private PlayerSnapshot snapshot;
   private Block selectionPos1;
   private Block selectionPos2;
   private long lastInteractionTime = System.currentTimeMillis();
   private final ViewerManager viewers = new DefaultViewerManager();
   private final List<LeaderboardToggleDisplay> leaderboardToggles = new ArrayList<>();
   private final List<LeaderboardDisplay> leaderboardDisplays = new ArrayList<>();
   private final DefaultEngine engine;

   DefaultUser(DefaultEngine engine2, Player player) {
      super(player);
      this.engine = engine2;
   }

   public DefaultEngine getEngine() {
      return this.engine;
   }

   public boolean isInGame() {
      return this.gamer != null;
   }

   public Game getGame() {
      return this.gamer == null ? null : this.gamer.getGame();
   }

   public Gamer getGamer() {
      return this.gamer;
   }

   public void setGamer(Gamer gamer2) {
      this.gamer = gamer2;
   }

   public boolean hasOpenMenu() {
      return this.openMenu != null;
   }

   public InventoryMenu getOpenMenu() {
      return this.openMenu;
   }

   public void openMenu(InventoryMenu menu32) {
      this.player.openInventory(menu32.getInventory());
      this.openMenu = menu32;
   }

   public void closeMenu() {
      this.openMenu = null;
      this.player.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
   }

   public InventoryMenu getMenu() {
      return this.menu;
   }

   public void setMenu(InventoryMenu menu2) {
      this.menu = menu2;
   }

   public long getLastInteractionTime() {
      return this.lastInteractionTime;
   }

   public void setLastInteractionTime(long longVal) {
      this.lastInteractionTime = longVal;
   }

   public Party getParty() {
      return this.engine.getPartyManager().getParty(this.player.getUniqueId());
   }

   public void sendActionBar(String text) {
      super.sendActionBar(this.engine.getPlatform(), text);
   }

   public void sendActionBar(ro.fr33styler.arcade.engine.text.Text text, Context context) {
      super.sendActionBar(this.engine.getPlatform(), text, context);
   }

   public void sendHeaderAndFooter(String text, String text2) {
      super.sendHeaderAndFooter(this.engine.getPlatform(), text, text2);
   }

   public void sendTitle(String text, String text2, int index, int index2, int index3) {
      super.sendTitle(this.engine.getPlatform(), text, text2, index, index2, index3);
   }

   public void sendTitle(ro.fr33styler.arcade.engine.text.Text text, ro.fr33styler.arcade.engine.text.Text text2, Context context, int index, int index2, int index3) {
      super.sendTitle(this.engine.getPlatform(), text, text2, context, index, index2, index3);
   }

   public boolean isInSetup() {
      return this.arenaSetup != null;
   }

   public ArenaSetup getArenaSetup() {
      return this.arenaSetup;
   }

   public void setArenaSetup(ArenaSetup arenaSetup2) {
      this.arenaSetup = arenaSetup2;
      if (arenaSetup2 != null) {
         arenaSetup2.start();
      }
   }

   public void saveSnapshot() {
      this.snapshot = Players.createSnapshot(this.engine.getPlatform(), this.player, this.engine.getDatabaseManager().getLobby());
   }

   public void restoreSnapshot() {
      if (this.snapshot != null) {
         if (this.engine.getSettings().isRestoreInventory()) {
            this.snapshot.restore(this.engine.getPlatform(), this.player);
         } else {
            this.player.teleport(this.snapshot.getLocation());
            this.player.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
         }

         this.snapshot = null;
      }
   }

   public Block getSelectionPos1() {
      return this.selectionPos1;
   }

   public void setSelectionPos1(Block block) {
      this.selectionPos1 = block;
   }

   public Block getSelectionPos2() {
      return this.selectionPos2;
   }

   public void setSelectionPos2(Block block) {
      this.selectionPos2 = block;
   }

   public ViewerManager getViewers() {
      return this.viewers;
   }

   public void quickJoin(DefaultSessionSearcher defaultSessionSearcher) {
      this.quickJoin(defaultSessionSearcher, session -> session.canPlay(this).successful());
   }

   public void quickJoin(DefaultSessionSearcher defaultSessionSearcher, Predicate<Session> predicate) {
      Party party = this.getParty();
      if (party != null && !this.player.getUniqueId().equals(party.getLeader())) {
         this.sendMessage(this.engine.getMessages().getPartyOnlyLeader());
      } else {
         Session session = defaultSessionSearcher.get(predicate);
         if (session == null) {
            this.sendMessage(this.engine.getMessages().getQuickjoinNotFound());
         } else {
            session.addPlayer(this);
         }
      }
   }

   public void addLeaderboardDisplay(LeaderboardGroup leaderboardGroup) {
      LeaderboardDisplay leaderboardDisplay = new LeaderboardDisplay(this.player, leaderboardGroup);
      this.viewers.register(leaderboardDisplay);
      this.leaderboardDisplays.add(leaderboardDisplay);
   }

   public void removeLeaderboardDisplay(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardDisplay leaderboardDisplay : this.leaderboardDisplays) {
         if (leaderboardDisplay.getLeaderboardGroup() == leaderboardGroup) {
            this.viewers.unregister(leaderboardDisplay);
            this.leaderboardDisplays.remove(leaderboardDisplay);
            return;
         }
      }
   }

   public void interactLeaderboard(int index) {
      for (LeaderboardDisplay leaderboardDisplay : this.leaderboardDisplays) {
         if (leaderboardDisplay.hasEntityId(index)) {
            leaderboardDisplay.setLeaderboardPeriod(leaderboardDisplay.getLeaderboardPeriod().next());
            leaderboardDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
            this.sendLeaderboardPosition(leaderboardDisplay.getLeaderboardPeriod().getDisplayName(this.engine.getMessages()));
            return;
         }
      }
   }

   public void addLeaderboardToggle(LeaderboardToggle leaderboardToggle) {
      LeaderboardToggleDisplay leaderboardToggleDisplay = new LeaderboardToggleDisplay(leaderboardToggle);
      this.viewers.register(leaderboardToggleDisplay);
      this.leaderboardToggles.add(leaderboardToggleDisplay);
      this.refreshToggledLeaderboards(leaderboardToggleDisplay);
   }

   public void removeLeaderboardToggle(LeaderboardToggle leaderboardToggle) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.leaderboardToggles) {
         if (leaderboardToggleDisplay.getLeaderboardToggle() == leaderboardToggle) {
            this.viewers.unregister(leaderboardToggleDisplay);
            this.leaderboardToggles.remove(leaderboardToggleDisplay);
            return;
         }
      }
   }

   public void interactLeaderboardToggle(int index) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.leaderboardToggles) {
         if (leaderboardToggleDisplay.hasEntityId(index)) {
            leaderboardToggleDisplay.setSelectedIndex(leaderboardToggleDisplay.getSelectedIndex() + 1);
            leaderboardToggleDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getToggler());
            this.refreshToggledLeaderboards(leaderboardToggleDisplay);
            this.sendLeaderboardPosition(leaderboardToggleDisplay.getSourceAt(leaderboardToggleDisplay.getSelectedIndex()).getSettings().getMode());
            this.syncMatchingToggles(leaderboardToggleDisplay);
            return;
         }
      }
   }

   private void syncMatchingToggles(LeaderboardToggleDisplay leaderboardToggleDisplay) {
      Set set = leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds();

      for (LeaderboardToggleDisplay leaderboardToggleDisplay2 : this.leaderboardToggles) {
         LeaderboardToggleSettings leaderboardToggleSettings = leaderboardToggleDisplay2.getLeaderboardToggle().getSettings();
         if (leaderboardToggleDisplay2 != leaderboardToggleDisplay && leaderboardToggleSettings.getLeaderboardIds().equals(set)) {
            leaderboardToggleDisplay2.setSelectedIndex(leaderboardToggleDisplay.getSelectedIndex());
            leaderboardToggleDisplay2.render(this.engine.getPlatform(), this.engine.getMessages().getToggler());
         }
      }
   }

   public void refreshLeaderboardGroup(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.leaderboardToggles) {
         if (leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds().contains(leaderboardGroup.getId())) {
            this.refreshToggledLeaderboards(leaderboardToggleDisplay);
            return;
         }
      }

      this.resetLeaderboardDisplay(leaderboardGroup);
   }

   private void resetLeaderboardDisplay(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardDisplay leaderboardDisplay : this.leaderboardDisplays) {
         if (leaderboardDisplay.getLeaderboardGroup() == leaderboardGroup) {
            LeaderboardSource leaderboardSource = (LeaderboardSource)Iterables.getFirst(leaderboardGroup.getMap().values(), null);
            leaderboardDisplay.setMode(leaderboardSource == null ? null : leaderboardSource.getSettings().getMode());
            leaderboardDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
            return;
         }
      }
   }

   private void refreshToggledLeaderboards(LeaderboardToggleDisplay leaderboardToggleDisplay) {
      for (LeaderboardDisplay leaderboardDisplay : this.leaderboardDisplays) {
         if (leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds().contains(leaderboardDisplay.getLeaderboardGroup().getId())) {
            LeaderboardSource leaderboardSource = leaderboardToggleDisplay.getSourceAt(leaderboardToggleDisplay.getSelectedIndex());
            leaderboardDisplay.setMode(leaderboardSource == null ? null : leaderboardSource.getSettings().getMode());
            leaderboardDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
         }
      }
   }

   private void sendLeaderboardPosition(String text) {
      Context context = Contexts.ofVariables((VariableProvider) text2 -> text2.equals("position") ? text : null);
      this.sendMessage(this.engine.getMessages().getLeaderboardPosition(), context);
      this.playSound(ArcadeSound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }

   public void onTick(long longVal) {
      this.viewers.update(this.player);
      this.engine.getDisplayManager().getViewers().update(this.player);
      if (longVal % (this.engine.getSettings().getUpdateLeaderboardTextInSeconds() * 20L) == 0L) {
         this.refreshDisplays();
      }
   }

   private void refreshDisplays() {
      for (LeaderboardDisplay leaderboardDisplay : this.leaderboardDisplays) {
         leaderboardDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
      }

      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.leaderboardToggles) {
         leaderboardToggleDisplay.render(this.engine.getPlatform(), this.engine.getMessages().getToggler());
      }
   }

   void injectPacketInterceptor() {
      this.engine.getPlatform().getPacketInterceptor().inject(this.engine.getPlugin().getName() + "-Packet-Sniffer", this.player);
   }

   void ejectPacketInterceptor() {
      this.engine.getPlatform().getPacketInterceptor().eject(this.engine.getPlugin().getName() + "-Packet-Sniffer", this.player);
   }
}
