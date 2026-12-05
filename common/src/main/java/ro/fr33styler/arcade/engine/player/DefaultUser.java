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
   private InventoryMenu menu3;
   private PlayerSnapshot snapshot;
   private Block g;
   private Block h;
   private long i = System.currentTimeMillis();
   private final ViewerManager viewers = new DefaultViewerManager();
   private final List<LeaderboardToggleDisplay> k = new ArrayList<>();
   private final List<LeaderboardDisplay> l = new ArrayList<>();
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

   public boolean b() {
      return this.menu3 != null;
   }

   public InventoryMenu getMenu3() {
      return this.menu3;
   }

   public void a(InventoryMenu menu32) {
      this.player.openInventory(menu32.a());
      this.menu3 = menu32;
   }

   public void d() {
      this.menu3 = null;
      this.player.setItemOnCursor((org.bukkit.inventory.ItemStack)null);
   }

   public InventoryMenu getMenu() {
      return this.menu;
   }

   public void setMenu(InventoryMenu menu2) {
      this.menu = menu2;
   }

   public long f() {
      return this.i;
   }

   public void a(long longVal) {
      this.i = longVal;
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

   public boolean g() {
      return this.arenaSetup != null;
   }

   public ArenaSetup getArenaSetup() {
      return this.arenaSetup;
   }

   public void a(ArenaSetup arenaSetup2) {
      this.arenaSetup = arenaSetup2;
      if (arenaSetup2 != null) {
         arenaSetup2.d();
      }
   }

   public void i() {
      this.snapshot = Players.a(this.engine.getPlatform(), this.player, this.engine.getDatabaseManager().getLobby());
   }

   public void j() {
      if (this.snapshot != null) {
         if (this.engine.getSettings().isRestoreInventory()) {
            this.snapshot.a(this.engine.getPlatform(), this.player);
         } else {
            this.player.teleport(this.snapshot.a());
            this.player.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
         }

         this.snapshot = null;
      }
   }

   public Block k() {
      return this.g;
   }

   public void a(Block block) {
      this.g = block;
   }

   public Block l() {
      return this.h;
   }

   public void b(Block block) {
      this.h = block;
   }

   public ViewerManager getViewers() {
      return this.viewers;
   }

   public void a(DefaultSessionSearcher defaultSessionSearcher) {
      this.a(defaultSessionSearcher, session -> session.canPlay(this).successful());
   }

   public void a(DefaultSessionSearcher defaultSessionSearcher, Predicate<Session> predicate) {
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

   public void a(LeaderboardGroup leaderboardGroup) {
      LeaderboardDisplay leaderboardDisplay = new LeaderboardDisplay(this.player, leaderboardGroup);
      this.viewers.a(leaderboardDisplay);
      this.l.add(leaderboardDisplay);
   }

   public void b(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardDisplay leaderboardDisplay : this.l) {
         if (leaderboardDisplay.getLeaderboardGroup() == leaderboardGroup) {
            this.viewers.b(leaderboardDisplay);
            this.l.remove(leaderboardDisplay);
            return;
         }
      }
   }

   public void a(int index) {
      for (LeaderboardDisplay leaderboardDisplay : this.l) {
         if (leaderboardDisplay.a(index)) {
            leaderboardDisplay.a(leaderboardDisplay.getLeaderboardPeriod().b());
            leaderboardDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
            this.a(leaderboardDisplay.getLeaderboardPeriod().a(this.engine.getMessages()));
            return;
         }
      }
   }

   public void a(LeaderboardToggle leaderboardToggle) {
      LeaderboardToggleDisplay leaderboardToggleDisplay = new LeaderboardToggleDisplay(leaderboardToggle);
      this.viewers.a(leaderboardToggleDisplay);
      this.k.add(leaderboardToggleDisplay);
      this.b(leaderboardToggleDisplay);
   }

   public void b(LeaderboardToggle leaderboardToggle) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.k) {
         if (leaderboardToggleDisplay.getLeaderboardToggle() == leaderboardToggle) {
            this.viewers.b(leaderboardToggleDisplay);
            this.k.remove(leaderboardToggleDisplay);
            return;
         }
      }
   }

   public void b(int index) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.k) {
         if (leaderboardToggleDisplay.b(index)) {
            leaderboardToggleDisplay.a(leaderboardToggleDisplay.b() + 1);
            leaderboardToggleDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getToggler());
            this.b(leaderboardToggleDisplay);
            this.a(leaderboardToggleDisplay.c(leaderboardToggleDisplay.b()).getSettings().getMode());
            this.a(leaderboardToggleDisplay);
            return;
         }
      }
   }

   private void a(LeaderboardToggleDisplay leaderboardToggleDisplay) {
      Set set = leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds();

      for (LeaderboardToggleDisplay leaderboardToggleDisplay2 : this.k) {
         LeaderboardToggleSettings leaderboardToggleSettings = leaderboardToggleDisplay2.getLeaderboardToggle().getSettings();
         if (leaderboardToggleDisplay2 != leaderboardToggleDisplay && leaderboardToggleSettings.getLeaderboardIds().equals(set)) {
            leaderboardToggleDisplay2.a(leaderboardToggleDisplay.b());
            leaderboardToggleDisplay2.a(this.engine.getPlatform(), this.engine.getMessages().getToggler());
         }
      }
   }

   public void c(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.k) {
         if (leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds().contains(leaderboardGroup.a())) {
            this.b(leaderboardToggleDisplay);
            return;
         }
      }

      this.d(leaderboardGroup);
   }

   private void d(LeaderboardGroup leaderboardGroup) {
      for (LeaderboardDisplay leaderboardDisplay : this.l) {
         if (leaderboardDisplay.getLeaderboardGroup() == leaderboardGroup) {
            LeaderboardSource leaderboardSource = (LeaderboardSource)Iterables.getFirst(leaderboardGroup.getMap().values(), null);
            leaderboardDisplay.a(leaderboardSource == null ? null : leaderboardSource.getSettings().getMode());
            leaderboardDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
            return;
         }
      }
   }

   private void b(LeaderboardToggleDisplay leaderboardToggleDisplay) {
      for (LeaderboardDisplay leaderboardDisplay : this.l) {
         if (leaderboardToggleDisplay.getLeaderboardToggle().getSettings().getLeaderboardIds().contains(leaderboardDisplay.getLeaderboardGroup().a())) {
            LeaderboardSource leaderboardSource = leaderboardToggleDisplay.c(leaderboardToggleDisplay.b());
            leaderboardDisplay.a(leaderboardSource == null ? null : leaderboardSource.getSettings().getMode());
            leaderboardDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
         }
      }
   }

   private void a(String text) {
      Context context = Contexts.a((VariableProvider) text2 -> text2.equals("position") ? text : null);
      this.sendMessage(this.engine.getMessages().getLeaderboardPosition(), context);
      this.playSound(ArcadeSound.UI_BUTTON_CLICK, 1.0F, 1.0F);
   }

   public void b(long longVal) {
      this.viewers.b(this.player);
      this.engine.getDisplayManager().getViewers().b(this.player);
      if (longVal % (this.engine.getSettings().getUpdateLeaderboardTextInSeconds() * 20L) == 0L) {
         this.q();
      }
   }

   private void q() {
      for (LeaderboardDisplay leaderboardDisplay : this.l) {
         leaderboardDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getLeaderboard());
      }

      for (LeaderboardToggleDisplay leaderboardToggleDisplay : this.k) {
         leaderboardToggleDisplay.a(this.engine.getPlatform(), this.engine.getMessages().getToggler());
      }
   }

   void n() {
      this.engine.getPlatform().getPacketInterceptor().inject(this.engine.getPlugin().getName() + "-Packet-Sniffer", this.player);
   }

   void o() {
      this.engine.getPlatform().getPacketInterceptor().eject(this.engine.getPlugin().getName() + "-Packet-Sniffer", this.player);
   }
}
