package ro.fr33styler.arcade.engine.game.phase;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.internal.compatibility.marker.UserNonceMarkerProbe;
import ro.fr33styler.arcade.internal.compatibility.marker.VendorMarkerProbe;
import ro.fr33styler.arcade.support.text.Strings;

import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scoreboard.Team.OptionStatus;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;

public class WaitingPhase implements Phase, CountdownPhase {
   private int a;
   private boolean b;
   private final AbstractGame c;

   public WaitingPhase(AbstractGame var1) {
      this.c = var1;
   }

   public String getName() {
      return this.c.e().f();
   }

   public PhaseType getType() {
      return PhaseType.WAITING;
   }

   public void start() {
      this.a = this.c.AAsBlockPartySettings().a();
      this.c.k().a(this.c.j()).a(this.c.e().X(), this.c);
   }

   public void a(BaseGamer var1) {
      if (this.c.getGamers().size() >= this.c.getMap().getMinimumPlayers()) {
         this.b = true;
      }

      var1.a(this.c.getMap().b());
      Players.a(var1);
      var1.toPlayer().setGameMode(GameMode.ADVENTURE);
      String var2 = this.c.e().j().a(var1);
      if (this.c.j().n() != null) {
         var2 = this.c.j().n().a(var1.toPlayer(), var2);
      }

      this.c.getGamers().a(var2);
      var1.b().a(8, var1::leave, this.a());
      this.c(var1);
   }

   private ItemStack a() {
      return new ItemBuilder(this.c.AAsBlockPartySettings().k()).a(this.c.e().W()).a();
   }

   public void b(BaseGamer var1) {
      if (this.b && this.c.getGamers().size() < this.c.getMap().getMinimumPlayers()) {
         this.b = false;
         this.a = this.c.AAsBlockPartySettings().a();
         this.c.getGamers().a(this.c.e().d());
      }

      String var2 = this.c.e().k().a(var1);
      if (this.c.j().m()) {
         var2 = this.c.j().n().a(var1.toPlayer(), var2);
      }

      this.c.getGamers().a(var2);
      var1.e().b();
   }

   public void stop() {
      this.b = false;
      this.b();
      if (UserNonceMarkerProbe.a(this.c.j().getPlugin())) {
         if (VendorMarkerProbe.a(this.c.j().getPlugin())) {
            for (BaseGamer var2 : this.c.getGamers()) {
               var2.e().b();
               var2.b().a();
            }

            this.c.a(this.c.getPhaseLifecycle().getPlaying());
         }
      }
   }

   private void b() {
      Cuboid var1 = this.c.getMap().c();
      if (var1 != null) {
         var1.a(var1x -> {
            if (!var1x.isEmpty()) {
               this.c.b().add(var1x.getState());
               this.c.j().k().a(var1x, Material.AIR);
            }
         });
      }
   }

   private void c(BaseGamer var1) {
      ScoreboardTeam var2 = this.c.k().a(var1.toPlayer().getName());
      var2.b(OptionStatus.NEVER);
      String var3 = this.c.e().e();
      if (this.c.j().n() != null) {
         var3 = this.c.j().n().a(var1.toPlayer(), var3);
      }

      var2.c(var3);
      String var4 = ChatColor.getLastColors(var3);
      if (var4.length() > 1) {
         var2.a(ChatColor.getByChar(var4.charAt(1)));
      }

      var2.a(var1.toPlayer().getName());
      var1.a(var2);
   }

   public String getVariable(String var1) {
      return switch (var1) {
         case "phase" -> this.getName();
         case "seconds" -> String.valueOf(this.a);
         case "countdown" -> Strings.a(this.a);
         case "required" -> String.valueOf(this.c.getMap().getMinimumPlayers() - this.c.getGamers().size());
         case "countdown_formatted" -> Strings.a(this.a, this.c.AAsBlockPartySettings().a());
         default -> null;
      };
   }

   public Boolean getCondition(String var1) {
      return var1.equals("STARTING") ? this.b : null;
   }

   public void onTick(long var1) {
      if (var1 % 20L == 0L) {
         if (this.b) {
            int var3 = this.c.AAsBlockPartySettings().b();
            double var4 = this.c.AAsBlockPartySettings().c() / 100.0;
            if ((double)this.c.getGamers().size() / this.c.getMap().getMaximumPlayers() >= var4 && this.a > var3) {
               this.a = var3;
            }

            if (this.a <= 1) {
               this.stop();
               return;
            }

            this.a--;
            this.c();
         }

         this.c.getGamers().a(this.c.e().ab());
      }
   }

   private void c() {
      if (this.a <= 5) {
         for (BaseGamer var2 : this.c.getGamers()) {
            var2.a(Sound.BLOCK_NOTE_BLOCK_HAT, 1.0F, 1.0F);
            var2.a(this.c.e().b(), var2);
            var2.a(this.c.e().c(), TextRenderer.a, this.c, 0, 40, 0);
         }
      }
   }
}
