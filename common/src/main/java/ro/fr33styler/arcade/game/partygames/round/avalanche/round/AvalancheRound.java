package ro.fr33styler.arcade.game.partygames.round.avalanche.round;

import ro.fr33styler.arcade.engine.game.action.GameAction;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.context.ConditionProvider;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.game.partygames.PartyGamesGame;
import ro.fr33styler.arcade.game.partygames.player.PartyGamesGamer;
import ro.fr33styler.arcade.game.partygames.round.avalanche.map.AvalancheMap;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRound;
import ro.fr33styler.arcade.game.partygames.round.base.PartyRoundGamer;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bukkit.Effect;
import org.bukkit.EntityEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class AvalancheRound extends PartyRound {
   private int d;
   private int e = 1;
   private int f;
   private final Set<Block> set = new HashSet<>();
   private final List<Snowball> list = new ArrayList<>();

   public AvalancheRound(PartyGamesGame partyGamesGame) {
      super(partyGamesGame);
   }

   @Override
   public String a() {
      return this.game.getMessages().getAvalancheName();
   }

   public AvalancheMap b() {
      return this.game.getMap().getPartyGamesAvalanche();
   }

   @Override
   public PartyRoundGamer c() {
      return new PartyRoundGamer();
   }

   @Override
   protected List<Text> e() {
      return this.game.getMessages().getAvalancheSidebar();
   }

   @Override
   public void f() {
      this.f = 8;

      for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
         if (partyGamesGamer.f()) {
            partyGamesGamer.a(this.b().getSpectator());
         } else {
            partyGamesGamer.a(this.b().getSpawn());
         }

         partyGamesGamer.setGamer(this.c());
         partyGamesGamer.sendMessages(this.game.getMessages().getAvalancheStart(), this.game);
      }

      super.f();
   }

   @Override
   public void g() {
      super.g();
      this.game.getBossBar().setVisible(true);
      if (this.game.getGamers().a() <= 1) {
         this.h();
      }
   }

   @Override
   public void h() {
      this.list.forEach(Entity::remove);
      this.list.clear();
      this.set.forEach(block -> block.setType(Material.AIR));
      this.set.clear();
      this.game.getBossBar().setVisible(false);
      if (this.e > 10) {
         this.game.getBlockedActions().add(GameAction.DAMAGE);
         this.game.getBlockedActions().add(GameAction.ATTACK);
      }

      super.h();
   }

   @Override
   public void i() {
      this.e = 1;
      this.d = 0;
      super.i();
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "wave" -> String.valueOf(this.e);
         case "countdown" -> this.game.isRoundEnding() ? String.valueOf(this.f) : null;
         case "safe_points" -> String.valueOf(this.set.size());
         default -> super.getVariable(text);
      };
   }

   @Override
   public void a(long longVal) {
      if (longVal % 20L == 0L) {
         if (this.d == 0) {
            if (this.f == 8) {
               this.f = 3;
               int index = 1;
               if (this.e < 7) {
                  index = 4;
                  this.f = 9 - this.e;
               } else if (this.e < 9) {
                  index = 10 - this.e;
               }

               this.set.forEach(block -> block.setType(Material.AIR));
               this.set.clear();

               while (this.set.size() < index) {
                  Block block2 = this.b().getFloorZone().b().getBlock();
                  Block block3 = this.b().getFloorZone().c().getBlock();
                  int index2 = Randoms.a().nextInt(block2.getX(), block3.getX());
                  int index3 = Randoms.a().nextInt(block2.getZ(), block3.getZ());
                  Block block4 = this.b().getFloorZone().a().getBlockAt(index2, block3.getY() + 4, index3);
                  if (this.set.add(block4)) {
                     block4.setType(VersionAdapters.get().resolveMaterial(ArcadeMaterial.OAK_SLAB));
                     block4.getWorld().playEffect(block4.getLocation(), Effect.STEP_SOUND, block4.getType());
                  }
               }

               for (PartyGamesGamer partyGamesGamer : this.game.getGamers()) {
                  partyGamesGamer.sendMessage(this.game.getMessages().getAvalancheStartsIn(), this);
                  if (this.e == 10) {
                     partyGamesGamer.sendMessage(this.game.getMessages().getAvalancheCanHit());
                  }
               }

               if (this.e == 10) {
                  this.game.getBlockedActions().remove(GameAction.DAMAGE);
                  this.game.getBlockedActions().remove(GameAction.ATTACK);
               }
            }

            if (this.f > 0) {
               if (this.f < 4) {
                  this.game.getGamers().forEach(partyGamesGamer2 -> partyGamesGamer2.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F));
               }

               this.game.getBossBar().setTitle(this.game.getMessages().getAvalancheBossBarNext().a(this));
               this.f--;
            } else {
               this.d = 1;
               this.f = 1;
               this.b().getFloorZone().a(block5 -> {
                  Location location = block5.getLocation().add(0.5, 20 + Randoms.a().nextInt(0, 5), 0.5);
                  if (location.getBlock().isEmpty()) {
                     this.list.add((Snowball)block5.getWorld().spawn(location, Snowball.class));
                  }
               });
            }
         } else if (this.d == 1) {
            if (this.f > 0) {
               this.f--;
            } else {
               this.e++;
               this.d = 0;
               this.list.clear();
               this.f = 8;

               for (PartyGamesGamer partyGamesGamer3 : this.game.getGamers()) {
                  Player player = partyGamesGamer3.toPlayer();
                  Block block6 = player.getLocation().getBlock();
                  if (!partyGamesGamer3.f()) {
                     int index4 = this.b().getFloorZone().c().getBlockY() + 4;
                     if (!this.set.contains(player.getWorld().getBlockAt(block6.getX(), index4, block6.getZ()))) {
                        partyGamesGamer3.a(true);
                        player.teleport(this.b().getSpectator());
                        player.playEffect(EntityEffect.HURT);

                        for (PartyGamesGamer partyGamesGamer4 : this.game.getGamers()) {
                           if (!partyGamesGamer4.f()) {
                              partyGamesGamer4.getGamer().a(partyGamesGamer4.getGamer().a() + 1);
                           }
                        }

                        if (this.game.getGamers().a() <= 1) {
                           this.h();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.d == 1 && longVal % 5L == 0L) {
         Context context = Contexts.a((ConditionProvider) text -> text.equals("COVER") ? longVal % 10L == 0L : null);
         this.game.getBossBar().setTitle(this.game.getMessages().getAvalancheBossBarCover().a(context));
      }

      super.a(longVal);
   }
}
