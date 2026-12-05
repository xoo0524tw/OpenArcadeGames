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
   private PartyGamesTeamColor teamColor;
   private final MinecartRacingSetup minecartRacingSetup;

   public MinecartRacingAddLaneStep(MinecartRacingSetup minecartRacingSetup2) {
      this.minecartRacingSetup = minecartRacingSetup2;
   }

   public void b() {
      if (this.teamColor != null) {
         this.minecartRacingSetup.i().getColorsData().remove(this.teamColor.name());
      }
   }

   public void c() {
      TextComponent textComponent = null;
      Player player = this.minecartRacingSetup.getUser().toPlayer();
      ArrayList<TextComponent> list = new ArrayList<>();

      for (PartyGamesTeamColor partyGamesTeamColor : PartyGamesTeamColor.values()) {
         if (!this.minecartRacingSetup.i().getColorsData().containsKey(partyGamesTeamColor.name()) || this.teamColor == partyGamesTeamColor) {
            TextComponent textComponent2 = new TextComponent(partyGamesTeamColor.name());
            textComponent2.setColor(partyGamesTeamColor.getChatColor().asBungee());
            textComponent2.setClickEvent(new ClickEvent(Action.RUN_COMMAND, "/color " + partyGamesTeamColor.name()));
            textComponent2.setHoverEvent(
               new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to add!").color(partyGamesTeamColor.getChatColor().asBungee()).create())
            );
            if (textComponent == null) {
               textComponent2.setText("  " + textComponent2.getText());
               textComponent = textComponent2;
            } else if (textComponent.getExtra() != null && textComponent.getExtra().size() >= 3) {
               list.add(textComponent);
               textComponent2.setText("  " + textComponent2.getText());
               textComponent = textComponent2;
            } else {
               textComponent2.setText(" " + textComponent2.getText());
               textComponent.addExtra(textComponent2);
            }
         }
      }

      if (textComponent != null) {
         list.add(textComponent);
      }

      player.sendMessage("§e  Type the color in chat. Or");
      player.sendMessage("§e  click the color in the chat:");

      for (TextComponent textComponent3 : list) {
         player.spigot().sendMessage(textComponent3);
      }
   }

   private void c(String text) {
      PartyGamesTeamColor teamColor2 = PartyGamesTeamColor.valueOf(text);
      if (this.minecartRacingSetup.i().getColorsData().containsKey(text) && this.teamColor != teamColor2) {
         this.minecartRacingSetup.getUser().sendMessage("§cThis color has been already set!");
      } else {
         MinecartRacingLane minecartRacingLane = new MinecartRacingLane();
         minecartRacingLane.setColor(this.teamColor = teamColor2);
         this.minecartRacingSetup.i().getColorsData().put(teamColor2.name(), minecartRacingLane);
         this.minecartRacingSetup.a(new MinecartRacingSetPlayerSpawnStep(minecartRacingLane, this.minecartRacingSetup));
      }
   }

   public boolean b(String text) {
      try {
         String[] texts = text.split(" ");
         if (texts.length == 2 && texts[0].equals("color")) {
            this.c(texts[1]);
         }

         return true;
      } catch (IllegalArgumentException ex) {
         return false;
      }
   }

   public void a(String text) {
      DefaultUser defaultUser = this.minecartRacingSetup.getUser();

      try {
         this.c(text);
      } catch (IllegalArgumentException ex) {
         defaultUser.sendMessage("§cInvalid color!");
         StringJoiner stringJoiner = new StringJoiner(", ");

         for (PartyGamesTeamColor partyGamesTeamColor : PartyGamesTeamColor.values()) {
            if (!this.minecartRacingSetup.i().getColorsData().containsKey(partyGamesTeamColor.name())) {
               stringJoiner.add(partyGamesTeamColor.name());
            }
         }

         defaultUser.sendMessage("§eValid colors: " + stringJoiner);
      }
   }
}
