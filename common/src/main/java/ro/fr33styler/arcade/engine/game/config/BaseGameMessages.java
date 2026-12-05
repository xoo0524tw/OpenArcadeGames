package ro.fr33styler.arcade.engine.game.config;

import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.List;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;
import ro.fr33styler.arcade.api.engine.config.serialize.Configuration;

public abstract class BaseGameMessages implements Configuration {
   @Setting("game-start-countdown")
   private Text gameStartCountdown = TextParser.parse("&eThe game starts in &c%countdown_formatted%&e seconds.");
   @Setting("game-start-actionbar")
   public Text gameStartActionbar = TextParser.parse("%countdown_formatted%");
   @Setting("game-start-cancelled")
   private String gameStartCancelled = Strings.colorize("&cWe don't have enough players! Start cancelled.");
   @Setting("game-player-prefix")
   private String gamePlayerPrefix = Strings.colorize("");
   @Setting("game-phase-waiting")
   private String gamePhaseWaiting = Strings.colorize("WAITING");
   @Setting("game-phase-playing")
   private String gamePhasePlaying = Strings.colorize("PLAYING");
   @Setting("game-phase-ending")
   private String gamePhaseEnding = Strings.colorize("ENDING");
   @Setting("game-phase-resetting")
   private String gamePhaseResetting = Strings.colorize("RESETTING");
   @Setting("game-broadcast-join")
   private Text gameBroadcastJoin = TextParser.parse("&7%player%&e has joined. (&b%players%&e/&b%max_players%&e)");
   @Setting("game-broadcast-leave")
   private Text gameBroadcastLeave = TextParser.parse("&7%player%&e has quit.");
   @Setting("auto-join-send-to-server")
   private Text autoJoinSendToServer = TextParser.parse("&aSending you to %id%@%server_name%");
   @Setting("map-selector-no-permission")
   private String mapSelectorNoPermission = Strings.colorize("&cYou do not have permission to view the map selector!");
   @Setting("join-arenas-name")
   private String joinArenasName = Strings.colorize("Arenas");
   @Setting("join-arenas-page-name")
   private Text joinArenasPageName = TextParser.parse("Arenas (Page %page%)");
   @Setting("join-arenas-change-page-name")
   private Text joinArenasChangePageName = TextParser.parse("Arenas (Page %page%)");
   @Setting("join-arenas-go-back")
   private String joinArenasGoBack = Strings.colorize("&aGo back");
   @Setting("join-arenas-arena-name")
   private Text joinArenasArenaName = TextParser.parse("&a%name%");
   @Setting("join-arenas-arena-lore")
   private List<Text> joinArenasArenaLore = TextParser.parseAll(new String[]{"&8%mode%", " ", "&e%players%&7/&e%maximum%", "&aClick to join!"});
   @Setting("spectator-teleporter-name")
   private String spectatorTeleporterName = Strings.colorize("Teleporter");
   @Setting("spectator-teleporter-page-name")
   private Text spectatorTeleporterPageName = TextParser.parse("Teleporter (Page %page%)");
   @Setting("spectator-teleporter-change-page-name")
   private Text spectatorTeleporterChangePageName = TextParser.parse("Teleporter (Page %page%)");
   @Setting("spectator-target-name")
   private Text spectatorTargetName = TextParser.parse("&7%player%");
   @Setting("spectator-target-lore")
   protected List<Text> spectatorTargetLore = new ArrayList<>(List.of(TextParser.parse("&7Left-click to spectate")));
   @Setting("spectator-target")
   private Text spectatorTarget = TextParser.parse("Target: &a&l%player% &aLEFT CLICK for menu  &cSNEAK to exit");
   @Setting("spectator-target-first-person")
   private Text spectatorTargetFirstPerson = TextParser.parse("Target: &a&l%player% &fDistance: &a&l%distance%");
   @Setting("spectator-spectate-exit-title")
   private String spectatorSpectateExitTitle = Strings.colorize("&eExiting Spectator mode");
   @Setting("spectator-spectate-title")
   private Text spectatorSpectateTitle = TextParser.parse("&aSpectating &b%player%");
   @Setting("spectator-spectate-subtitle")
   private Text spectatorSpectateSubtitle = TextParser.parse("&aLEFT CLICK for menu  &cSNEAK to exit");
   @Setting("statistics-not-found")
   private String statisticsNotFound = Strings.colorize("&cPlayer statistics not found!");
   @Setting("statistics-view")
   protected List<Text> statisticsView = TextParser.parseAll(
      new String[]{"  ", "   &l%display_name% Statistics", "  ", " Wins&a: %wins%", " Loses&a: %loses%", " Played&a: %played%", " "}
   );
   @Setting("join-already-in-game")
   private String joinAlreadyInGame = Strings.colorize("&cYou're already in a game!");
   @Setting("join-game-is-private")
   private String joinGameIsPrivate = Strings.colorize("&cThis game is private!");
   @Setting("join-is-full")
   private String joinIsFull = Strings.colorize("&cThe game is full!");
   @Setting("join-is-started")
   private String joinIsStarted = Strings.colorize("&cThe game is already started!");
   @Setting("join-is-not-started")
   private String joinIsNotStarted = Strings.colorize("&cThe game must be started!");
   @Setting("join-not-found")
   private String joinNotFound = Strings.colorize("&cGame not found!");
   @Setting("join-gui-name")
   private Text joinGuiName = TextParser.parse("Play %display_name%");
   @Setting("join-gui-quick-join-name")
   private Text joinGuiQuickJoinName = TextParser.parse("&a%display_name%");
   @Setting("join-gui-quick-join-lore")
   private List<Text> joinGuiQuickJoinLore = TextParser.parseAll(new String[]{"&7Play a game of %display_name%.", " ", "&eClick to play!"});
   @Setting("join-gui-map-selector-name")
   private Text joinGuiMapSelectorName = TextParser.parse("&aMap Selector (%display_name%)");
   @Setting("join-gui-map-selector-lore")
   private List<Text> joinGuiMapSelectorLore = TextParser.parseAll(new String[]{"&7Pick which map you want to play from", "&7a list of available games.", " ", "&eClick to browse!"});
   @Setting("join-gui-close")
   private String joinGuiClose = Strings.colorize("&cClose");
   @Setting("join-gui-rejoin-name")
   private String joinGuiRejoinName = Strings.colorize("&cClick here to rejoin!");
   @Setting("join-gui-rejoin-lore")
   private List<String> joinGuiRejoinLore = Strings.colorizeLines(new String[]{"&7Click here to rejoin your game if", "&7you have been disconnected from it."});
   @Setting("item-settings")
   private String itemSettings = Strings.colorize("&a&lTeleporter &7(Right Click)");
   @Setting("item-spectator-settings")
   private String itemSpectatorSettings = Strings.colorize("&b&lSpectator Settings &7(Right Click)");
   @Setting("item-play-again")
   private String itemPlayAgain = Strings.colorize("&b&lPlay Again &7(Right Click)");
   @Setting("item-leave")
   private String itemLeave = Strings.colorize("&c&lReturn to Lobby &7(Right Click)");
   @Setting("rejoin")
   private String rejoin = Strings.colorize("&cNo game to rejoin. This usually happens when the last game you played has already ended and is nothing to worry about.");
   @Setting("chat-in-game")
   protected Text chatInGame = TextParser.parse("&7%player%&f: %message%");
   @Setting("chat-in-game-spectator")
   private Text chatInGameSpectator = TextParser.parse("&6[SPECTATOR] &7%player%&f: %message%");
   @Setting("sidebar-waiting-title")
   private Text sidebarWaitingTitle = TextParser.parse("&e&l%display_name%");
   @Setting("sidebar-waiting")
   protected List<Text> sidebarWaiting = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year% &8%id%",
         " ",
         "Map: &a%map%",
         "Players: &a%players%/%max_players%",
         " ",
         "Starting in &a%countdown%&f <STARTING=to#if>",
         "<STARTING=allow time for#&a%required%&f more players join>",
         "<STARTING=additional players#>",
         " ",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("npc")
   private List<Text> npc = TextParser.parseAll(new String[]{"&e&lCLICK TO PLAY", "&b%display_name%", "&e&l%players% Players"});
   @Setting("join-signs")
   private List<Text> joinSigns = TextParser.parseAll(new String[]{"&2&l%display_name%", "%name%", "&5• &f&l%phase% &5•", "&c»&e&l%players%/%maximum%&c«"});
   @Setting("quick-join-signs")
   private List<Text> quickJoinSigns = TextParser.parseAll(new String[]{"&2&l%display_name%", "Quick Join", "&e&l%players% Players"});

