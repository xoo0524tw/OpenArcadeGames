package ro.fr33styler.arcade.game.splegg;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.game.listener.GameEventHandler;
import ro.fr33styler.arcade.engine.game.player.DefaultGamerSet;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.splegg.config.SpleggConfiguration;
import ro.fr33styler.arcade.game.splegg.config.SpleggSettings;
import ro.fr33styler.arcade.game.splegg.config.message.SpleggMessages;
import ro.fr33styler.arcade.game.splegg.config.reward.SpleggRewards;
import ro.fr33styler.arcade.game.splegg.lifecycle.SpleggLifecycle;
import ro.fr33styler.arcade.game.splegg.map.SpleggMap;
import ro.fr33styler.arcade.game.splegg.player.SpleggGamer;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Egg;
import ro.fr33styler.arcade.api.engine.game.phase.Lifecycle;
import ro.fr33styler.arcade.api.engine.text.Context;

public class SpleggGame extends AbstractGame implements GameEventHandler {
   private int c;
   private SpleggGamer[] gamers;
   private final SpleggMap e;
   private final SpleggManager manager;
   private final Map<UUID, Egg> g = new HashMap<>();
   private final Set<GameAction> set = EnumSet.allOf(GameAction.class);
   private final Lifecycle lifecycle = new SpleggLifecycle(this);
   private final DefaultGamerSet<SpleggGamer> gamers2 = new DefaultGamerSet();

   public SpleggGame(SpleggManager manager2, SpleggMap spleggMap) {
      this.e = spleggMap;
      this.manager = manager2;
      this.setPhase(this.lifecycle.getWaiting());
   }

   public SpleggMap getMap() {
      return this.e;
   }

   public Lifecycle getPhaseLifecycle() {
      return this.lifecycle;
   }

   public SpleggMessages getMessages() {
      return this.manager.getMessages();
   }

   private SpleggConfiguration y() {
      SpleggConfiguration spleggConfiguration = (SpleggConfiguration)this.getManager().G().get(this.getMap().getId());
      return spleggConfiguration == null ? this.getManager().getConfiguration6() : spleggConfiguration;
   }

   public SpleggSettings getSettings() {
      return this.y().getSettings();
   }

   public SpleggRewards r() {
      return this.y().getRewards();
   }

   public SpleggManager getManager() {
      return this.manager;
   }

   public Set<GameAction> getBlockedActions() {
      return this.set;
   }

   public SpleggGamer[] getGamers10() {
      return this.gamers;
   }

   public void setGamers(SpleggGamer[] gamers3) {
      this.gamers = gamers3;
   }

   public Map<UUID, Egg> u() {
      return this.g;
   }

   public int v() {
      return this.c;
   }

   public void a(int index) {
      this.c = index;
   }

   @Override
   public DefaultGamerSet<SpleggGamer> getGamers() {
      return this.gamers2;
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("time_left")) {
         return Strings.a(this.c);
      } else {
         return text.equals("alive") ? String.valueOf(this.gamers2.a()) : super.getVariable(text);
      }
   }

   @Override
   public Boolean getCondition(String text) {
      return switch (text) {
         case "FIRST" -> this.gamers != null && this.gamers.length > 0;
         case "SECOND" -> this.gamers != null && this.gamers.length > 1;
         case "THIRD" -> this.gamers != null && this.gamers.length > 2;
         default -> super.getCondition(text);
      };
   }

   public void w() {
      if (this.gamers2.a() <= 1) {
         this.x();
      }
   }

   public void x() {
      Arrays.sort(this.gamers, Comparator.comparingInt(SpleggGamer::o).reversed());
      Context context = Contexts.a(this.manager, this.gamers);

      for (SpleggGamer spleggGamer : this.gamers2) {
         spleggGamer.sendMessages(this.getMessages().getEndingTop(), context);
         spleggGamer.a(this.getMessages().getSidebarPlaying(), spleggGamer);
         if (!spleggGamer.getSpectatorOptions().g()) {
            if (this.c <= 0) {
               spleggGamer.b(1);
               spleggGamer.sendTitle(this.getMessages().getTitleDraw(), this.getMessages().getSubtitleDraw(), 0, 80, 0);
               spleggGamer.b(this.r().getLosers());
            } else if (this.gamers[0] == spleggGamer) {
               spleggGamer.a(1);
               spleggGamer.sendTitle(this.getMessages().getTitleWon(), "", 0, 80, 0);
               if (this.r().isEnabled()) {
                  spleggGamer.b(this.r().getWinner());
               }
            } else {
               spleggGamer.b(1);
               spleggGamer.sendTitle(this.getMessages().getTitleLost(), "", 0, 80, 0);
               if (this.r().isEnabled()) {
                  spleggGamer.b(this.r().getLosers());
               }
            }
         }
      }

      this.getPhase().stop();
   }
}
