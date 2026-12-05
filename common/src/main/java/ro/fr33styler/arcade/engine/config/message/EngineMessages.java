package ro.fr33styler.arcade.engine.config.message;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class EngineMessages implements Configuration {
   @Setting("command-no-permission")
   private String commandNoPermission = Strings.colorize("&cYou're not allowed to use this command!");
   @Setting("restricted-command")
   private String restrictedCommand = Strings.colorize("&cYou can't use commands while in game!");
   @Setting("quickjoin-not-found")
   private String quickjoinNotFound = Strings.colorize("&cNo game found!");
   @Setting("quickjoin-started-not-found")
   private String quickjoinStartedNotFound = Strings.colorize("&cThere are no in-progress games with room! Try joining a new game!");
   @Setting("chat-waiting")
   private Text chatWaiting = TextParser.parse("&7%player%&f: %message%");
   @Setting("game-you-left")
   private String gameYouLeft = Strings.colorize("&cYou left the game!");
   @Setting("game-no-reservation")
   private String gameNoReservation = Strings.colorize("&cNo reservation found!");
   @Setting("spectator-title")
   private String spectatorTitle = Strings.colorize("Spectator settings");
   @Setting("spectator-item-no-speed")
   private String spectatorItemNoSpeed = Strings.colorize("&aNo speed");
   @Setting("spectator-item-speed-1")
   private String spectatorItemSpeed1 = Strings.colorize("&aSpeed 1");
   @Setting("spectator-item-speed-2")
   private String spectatorItemSpeed2 = Strings.colorize("&aSpeed 2");
   @Setting("spectator-item-speed-3")
   private String spectatorItemSpeed3 = Strings.colorize("&aSpeed 3");
   @Setting("spectator-item-speed-4")
   private String spectatorItemSpeed4 = Strings.colorize("&aSpeed 4");
   @Setting("spectator-item-teleport-on")
   private String spectatorItemTeleportOn = Strings.colorize("&aEnable Auto Teleport");
   @Setting("spectator-item-teleport-off")
   private String spectatorItemTeleportOff = Strings.colorize("&cDisable Auto Teleport");
   @Setting("spectator-item-night-vision-on")
   private String spectatorItemNightVisionOn = Strings.colorize("&aEnable Night Vision");
   @Setting("spectator-item-night-vision-off")
   private String spectatorItemNightVisionOff = Strings.colorize("&cDisable Night Vision");
   @Setting("spectator-item-first-person-on")
   private String spectatorItemFirstPersonOn = Strings.colorize("&aEnable First Person");
   @Setting("spectator-item-first-person-off")
   private String spectatorItemFirstPersonOff = Strings.colorize("&cDisable First Person");
   @Setting("spectator-no-speed")
   private String spectatorNoSpeed = Strings.colorize("&cYou no longer have any speed effects!");
   @Setting("spectator-speed-1")
   private String spectatorSpeed1 = Strings.colorize("&aYou now have Speed 1");
   @Setting("spectator-speed-2")
   private String spectatorSpeed2 = Strings.colorize("&aYou now have Speed 2");
   @Setting("spectator-speed-3")
   private String spectatorSpeed3 = Strings.colorize("&aYou now have Speed 3");
   @Setting("spectator-speed-4")
   private String spectatorSpeed4 = Strings.colorize("&aYou now have Speed 4");
   @Setting("spectator-teleport-on")
   private String spectatorTeleportOn = Strings.colorize("&aOnce you select a player using your compass, it will auto teleport you to them!");
   @Setting("spectator-teleport-off")
   private String spectatorTeleportOff = Strings.colorize("&cYou will no longer auto teleport to targets!");
   @Setting("spectator-night-vision-on")
   private String spectatorNightVisionOn = Strings.colorize("&aYou now have night vision!");
   @Setting("spectator-night-vision-off")
   private String spectatorNightVisionOff = Strings.colorize("&cYou no longer have night vision!");
   @Setting("spectator-first-person-on")
   private String spectatorFirstPersonOn = Strings.colorize("&aYou will now by default use First Person spectating!");
   @Setting("spectator-first-person-off")
   private String spectatorFirstPersonOff = Strings.colorize("&cYou will now by default use Third Person spectating!");
   @Setting("party-not-available")
   private String partyNotAvailable = Strings.colorize("&cThe party is not available!");
   @Setting("party-already-in-a-party")
   private String partyAlreadyInAParty = Strings.colorize("&cPlayer is already in a party!");
   @Setting("party-not-in-a-party")
   private String partyNotInAParty = Strings.colorize("&cPlayer is not in a party!");
   @Setting("party-not-in-your-party")
   private String partyNotInYourParty = Strings.colorize("&cThe player is not in your party!");
   @Setting("party-not-a-leader")
   private String partyNotALeader = Strings.colorize("&cYou are not the leader of this party!");
   @Setting("party-kick-leader-denied")
   private String partyKickLeaderDenied = Strings.colorize("&cThe party leader cannot be kicked.");
   @Setting("party-disbanded")
   private String partyDisbanded = Strings.colorize("&aThe party has been disbanded!");
   @Setting("party-left")
   private String partyLeft = Strings.colorize("&aYou left the party!");
   @Setting("party-player-left")
   private Text partyPlayerLeft = TextParser.parse("&a%player% &eleft the party!");
   @Setting("party-only-leader")
   private String partyOnlyLeader = Strings.colorize("&cOnly the party leader can join games!");
   @Setting("party-kick-by-you")
   private String partyKickByYou = Strings.colorize("&aThe player has been kicked from your party!");
   @Setting("party-kick-received")
   private String partyKickReceived = Strings.colorize("&aYou have been kicked from this party!");
   @Setting("party-invited-sent")
   private Text partyInvitedSent = TextParser.parse("&eYou've invited &a%player% &eto the party!");
   @Setting("party-invited-received")
   private Text partyInvitedReceived = TextParser.parse("&eYou've been invited to &a%player%&e's party!");
   @Setting("party-invitation-not-found")
   private String partyInvitationNotFound = Strings.colorize("&cYou have not been invited by this party!");
   @Setting("party-invitation-yourself")
   private String partyInvitationYourself = Strings.colorize("&cYou can't invite yourself!");
   @Setting("party-invitation-accepted")
   private String partyInvitationAccepted = Strings.colorize("&aYou've accepted the party invitation!");
   @Setting("party-invitation-accepted-by-player")
   private Text partyInvitationAcceptedByPlayer = TextParser.parse("&a%player% &ehas joined the party!");
   @Setting("party-invitation-denied")
   private String partyInvitationDenied = Strings.colorize("&aYou've denied the party invitation!");
   @Setting("party-invitation-denied-by-player")
   private Text partyInvitationDeniedByPlayer = TextParser.parse("&a%player% &chas denied the party invitation!");
   @Setting("party-info")
   private List<Text> partyInfo = TextParser.parseAll(new String[]{"&eParty Info: ", "&cOwner: &a%owner%", "&3Members (&f%amount%&3): &a%members%"});
   @Setting("leaderboard-none")
   private String leaderboardNone = "None";
   @Setting("leaderboard-time-lifetime")
   private String leaderboardTimeLifetime = "Lifetime";
   @Setting("leaderboard-time-monthly")
   private String leaderboardTimeMonthly = "Monthly";
   @Setting("leaderboard-time-weekly")
   private String leaderboardTimeWeekly = "Weekly";
   @Setting("leaderboard-position")
   private Text leaderboardPosition = TextParser.parse("&aShowing &b&l%position%&a positions!");
   @Setting("leaderboard-name-papi-format")
   private String leaderboardNamePapiFormat = Strings.colorize("%name%");
   @Setting("leaderboard")
   private List<Text> leaderboard = TextParser.parseAll(
      new String[]{
         "&b&l%time% %type%",
         "&7%mode%",
         "&e1. &7%position_1%&7 - &e%position_1_score%",
         "&e2. &7%position_2%&7 - &e%position_2_score%",
         "&e3. &7%position_3%&7 - &e%position_3_score%",
         "&e4. &7%position_4%&7 - &e%position_4_score%",
         "&e5. &7%position_5%&7 - &e%position_5_score%",
         "&e6. &7%position_6%&7 - &e%position_6_score%",
         "&e7. &7%position_7%&7 - &e%position_7_score%",
         "&e8. &7%position_8%&7 - &e%position_8_score%",
         "&e9. &7%position_9%&7 - &e%position_9_score%",
         "&e10. &7%position_10%&7 - &e%position_10_score%",
         "<IN_TOP=#&e%viewer_rank%. &7%viewer_name%&7 - &e%viewer_score%>",
         "&6Click to toggle!",
         "<LIFETIME=&a#&7>Lifetime <MONTHLY=&a#&7>Monthly <WEEKLY=&a#&7>Weekly"
      }
   );
   @Setting("toggler")
   private List<Text> toggler = TextParser.parseAll(new String[]{"&b&l&nClick to toggle!", "&a&l%mode_1%", "&7%mode_2%", "&7%mode_3%"});

   public String getCommandNoPermission() {
      return this.commandNoPermission;
   }

   public String getRestrictedCommand() {
      return this.restrictedCommand;
   }

   public String getQuickjoinNotFound() {
      return this.quickjoinNotFound;
   }

   public Text getChatWaiting() {
      return this.chatWaiting;
   }

   public String getGameYouLeft() {
      return this.gameYouLeft;
   }

   public String getGameNoReservation() {
      return this.gameNoReservation;
   }

   public String getSpectatorTitle() {
      return this.spectatorTitle;
   }

   public String getSpectatorItemNoSpeed() {
      return this.spectatorItemNoSpeed;
   }

   public String getSpectatorItemSpeed1() {
      return this.spectatorItemSpeed1;
   }

   public String getSpectatorItemSpeed2() {
      return this.spectatorItemSpeed2;
   }

   public String getSpectatorItemSpeed3() {
      return this.spectatorItemSpeed3;
   }

   public String getSpectatorItemSpeed4() {
      return this.spectatorItemSpeed4;
   }

   public String getSpectatorItemTeleportOff() {
      return this.spectatorItemTeleportOff;
   }

   public String getSpectatorItemTeleportOn() {
      return this.spectatorItemTeleportOn;
   }

   public String getSpectatorNightVisionOff() {
      return this.spectatorNightVisionOff;
   }

   public String getSpectatorItemNightVisionOn() {
      return this.spectatorItemNightVisionOn;
   }

   public String getSpectatorItemFirstPersonOff() {
      return this.spectatorItemFirstPersonOff;
   }

   public String getSpectatorItemFirstPersonOn() {
      return this.spectatorItemFirstPersonOn;
   }

   public String getSpectatorNoSpeed() {
      return this.spectatorNoSpeed;
   }

   public String getSpectatorSpeed1() {
      return this.spectatorSpeed1;
   }

   public String getSpectatorSpeed2() {
      return this.spectatorSpeed2;
   }

   public String getSpectatorSpeed3() {
      return this.spectatorSpeed3;
   }

   public String getSpectatorSpeed4() {
      return this.spectatorSpeed4;
   }

   public String getSpectatorTeleportOff() {
      return this.spectatorTeleportOff;
   }

   public String getSpectatorTeleportOn() {
      return this.spectatorTeleportOn;
   }

   public String getSpectatorItemNightVisionOff() {
      return this.spectatorItemNightVisionOff;
   }

   public String getSpectatorNightVisionOn() {
      return this.spectatorNightVisionOn;
   }

   public String getSpectatorFirstPersonOff() {
      return this.spectatorFirstPersonOff;
   }

   public String getSpectatorFirstPersonOn() {
      return this.spectatorFirstPersonOn;
   }

   public String getPartyNotAvailable() {
      return this.partyNotAvailable;
   }

   public String getPartyAlreadyInAParty() {
      return this.partyAlreadyInAParty;
   }

   public String getPartyNotInYourParty() {
      return this.partyNotInYourParty;
   }

   public String getPartyNotInAParty() {
      return this.partyNotInAParty;
   }

   public String getPartyNotALeader() {
      return this.partyNotALeader;
   }

   public String getPartyKickLeaderDenied() {
      return this.partyKickLeaderDenied;
   }

   public String getPartyDisbanded() {
      return this.partyDisbanded;
   }

   public String getPartyLeft() {
      return this.partyLeft;
   }

   public Text getPartyPlayerLeft() {
      return this.partyPlayerLeft;
   }

   public String getPartyOnlyLeader() {
      return this.partyOnlyLeader;
   }

   public String getPartyKickByYou() {
      return this.partyKickByYou;
   }

   public String getPartyKickReceived() {
      return this.partyKickReceived;
   }

   public Text getPartyInvitedSent() {
      return this.partyInvitedSent;
   }

   public Text getPartyInvitedReceived() {
      return this.partyInvitedReceived;
   }

   public String getPartyInvitationNotFound() {
      return this.partyInvitationNotFound;
   }

   public String getPartyInvitationYourself() {
      return this.partyInvitationYourself;
   }

   public String getPartyInvitationAccepted() {
      return this.partyInvitationAccepted;
   }

   public Text getPartyInvitationAcceptedByPlayer() {
      return this.partyInvitationAcceptedByPlayer;
   }

   public String getPartyInvitationDenied() {
      return this.partyInvitationDenied;
   }

   public Text getPartyInvitationDeniedByPlayer() {
      return this.partyInvitationDeniedByPlayer;
   }

   public List<Text> getPartyInfo() {
      return this.partyInfo;
   }

   public String getLeaderboardNone() {
      return this.leaderboardNone;
   }

   public String getLeaderboardTimeLifetime() {
      return this.leaderboardTimeLifetime;
   }

   public String getLeaderboardTimeMonthly() {
      return this.leaderboardTimeMonthly;
   }

   public String getLeaderboardTimeWeekly() {
      return this.leaderboardTimeWeekly;
   }

   public Text getLeaderboardPosition() {
      return this.leaderboardPosition;
   }

   public String getLeaderboardNamePapiFormat() {
      return this.leaderboardNamePapiFormat;
   }

   public List<Text> getLeaderboard() {
      return this.leaderboard;
   }

   public List<Text> getToggler() {
      return this.toggler;
   }
}