   public abstract String getDisplayName();

   public Text getGameStartCountdown() {
      return this.gameStartCountdown;
   }

   public Text getGameStartActionbar() {
      return this.gameStartActionbar;
   }

   public String getGameStartCancelled() {
      return this.gameStartCancelled;
   }

   public String getGamePlayerPrefix() {
      return this.gamePlayerPrefix;
   }

   public String getGamePhaseWaiting() {
      return this.gamePhaseWaiting;
   }

   public String getGamePhasePlaying() {
      return this.gamePhasePlaying;
   }

   public String getGamePhaseEnding() {
      return this.gamePhaseEnding;
   }

   public String getGamePhaseResetting() {
      return this.gamePhaseResetting;
   }

   public Text getGameBroadcastJoin() {
      return this.gameBroadcastJoin;
   }

   public Text getGameBroadcastLeave() {
      return this.gameBroadcastLeave;
   }

   public Text getAutoJoinSendToServer() {
      return this.autoJoinSendToServer;
   }

   public String getMapSelectorNoPermission() {
      return this.mapSelectorNoPermission;
   }

   public String getJoinArenasName() {
      return this.joinArenasName;
   }

   public Text getJoinArenasPageName() {
      return this.joinArenasPageName;
   }

   public Text getJoinArenasChangePageName() {
      return this.joinArenasChangePageName;
   }

