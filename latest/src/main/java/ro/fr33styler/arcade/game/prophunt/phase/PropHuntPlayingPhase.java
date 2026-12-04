package ro.fr33styler.arcade.game.prophunt.phase;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.ArrayDeque;
import java.util.List;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class PropHuntPlayingPhase implements Phase {
   private final PropHuntGame a;

   public PropHuntPlayingPhase(PropHuntGame var1) {
      this.a = var1;
   }

   public void start() {
      this.a.a(this.a.AAsBlockPartySettings().x());
      this.a.a((PropHuntGamer[])this.a.getGamers().a(new PropHuntGamer[this.a.getGamers().size()]));
      this.a.getMap().f().b(var1 -> var1.addPluginChunkTicket(this.a.j().getPlugin()));

      for (Location var2 : this.a.getMap().i()) {
         ItemBuilder var3 = new ItemBuilder((Material)Randoms.a(this.a.AAsBlockPartySettings().z()));
         if (this.a.AAsBlockPartySettings().s() > 0) {
            var3.a(this.a.AAsBlockPartySettings().s());
         }

         PropHuntProp var4 = this.a.getManager().B().a(PropHuntPropType.TOOL, var3.a(), var2);
         this.a.s().put(var4.a(), var4);
      }

      for (Location var9 : this.a.getMap().j()) {
         Material var11 = (Material)Randoms.a(this.a.AAsBlockPartySettings().A());
         ItemBuilder var13 = new ItemBuilder(var11);
         if (this.a.AAsBlockPartySettings().t() > 0) {
            var13.a(this.a.AAsBlockPartySettings().t());
         }

         PropHuntProp var5 = this.a.getManager().B().a(var11 == Material.TNT ? PropHuntPropType.TNT : PropHuntPropType.BLOCK, var13.a(), var9);
         this.a.s().put(var5.a(), var5);
      }

      List<PropHuntGamer> var8 = this.a.getGamers().d();
      PropHuntGamer var10 = (PropHuntGamer)Randoms.a(var8);
      this.a(var10);
      ArrayDeque var12 = new ArrayDeque(this.a.s().values());

      for (PropHuntGamer var16 : var8) {
         if (var10 != var16 && !var12.isEmpty()) {
            this.a(var16, (PropHuntProp)var12.poll());
         }
      }

      for (PropHuntGamer var17 : this.a.q().c()) {
         DefaultEngine var6 = this.a.getManager().d();
         PlayerVisibility.b(this.a.j().getPlugin(), var17.toPlayer(), this.a.getGamers());
         this.a.q().b().a(var6.k(), var17.toPlayer(), "§a", "", OptionStatus.ALWAYS);
      }
   }

   private void a(PropHuntGamer var1) {
      Player var2 = var1.toPlayer();
      var1.a(this.a.r());
      this.a.r().c().add(var1);
      this.a.r().b().a(var2.getName());
      var1.e(this.a.AAsBlockPartySettings().o());
      var1.a(this.a.getMap().h());
      var2.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(20.0);
      var2.setHealth(20.0);
      var2.setGameMode(GameMode.SURVIVAL);
      this.a.getManager().d().k().a(var2);
      var1.z();
      var1.a(this.a.e().bk());
      var1.sendTitle(this.a.e().ao(), this.a.e().ap().a(var1), 0, 40, 0);
      var1.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 2.0F);
   }

   private void a(PropHuntGamer var1, PropHuntProp var2) {
      Player var3 = var1.toPlayer();
      var1.a(this.a.q());
      this.a.q().c().add(var1);
      this.a.q().b().a(var3.getName());
      var1.a(var2.e());
      var1.a(var2);
      var2.a(var3);
      var3.getAttribute(Attribute.GENERIC_MAX_HEALTH).setBaseValue(6.0);
      var3.setHealth(6.0);
      var1.A();
      var3.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0));
      var1.a(this.a.e().bj());
      var1.sendTitle(this.a.e().aq(), this.a.e().ar(), 0, 40, 0);
      var1.a(Sound.BLOCK_NOTE_BLOCK_PLING, 1.0F, 2.0F);
   }

   public void stop() {
      this.a.q().c().forEach(var1 -> PlayerVisibility.a(this.a.j().getPlugin(), var1.toPlayer(), this.a.getGamers()));
      this.a.q().d();
      this.a.r().c().forEach(PropHuntGamer::w);
      this.a.r().d();
      this.a.s().values().forEach(PropHuntProp::h);
      this.a.s().clear();
      this.a.a((ro.fr33styler.arcade.game.prophunt.player.PropHuntGamer[])null);
      this.a.getMap().f().b(var1 -> var1.removePluginChunkTicket(this.a.j().getPlugin()));
      this.a.a(this.a.getPhaseLifecycle().getEnding());
   }

   public String getName() {
      return this.a.getManager().F().g();
   }

   public PhaseType getType() {
      return PhaseType.PLAYING;
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.a.o() <= 0) {
            this.a.a(this.a.q());

            for (PropHuntGamer var8 : this.a.getGamers()) {
               var8.sendTitle(this.a.e().al(), this.a.e().am(), 0, 80, 0);
            }

            return;
         }

         for (PropHuntGamer var4 : this.a.getGamers()) {
            var4.B();
            var4.a(this.a.e().bm(), var4);
         }

         this.a.a(this.a.o() - 1);
      }

      if (var1 % 5L == 0L) {
         for (PropHuntGamer var7 : this.a.r().c()) {
            var7.C();
         }
      }
   }
}
