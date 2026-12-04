package ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.step;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.map.MinecartRacingLane;
import ro.fr33styler.arcade.game.partygames.round.minecartracing.setup.MinecartRacingSetup;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import java.util.ArrayList;
import java.util.StringJoiner;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.entity.Player;

public class MinecartRacingAddLaneStep implements ChatSetupStep, RepeatableSetupStep {
   private PartyGamesTeamColor a;
   private final MinecartRacingSetup b;

   public MinecartRacingAddLaneStep(MinecartRacingSetup var1) {
      this.b = var1;
   }

   public void b() {
      if (this.a != null) {
         this.b.i().f().remove(this.a.name());
      }
   }

   public void c() {
      TextComponent var1 = null;
      Player var2 = this.b.a().toPlayer();
      ArrayList<TextComponent> var3 = new ArrayList<>();

      for (PartyGamesTeamColor var7 : PartyGamesTeamColor.values()) {
         if (!this.b.i().f().containsKey(var7.name()) || this.a == var7) {
            TextComponent var8 = new TextComponent(var7.name());
            var8.setColor(var7.b().asBungee());
            var8.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/color " + var7.name()));
            var8.setHoverEvent(
               new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to add!").color(var7.b().asBungee()).create())
            );
            if (var1 == null) {
               var8.setText("  " + var8.getText());
               var1 = var8;
            } else if (var1.getExtra() != null && var1.getExtra().size() >= 3) {
               var3.add(var1);
               var8.setText("  " + var8.getText());
               var1 = var8;
            } else {
               var8.setText(" " + var8.getText());
               var1.addExtra(var8);
            }
         }
      }

      if (var1 != null) {
         var3.add(var1);
      }

      var2.sendMessage("§e  Type the color in chat. Or");
      var2.sendMessage("§e  click the color in the chat:");

      for (TextComponent var10 : var3) {
         var2.spigot().sendMessage(var10);
      }
   }

   private void c(String var1) {
      PartyGamesTeamColor var2 = PartyGamesTeamColor.valueOf(var1);
      if (this.b.i().f().containsKey(var1) && this.a != var2) {
         this.b.a().sendMessage("§cThis color has been already set!");
      } else {
         MinecartRacingLane var3 = new MinecartRacingLane();
         var3.a(this.a = var2);
         this.b.i().f().put(var2.name(), var3);
         this.b.a(new MinecartRacingSetPlayerSpawnStep(var3, this.b));
      }
   }

   public boolean b(String var1) {
      try {
         String[] var2 = var1.split(" ");
         if (var2.length == 2 && var2[0].equals("color")) {
            this.c(var2[1]);
         }

         return true;
      } catch (IllegalArgumentException var3) {
         return false;
      }
   }

   public void a(String var1) {
      DefaultUser var2 = this.b.a();

      try {
         this.c(var1);
      } catch (IllegalArgumentException var9) {
         var2.sendMessage("§cInvalid color!");
         StringJoiner var4 = new StringJoiner(", ");

         for (PartyGamesTeamColor var8 : PartyGamesTeamColor.values()) {
            if (!this.b.i().f().containsKey(var8.name())) {
               var4.add(var8.name());
            }
         }

         var2.sendMessage("§eValid colors: " + var4);
      }
   }
}
