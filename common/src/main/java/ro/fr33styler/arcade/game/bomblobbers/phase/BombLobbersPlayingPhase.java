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
      this.game.a(this.game.getSettings().getTimeDuration());
      this.game.setGamers((BombLobbersGamer[])this.game.getGamers().a(new BombLobbersGamer[this.game.getGamers().size()]));
      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().loadArenaChunk(this.game.getEngine().getPlugin(), chunk));
      this.a();
      this.game.getTeam().h();
      this.game.getTeam3().h();
   }

   private void a() {
      List list = this.game.getGamers().d();
      int index = list.size() / 2;
      int index2 = list.size() % 2;
      BombLobbersTeam[] bombLobbersTeams = new BombLobbersTeam[]{this.game.getTeam(), this.game.getTeam3()};
      Randoms.b(bombLobbersTeams);
      this.a(bombLobbersTeams, list, index, index2);
      Collections.shuffle(list);

      for (BombLobbersTeam bombLobbersTeam : bombLobbersTeams) {
         int index3 = bombLobbersTeam.a() < index2 ? index + 1 : index;

         while (!list.isEmpty() && bombLobbersTeam.getList().size() < index3) {
            bombLobbersTeam.getList().add((BombLobbersGamer)list.remove(list.size() - 1));
         }
      }
   }

   private void a(BombLobbersTeam[] bombLobbersTeams, List<BombLobbersGamer> list, int index, int index2) {
      HashMap<java.util.UUID, List<BombLobbersGamer>> map = new HashMap<>();

      for (BombLobbersGamer bombLobbersGamer : list) {
         Party party = bombLobbersGamer.d();
         if (party != null && party.size() > 1 && list.size() > party.size()) {
            map.computeIfAbsent(party.getLeader(), uuid -> new ArrayList<>()).add(bombLobbersGamer);
         }
      }

      for (List list2 : map.values()) {
         for (BombLobbersTeam bombLobbersTeam : bombLobbersTeams) {
            int index3 = bombLobbersTeam.a() < index2 ? index + 1 : index;
            if (index3 - bombLobbersTeam.getList().size() >= list2.size()) {
               bombLobbersTeam.getList().addAll(list2);
               list.removeAll(list2);
               Randoms.b(bombLobbersTeams);
               break;
            }
         }
      }
   }

   public void stop() {
      this.game.getTeam().i();
      this.game.getTeam3().i();
      this.game.r().values().forEach(Entity::remove);
      this.game.r().clear();
      this.game.setGamers((ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer[])null);
      this.game.getMap().getPlayZone().b(chunk -> VersionAdapters.get().unloadArenaChunk(this.game.getEngine().getPlugin(), chunk));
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
         if (this.game.w() <= 0) {
            this.game.a((ro.fr33styler.arcade.game.bomblobbers.team.BombLobbersTeam)null);
            return;
         }

         this.game.getGamers().a(this.game.getMessages().getSidebarPlaying());
         this.game.a(this.game.w() - 1);
      }

      for (BombLobbersGamer bombLobbersGamer : this.game.getGamers()) {
         bombLobbersGamer.q();
      }
   }
}
