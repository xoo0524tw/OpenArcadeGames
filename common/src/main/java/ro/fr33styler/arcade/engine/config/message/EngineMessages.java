package ro.fr33styler.arcade.engine.config.message;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public class EngineMessages implements Configuration {
   @Setting("command-no-permission")
   private String commandNoPermission = Strings.a("&cYou're not allowed to use this command!");
   @Setting("restricted-command")
   private String restrictedCommand = Strings.a("&cYou can't use commands while in game!");
   @Setting("quickjoin-not-found")
   private String quickjoinNotFound = Strings.a("&cNo game found!");
   @Setting("quickjoin-started-not-found")
   private String quickjoinStartedNotFound = Strings.a("&cThere are no in-progress games with room! Try joining a new game!");
   @Setting("chat-waiting")
   private Text chatWaiting = TextParser.a("&7%player%&f: %message%");
   @Setting("game-you-left")
   private String gameYouLeft = Strings.a("&cYou left the game!");
   @Setting("game-no-reservation")
   private String gameNoReservation = Strings.a("&cNo reservation found!");
   @Setting("spectator-title")
   private String spectatorTitle = Strings.a("Spectator settings");
   @Setting("spectator-item-no-speed")
   private String spectatorItemNoSpeed = Strings.a("&aNo speed");
   @Setting("spectator-item-speed-1")
   private String spectatorItemSpeed1 = Strings.a("&aSpeed 1");
   @Setting("spectator-item-speed-2")
   private String spectatorItemSpeed2 = Strings.a("&aSpeed 2");
   @Setting("spectator-item-speed-3")
   private String spectatorItemSpeed3 = Strings.a("&aSpeed 3");
   @Setting("spectator-item-speed-4")
   private String spectatorItemSpeed4 = Strings.a("&aSpeed 4");
   @Setting("spectator-item-teleport-on")
   private String spectatorItemTeleportOn = Strings.a("&aEnable Auto Teleport");
   @Setting("spectator-item-teleport-off")
   private String spectatorItemTeleportOff = Strings.a("&cDisable Auto Teleport");
   @Setting("spectator-item-night-vision-on")
   private String spectatorItemNightVisionOn = Strings.a("&aEnable Night Vision");
   @Setting("spectator-item-night-vision-off")
   private String spectatorItemNightVisionOff = Strings.a("&cDisable Night Vision");
   @Setting("spectator-item-first-person-on")
   private String spectatorItemFirstPersonOn = Strings.a("&aEnable First Person");
   @Setting("spectator-item-first-person-off")
   private String spectatorItemFirstPersonOff = Strings.a("&cDisable First Person");
   @Setting("spectator-no-speed")
   private String spectatorNoSpeed = Strings.a("&cYou no longer have any speed effects!");
   @Setting("spectator-speed-1")
   private String spectatorSpeed1 = Strings.a("&aYou now have Speed 1");
   @Setting("spectator-speed-2")
   private String spectatorSpeed2 = Strings.a("&aYou now have Speed 2");
   @Setting("spectator-speed-3")
   private String spectatorSpeed3 = Strings.a("&aYou now have Speed 3");
   @Setting("spectator-speed-4")
   private String spectatorSpeed4 = Strings.a("&aYou now have Speed 4");
   @Setting("spectator-teleport-on")
   private String spectatorTeleportOn = Strings.a("&aOnce you select a player using your compass, it will auto teleport you to them!");
   @Setting("spectator-teleport-off")
   private String spectatorTeleportOff = Strings.a("&cYou will no longer auto teleport to targets!");
   @Setting("spectator-night-vision-on")
   private String spectatorNightVisionOn = Strings.a("&aYou now have night vision!");
   @Setting("spectator-night-vision-off")
   private String spectatorNightVisionOff = Strings.a("&cYou no longer have night vision!");
   @Setting("spectator-first-person-on")
   private String spectatorFirstPersonOn = Strings.a("&aYou will now by default use First Person spectating!");
   @Setting("spectator-first-person-off")
   private String spectatorFirstPersonOff = Strings.a("&cYou will now by default use Third Person spectating!");
   @Setting("party-not-available")
   private String partyNotAvailable = Strings.a("&cThe party is not available!");
   @Setting("party-already-in-a-party")
   private String partyAlreadyInAParty = Strings.a("&cPlayer is already in a party!");
   @Setting("party-not-in-a-party")
   private String partyNotInAParty = Strings.a("&cPlayer is not in a party!");
   @Setting("party-not-in-your-party")
   private String partyNotInYourParty = Strings.a("&cThe player is not in your party!");
   @Setting("party-not-a-leader")
   private String partyNotALeader = Strings.a("&cYou are not the leader of this party!");
   @Setting("party-kick-leader-denied")
   private String partyKickLeaderDenied = Strings.a("&cThe party leader cannot be kicked.");
   @Setting("party-disbanded")
   private String partyDisbanded = Strings.a("&aThe party has been disbanded!");
   @Setting("party-left")
   private String partyLeft = Strings.a("&aYou left the party!");
   @Setting("party-player-left")
   private Text partyPlayerLeft = TextParser.a("&a%player% &eleft the party!");
   @Setting("party-only-leader")
   private String partyOnlyLeader = Strings.a("&cOnly the party leader can join games!");
   @Setting("party-kick-by-you")
   private String partyKickByYou = Strings.a("&aThe player has been kicked from your party!");
   @Setting("party-kick-received")
   private String partyKickReceived = Strings.a("&aYou have been kicked from this party!");
   @Setting("party-invited-sent")
   private Text partyInvitedSent = TextParser.a("&eYou've invited &a%player% &eto the party!");
   @Setting("party-invited-received")
   private Text partyInvitedReceived = TextParser.a("&eYou've been invited to &a%player%&e's party!");
   @Setting("party-invitation-not-found")
   private String partyInvitationNotFound = Strings.a("&cYou have not been invited by this party!");
   @Setting("party-invitation-yourself")
   private String partyInvitationYourself = Strings.a("&cYou can't invite yourself!");
   @Setting("party-invitation-accepted")
   private String partyInvitationAccepted = Strings.a("&aYou've accepted the party invitation!");
   @Setting("party-invitation-accepted-by-player")
   private Text partyInvitationAcceptedByPlayer = TextParser.a("&a%player% &ehas joined the party!");
   @Setting("party-invitation-denied")
   private String partyInvitationDenied = Strings.a("&aYou've denied the party invitation!");
   @Setting("party-invitation-denied-by-player")
   private Text partyInvitationDeniedByPlayer = TextParser.a("&a%player% &chas denied the party invitation!");
   @Setting("party-info")
   private List<Text> partyInfo = TextParser.a(new String[]{"&eParty Info: ", "&cOwner: &a%owner%", "&3Members (&f%amount%&3): &a%members%"});
   @Setting("leaderboard-none")
   private String leaderboardNone = "None";
   @Setting("leaderboard-time-lifetime")
   private String leaderboardTimeLifetime = "Lifetime";
   @Setting("leaderboard-time-monthly")
   private String leaderboardTimeMonthly = "Monthly";
   @Setting("leaderboard-time-weekly")
   private String leaderboardTimeWeekly = "Weekly";
   @Setting("leaderboard-position")
   private Text leaderboardPosition = TextParser.a("&aShowing &b&l%position%&a positions!");
   @Setting("leaderboard-name-papi-format")
   private String leaderboardNamePapiFormat = Strings.a("%name%");
   @Setting("leaderboard")
   private List<Text> leaderboard = TextParser.a(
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
   private List<Text> toggler = TextParser.a(new String[]{"&b&l&nClick to toggle!", "&a&l%mode_1%", "&7%mode_2%", "&7%mode_3%"});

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
