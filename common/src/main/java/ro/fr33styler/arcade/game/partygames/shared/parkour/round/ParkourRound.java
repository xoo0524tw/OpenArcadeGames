package ro.fr33styler.arcade.game.partygames.shared.parkour.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.shared.parkour.map.ParkourMap;
import ro.fr33styler.arcade.game.partygames.shared.parkour.player.ParkourGamer;

import java.util.List;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class ParkourRound extends PartyRound {
   private int d;

   public ParkourRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   public abstract ParkourMap b();

   public abstract List<Text> l();

   public ParkourGamer c() {
      return new ParkourGamer();
   }

   @Override
   public void f() {
      this.d = this.game.getSettings().getParkourPlayTime();
      this.game.getBlockedActions().remove(GameAction.INTERACT);

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         ParkourGamer parkourGamer = this.c();
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
            parkourGamer.setLocation(this.b().getSpawn());
            partyGamesGamer.toPlayer().setWalkSpeed(0.4F);
         }

         partyGamesGamer.setGamer(parkourGamer);
         partyGamesGamer.sendMessages(this.l(), this.game);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.getBossBar().setVisible(true);
      this.b().getBarrierZone().a(block -> {
         this.game.getRollbackQueue().add(block.getState());
         block.setType(Material.AIR);
      });
      JavaPlugin javaPlugin = this.game.getManager().getEngine().getPlugin();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            PlayerVisibility.b(javaPlugin, partyGamesGamer.toPlayer(), this.game.getGamers(), this.game.getGamers());
         }
      }
   }

   @Override
   public void h() {
      super.h();
      this.game.getBossBar().setVisible(false);
      this.game.getBlockedActions().add(GameAction.INTERACT);
      JavaPlugin javaPlugin = this.game.getManager().getEngine().getPlugin();

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (!partyGamesGamer.f()) {
            PlayerVisibility.a(javaPlugin, partyGamesGamer.toPlayer(), this.game.getGamers(), this.game.getGamers());
         }
      }
   }

   @Override
   protected void j() {
      this.list2.sort((partyGamesGamer, partyGamesGamer2) -> {
         if (partyGamesGamer2.getGamer() instanceof ParkourGamer var2) {
            if (partyGamesGamer.getGamer() instanceof ParkourGamer var5) {
               if (var5.c() && var2.c()) {
                  return Integer.compare(var5.b(), var2.b());
               } else if (!var5.c() && !var2.c()) {
                  return Integer.compare(var2.a(), var5.a());
               } else {
                  return var5.c() ? -1 : 1;
               }
            } else {
               return -1;
            }
         } else {
            return 1;
         }
      });
   }

   @Override
   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.d <= 0) {
            this.h();
            return;
         }

         this.d--;
         this.j();
         this.game.getBossBar().setTitle(this.game.getMessages().getBossBarTimeLeft().a(this));
      }

      super.a(longVal);
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("countdown")) {
         return this.game.isRoundEnding() ? String.valueOf(this.d) : null;
      } else {
         return super.getVariable(text);
      }
   }
}