   public String getJoinArenasGoBack() {
      return this.joinArenasGoBack;
   }

   public Text getJoinArenasArenaName() {
      return this.joinArenasArenaName;
   }

   public List<Text> getJoinArenasArenaLore() {
      return this.joinArenasArenaLore;
   }

   public String getSpectatorTeleporterName() {
      return this.spectatorTeleporterName;
   }

   public Text getSpectatorTeleporterPageName() {
      return this.spectatorTeleporterPageName;
   }

   public Text getSpectatorTeleporterChangePageName() {
      return this.spectatorTeleporterChangePageName;
   }

   public Text getSpectatorTargetName() {
      return this.spectatorTargetName;
   }

   public List<Text> getSpectatorTargetLore() {
      return this.spectatorTargetLore;
   }

   public Text getSpectatorTarget() {
      return this.spectatorTarget;
   }

   public Text getSpectatorTargetFirstPerson() {
      return this.spectatorTargetFirstPerson;
   }

   public String getSpectatorSpectateExitTitle() {
      return this.spectatorSpectateExitTitle;
   }

   public Text getSpectatorSpectateTitle() {
      return this.spectatorSpectateTitle;
   }

   public Text getSpectatorSpectateSubtitle() {
      return this.spectatorSpectateSubtitle;
   }

   public String getStatisticsNotFound() {
      return this.statisticsNotFound;
   }

   public List<Text> getStatisticsView() {
      return this.statisticsView;
   }

   public String getJoinAlreadyInGame() {
      return this.joinAlreadyInGame;
   }

   public String getJoinGameIsPrivate() {
      return this.joinGameIsPrivate;
   }

   public String getJoinIsFull() {
      return this.joinIsFull;
   }

   public String getJoinIsStarted() {
      return this.joinIsStarted;
   }

   public String getJoinIsNotStarted() {
      return this.joinIsNotStarted;
   }

   public String getJoinNotFound() {
      return this.joinNotFound;
   }

   public Text getJoinGuiName() {
      return this.joinGuiName;
   }

   public Text getJoinGuiQuickJoinName() {
      return this.joinGuiQuickJoinName;
   }

   public List<Text> getJoinGuiQuickJoinLore() {
      return this.joinGuiQuickJoinLore;
   }

   public Text getJoinGuiMapSelectorName() {
      return this.joinGuiMapSelectorName;
   }

   public List<Text> getJoinGuiMapSelectorLore() {
      return this.joinGuiMapSelectorLore;
   }

   public String getJoinGuiClose() {
      return this.joinGuiClose;
   }

   public String getJoinGuiRejoinName() {
      return this.joinGuiRejoinName;
   }

   public List<String> getJoinGuiRejoinLore() {
      return this.joinGuiRejoinLore;
   }

   public String getItemSettings() {
      return this.itemSettings;
   }

   public String getItemSpectatorSettings() {
      return this.itemSpectatorSettings;
   }

   public String getItemPlayAgain() {
      return this.itemPlayAgain;
   }

   public String getItemLeave() {
      return this.itemLeave;
   }

   public Text getSidebarWaitingTitle() {
      return this.sidebarWaitingTitle;
   }

   public String getRejoin() {
      return this.rejoin;
   }

   public Text getChatInGame() {
      return this.chatInGame;
   }

   public Text getChatInGameSpectator() {
      return this.chatInGameSpectator;
   }

   public List<Text> getSidebarWaiting() {
      return this.sidebarWaiting;
   }

   public List<Text> getNpc() {
      return this.npc;
   }

   public List<Text> getJoinSigns() {
      return this.joinSigns;
   }

   public List<Text> getQuickJoinSigns() {
      return this.quickJoinSigns;
   }
}
