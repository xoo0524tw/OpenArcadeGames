package ro.fr33styler.arcade.game.miniwalls;

import ro.fr33styler.arcade.engine.display.viewer.DefaultViewerManager;
import ro.fr33styler.arcade.engine.display.viewer.ViewerManager;
import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.world.block.index.BlockDistanceIndex;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsConfiguration;
import ro.fr33styler.arcade.game.miniwalls.config.MiniWallsSettings;
import ro.fr33styler.arcade.game.miniwalls.config.message.MiniWallsMessages;
import ro.fr33styler.arcade.game.miniwalls.config.reward.MiniWallsRewards;
import ro.fr33styler.arcade.game.miniwalls.lifecycle.MiniWallsLifecycle;
import ro.fr33styler.arcade.game.miniwalls.map.MiniWallsMap;
import ro.fr33styler.arcade.game.miniwalls.phase.MiniWallsStage;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamColor;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class MiniWallsGame extends AbstractGame implements GameEventHandler {
   private int c;
   private MiniWallsGamer[] gamers;
   private final MiniWallsMap e;
   private double f;
   private int g;
   private MiniWallsStage miniWallsStage = MiniWallsStage.WALLS_FALL;
   private final MiniWallsManager manager;
   private final BlockDistanceIndex blockDistanceIndex;
   private final ViewerManager viewers = new DefaultViewerManager();
   private final Set<Entity> l = new HashSet<>();
   private final Map<UUID, MiniWallsTeam> m = new HashMap<>();
   private final MiniWallsTeamContext[] teamContexts = new MiniWallsTeamContext[4];
   private final Lifecycle lifecycle = new MiniWallsLifecycle(this);
   private final DefaultGamerSet<MiniWallsGamer> gamers2 = new DefaultGamerSet();
   private final Map<Block, Integer> q = new LinkedHashMap<>();
   private final Set<GameAction> r = EnumSet.of(GameAction.HUNGER, GameAction.ENTITY_INTERACT);

   public MiniWallsGame(MiniWallsManager manager2, MiniWallsMap miniWallsMap) {
      this.e = miniWallsMap;
      this.manager = manager2;
      MiniWallsTeamColor[] miniWallsTeamColors = MiniWallsTeamColor.values();

      for (int index = 0; index < 4; index++) {
         this.teamContexts[index] = new MiniWallsTeamContext(this, miniWallsMap.a(miniWallsTeamColors[index]));
      }

      this.blockDistanceIndex = new BlockDistanceIndex(miniWallsMap.getSpectator());
      this.setPhase(this.lifecycle.getWaiting());
   }

   public ViewerManager getViewers() {
      return this.viewers;
   }

   public double p() {
      return this.f;
   }

   public void a(double doubleVal) {
      this.f = doubleVal;
   }

   public int q() {
      return this.g;
   }

   public void a(int index) {
      this.g = index;
   }

   public BlockDistanceIndex getBlockDistanceIndex() {
      return this.blockDistanceIndex;
   }

   public Map<Block, Integer> s() {
      return this.q;
   }

   public MiniWallsMap getMap() {
      return this.e;
   }

   public MiniWallsStage getMiniWallsStage() {
      return this.miniWallsStage;
   }

   public void setMiniWallsStage(MiniWallsStage miniWallsStage2) {
      this.miniWallsStage = miniWallsStage2;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public MiniWallsMessages getMessages() {
      return this.manager.getMessages();
   }

   private MiniWallsConfiguration F() {
      MiniWallsConfiguration miniWallsConfiguration = (MiniWallsConfiguration)this.getManager().H().get(this.getMap().getId());
      return miniWallsConfiguration == null ? this.getManager().getConfiguration() : miniWallsConfiguration;
   }

   public MiniWallsSettings getSettings() {
      return this.F().getSettings();
   }

   public MiniWallsRewards x() {
      return this.F().getRewards();
   }

   public MiniWallsManager getManager() {
      return this.manager;
   }

   public Set<Entity> z() {
      return this.l;
   }

   public Map<UUID, MiniWallsTeam> A() {
      return this.m;
   }

   public Set<GameAction> getBlockedActions() {
      return this.r;
   }

   public int B() {
      return this.c;
   }

   public void b(int index) {
      this.c = index;
   }

   public MiniWallsGamer[] getGamers4() {
      return this.gamers;
   }

   public void setGamers(MiniWallsGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public MiniWallsTeamContext[] getTeamContexts() {
      return this.teamContexts;
   }

   @Override
   public DefaultGamerSet<MiniWallsGamer> getGamers() {
      return this.gamers2;
   }

   @Override
   public String getVariable(String text) {
      switch (text) {
         case "duration":
            return String.valueOf(this.c);
         case "duration_formatted":
            return Strings.a(this.c);
         case "stage":
            return String.valueOf(this.miniWallsStage.a(this.getMessages()));
         default:
            for (MiniWallsTeamContext miniWallsTeamContext : this.teamContexts) {
               if (text.equals(miniWallsTeamContext.getTeamSettings().getColor().name().toLowerCase(Locale.ROOT) + "_alive")) {
                  return String.valueOf(miniWallsTeamContext.getAlivePlayerCount());
               }

               if (miniWallsTeamContext.isWitherAlive() && text.equals(miniWallsTeamContext.getTeamSettings().getColor().name().toLowerCase(Locale.ROOT) + "_health")) {
                  return String.valueOf((int)miniWallsTeamContext.getWither().getHealth());
               }
            }

            return super.getVariable(text);
      }
   }

   @Override
   public Boolean getCondition(String text) {
      for (MiniWallsTeamContext miniWallsTeamContext : this.teamContexts) {
         if (text.equals(miniWallsTeamContext.getTeamSettings().getColor().name())) {
            return miniWallsTeamContext.isWitherAlive();
         }
      }

      return super.getCondition(text);
   }

   public boolean a(Block block, int index, boolean flag) {
      for (Cuboid cuboid : this.e.getWalls()) {
         if (flag ? cuboid.b(block, index) : cuboid.a(block, index)) {
            return true;
         }
      }

      return false;
   }

   public void E() {
      int index = 0;
      MiniWallsTeamContext miniWallsTeamContext = null;

      for (MiniWallsTeamContext miniWallsTeamContext2 : this.teamContexts) {
         if (miniWallsTeamContext2.isTeamAlive()) {
            index++;
            miniWallsTeamContext = miniWallsTeamContext2;
         }
      }

      if (index <= 1) {
         this.a(miniWallsTeamContext);
      }
   }

   public void a(MiniWallsTeamContext miniWallsTeamContext) {
      Arrays.sort(this.gamers, Comparator.comparingInt(MiniWallsGamer::s).reversed());
      Context context = Contexts.a(this.manager, this.gamers);

      for (MiniWallsTeam miniWallsTeam : this.m.values()) {
         if (miniWallsTeam.getTeamContext() == miniWallsTeamContext) {
            miniWallsTeam.a(1);
         } else {
            miniWallsTeam.b(1);
         }
      }

      for (MiniWallsGamer miniWallsGamer : this.gamers2) {
         miniWallsGamer.sendMessages(this.getMessages().getEndingTop(), context);
         miniWallsGamer.a(this.getMessages().getSidebarPlaying(), miniWallsGamer);
         if (!miniWallsGamer.getSpectatorOptions().g()) {
            if (miniWallsGamer.getTeamContext() == miniWallsTeamContext) {
               miniWallsGamer.a(1);
               miniWallsGamer.sendActionBar(this.getMessages().getEndWin());
            } else {
               miniWallsGamer.b(1);
               miniWallsGamer.sendActionBar(this.getMessages().getEndLose());
            }

            if (this.x().isEnabled()) {
               miniWallsGamer.a(miniWallsGamer.getTeamContext() == miniWallsTeamContext ? this.x().getWinner() : this.x().getLosers(), text -> text.replace("%team%", miniWallsGamer.getTeamContext().getDisplayName()));
            }
         }
      }

      this.getPhase().stop();
   }
}
