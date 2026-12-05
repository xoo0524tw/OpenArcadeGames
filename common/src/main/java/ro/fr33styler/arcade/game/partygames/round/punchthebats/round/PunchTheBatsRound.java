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
   private int e;
   private final Set<Entity> set = new HashSet<>();

   public PunchTheBatsRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public Set<Entity> getSet11() {
      return this.set;
   }

   @Override
   public String a() {
      return this.game.getMessages().getPunchTheBatsName();
   }

   public PunchTheBatsMap b() {
      return this.game.getMap().getPartyGamesPunchTheBats();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   public void f() {
      this.e = this.game.getSettings().getPunchTheBatsPlayTime();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
         }

         partyGamesGamer.setGamer(this.c());
         partyGamesGamer.sendMessages(this.game.getMessages().getPunchTheBatsStart(), this.game);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.getBossBar().setVisible(true);
      this.game.getBlockedActions().remove(GameAction.ATTACK);
      this.m();
   }

   @Override
   public void h() {
      super.h();
      this.game.getBossBar().setVisible(false);
      this.set.forEach(Entity::remove);
      this.set.clear();
      this.game.getBlockedActions().add(GameAction.ATTACK);
   }

   @Override
   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.e <= 0) {
            this.h();
            return;
         }

         this.e--;
         this.j();
         this.game.getBossBar().setTitle(this.game.getMessages().getPunchTheBatsTimeLeft().a(this));
      }

      super.a(longVal);
   }

   public void m() {
      for (int index = 0; index < 60; index++) {
         Cuboid cuboid = this.b().getBatZone();
         int index2 = cuboid.b().getBlockX();
         int index3 = cuboid.b().getBlockY();
         int index4 = cuboid.b().getBlockZ();
         int index5 = cuboid.c().getBlockX();
         int index6 = cuboid.c().getBlockY();
         int index7 = cuboid.c().getBlockZ();
         int index8 = index5 > index2 ? Randoms.a().nextInt(index2, index5) : index2;
         int index9 = index6 > index3 ? Randoms.a().nextInt(index3, index6) : index3;
         int index10 = index7 > index4 ? Randoms.a().nextInt(index4, index7) : index4;
         Bat bat = (Bat)cuboid.a().spawn(new Location(cuboid.a(), index8, index9, index10), Bat.class);
         bat.setVelocity(this.vector);
         bat.setCustomNameVisible(true);
         if (Randoms.a().nextFloat() > 0.1) {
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
         return this.game.isRoundEnding() ? String.valueOf(this.e) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
