package ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.step;

import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.setup.ChatSetupStep;
import ro.fr33styler.arcade.engine.setup.RepeatableSetupStep;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.map.PigFishingLane;
import ro.fr33styler.arcade.game.partygames.round.pigfishing.setup.PigFishingSetup;
import ro.fr33styler.arcade.game.partygames.team.PartyGamesTeamColor;

import java.util.ArrayList;
import java.util.StringJoiner;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.entity.Player;

public class PigFishingAddLaneStep implements ChatSetupStep, RepeatableSetupStep {
   private PartyGamesTeamColor teamColor;
   private final PigFishingSetup pigFishingSetup;

   public PigFishingAddLaneStep(PigFishingSetup pigFishingSetup2) {
      this.pigFishingSetup = pigFishingSetup2;
   }

   public void onUndo() {
      if (this.teamColor != null) {
         this.pigFishingSetup.getRoundMap().getColorsData().remove(this.teamColor.name());
      }
   }

   public void sendInstructions() {
      TextComponent textComponent = null;
      Player player = this.pigFishingSetup.getUser().toPlayer();
      ArrayList<TextComponent> list = new ArrayList<>();

      for (PartyGamesTeamColor partyGamesTeamColor : PartyGamesTeamColor.values()) {
         if (!this.pigFishingSetup.getRoundMap().getColorsData().containsKey(partyGamesTeamColor.name()) || this.teamColor == partyGamesTeamColor) {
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

   private void selectLaneColor(String text) {
      PartyGamesTeamColor teamColor2 = PartyGamesTeamColor.valueOf(text);
      if (this.pigFishingSetup.getRoundMap().getColorsData().containsKey(text) && this.teamColor != teamColor2) {
         this.pigFishingSetup.getUser().sendMessage("§cThis color has been already set!");
      } else {
         PigFishingLane pigFishingLane = new PigFishingLane();
         pigFishingLane.setColor(this.teamColor = teamColor2);
         this.pigFishingSetup.getRoundMap().getColorsData().put(teamColor2.name(), pigFishingLane);
         this.pigFishingSetup.advanceStep(new PigFishingSetPlayerSafeZoneStep(pigFishingLane, this.pigFishingSetup));
      }
   }

   public boolean onCommandInput(String text) {
      try {
         String[] texts = text.split(" ");
         if (texts.length == 2 && texts[0].equals("color")) {
            this.selectLaneColor(texts[1]);
         }

         return true;
      } catch (IllegalArgumentException ex) {
         return false;
      }
   }

   public void onChatInput(String text) {
      DefaultUser defaultUser = this.pigFishingSetup.getUser();

      try {
         this.selectLaneColor(text);
      } catch (IllegalArgumentException ex) {
         defaultUser.sendMessage("§cInvalid color!");
         StringJoiner stringJoiner = new StringJoiner(", ");

         for (PartyGamesTeamColor partyGamesTeamColor : PartyGamesTeamColor.values()) {
            if (!this.pigFishingSetup.getRoundMap().getColorsData().containsKey(partyGamesTeamColor.name())) {
               stringJoiner.add(partyGamesTeamColor.name());
            }
         }

         defaultUser.sendMessage("§eValid colors: " + stringJoiner);
      }
   }
}
