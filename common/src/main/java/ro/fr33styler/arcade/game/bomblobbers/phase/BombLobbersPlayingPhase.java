package ro.fr33styler.arcade.game.bomblobbers.phase;

import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;
import ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.bukkit.entity.Entity;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.api.engine.party.Party;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BombLobbersPlayingPhase implements Phase {
   private final BombLobbersGame game;

   public BombLobbersPlayingPhase(BombLobbersGame game2) {
      this.game = game2;
   }

   public void start() {
      this.game.setTimeLeft(this.game.getSettings().getTimeDuration());
      this.game.setGamers((BombLobbersGamer[])this.game.getGamers().toArray(new BombLobbersGamer[this.game.getGamers().size()]));
      this.game.getMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getEngine().getPlugin(), chunk));
      this.assignTeams();
      this.game.getTeam().preparePlayers();
      this.game.getBlueTeam().preparePlayers();
   }

   private void assignTeams() {
      List list = this.game.getGamers().toList();
      int index = list.size() / 2;
      int index2 = list.size() % 2;
      BombLobbersTeam[] bombLobbersTeams = new BombLobbersTeam[]{this.game.getTeam(), this.game.getBlueTeam()};
      Randoms.shuffle(bombLobbersTeams);
      this.assignParties(bombLobbersTeams, list, index, index2);
      Collections.shuffle(list);

      for (BombLobbersTeam bombLobbersTeam : bombLobbersTeams) {
         int index3 = bombLobbersTeam.getIndex() < index2 ? index + 1 : index;

         while (!list.isEmpty() && bombLobbersTeam.getList().size() < index3) {
            bombLobbersTeam.getList().add((BombLobbersGamer)list.remove(list.size() - 1));
         }
      }
   }

   private void assignParties(BombLobbersTeam[] bombLobbersTeams, List<BombLobbersGamer> list, int index, int index2) {
      HashMap<java.util.UUID, List<BombLobbersGamer>> map = new HashMap<>();

      for (BombLobbersGamer bombLobbersGamer : list) {
         Party party = bombLobbersGamer.getParty();
         if (party != null && party.size() > 1 && list.size() > party.size()) {
            map.computeIfAbsent(party.getLeader(), uuid -> new ArrayList<>()).add(bombLobbersGamer);
         }
      }

      for (List list2 : map.values()) {
         for (BombLobbersTeam bombLobbersTeam : bombLobbersTeams) {
            int index3 = bombLobbersTeam.getIndex() < index2 ? index + 1 : index;
            if (index3 - bombLobbersTeam.getList().size() >= list2.size()) {
               bombLobbersTeam.getList().addAll(list2);
               list.removeAll(list2);
               Randoms.shuffle(bombLobbersTeams);
               break;
            }
         }
      }
   }

   public void stop() {
      this.game.getTeam().clear();
      this.game.getBlueTeam().clear();
      this.game.getThrownTntEntities().values().forEach(Entity::remove);
      this.game.getThrownTntEntities().clear();
      this.game.setGamers((ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer[])null);
      this.game.getMap().getPlayZone().forEachChunk(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getEngine().getPlugin(), chunk));
      this.game.setPhase(this.game.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.game.getManager().getMessages().getGamePhasePlaying();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.game.getTimeLeft() <= 0) {
            this.game.finishGame((ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam)null);
            return;
         }

         this.game.getGamers().updateSidebars(this.game.getMessages().getSidebarPlaying());
         this.game.setTimeLeft(this.game.getTimeLeft() - 1);
      }

      for (BombLobbersGamer bombLobbersGamer : this.game.getGamers()) {
         bombLobbersGamer.tickCooldown();
      }
   }
}
