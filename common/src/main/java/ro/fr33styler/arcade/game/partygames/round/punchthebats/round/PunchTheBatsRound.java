package ro.fr33styler.arcade.game.partygames.round.punchthebats.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.game.partygames.round.punchthebats.map.PunchTheBatsMap;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class PunchTheBatsRound extends PartyRound {
   private final Vector vector = new Vector(0, 0, 0);
   private int remainingSeconds;
   private final Set<Entity> set = new HashSet<>();

   public PunchTheBatsRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Set<Entity> getBats() {
      return this.set;
   }

   @Override
   public String getRoundName() {
      return this.game.getMessages().getPunchTheBatsName();
   }

   public PunchTheBatsMap getRoundMap() {
      return this.game.getMap().getPartyGamesPunchTheBats();
   }

   @Override
   public PartyRoundGamer createRoundGamer() {
      return new PartyRoundGamer();
   }

   @Override
   public void prepareRound() {
      this.remainingSeconds = this.game.getSettings().getPunchTheBatsPlayTime();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.isSpectator()) {
            partyGamesGamer.teleport(this.getRoundMap().getSpectator());
         } else {
            partyGamesGamer.teleport(this.getRoundMap().getSpawn());
         }

         partyGamesGamer.setGamer(this.createRoundGamer());
         partyGamesGamer.sendMessages(this.game.getMessages().getPunchTheBatsStart(), this.game);
      }

      super.prepareRound();
   }

   @Override
   public void startRound() {
      super.startRound();
      this.game.getBossBar().setVisible(true);
      this.game.getBlockedActions().remove(GameAction.ATTACK);
      this.spawnBats();
   }

   @Override
   public void finishRound() {
      super.finishRound();
      this.game.getBossBar().setVisible(false);
      this.set.forEach(Entity::remove);
      this.set.clear();
      this.game.getBlockedActions().add(GameAction.ATTACK);
   }

   @Override
   public void onTick(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.remainingSeconds <= 0) {
            this.finishRound();
            return;
         }

         this.remainingSeconds--;
         this.sortStandings();
         this.game.getBossBar().setTitle(this.game.getMessages().getPunchTheBatsTimeLeft().render(this));
      }

      super.onTick(longVal);
   }

   public void spawnBats() {
      for (int index = 0; index < 60; index++) {
         Cuboid cuboid = this.getRoundMap().getBatZone();
         int index2 = cuboid.getMin().getBlockX();
         int index3 = cuboid.getMin().getBlockY();
         int index4 = cuboid.getMin().getBlockZ();
         int index5 = cuboid.getMax().getBlockX();
         int index6 = cuboid.getMax().getBlockY();
         int index7 = cuboid.getMax().getBlockZ();
         int index8 = index5 > index2 ? Randoms.current().nextInt(index2, index5) : index2;
         int index9 = index6 > index3 ? Randoms.current().nextInt(index3, index6) : index3;
         int index10 = index7 > index4 ? Randoms.current().nextInt(index4, index7) : index4;
         Bat bat = (Bat)cuboid.getWorld().spawn(new Location(cuboid.getWorld(), index8, index9, index10), Bat.class);
         bat.setVelocity(this.vector);
         bat.setCustomNameVisible(true);
         if (Randoms.current().nextFloat() > 0.1) {
            bat.setCustomName(this.game.getMessages().getPunchTheBatsBat());
         } else {
            bat.setCustomName(this.game.getMessages().getPunchTheBatsBonusBat());
         }
         this.set.add(bat);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("countdown")) {
         return this.game.isRoundEnding() ? String.valueOf(this.remainingSeconds) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
