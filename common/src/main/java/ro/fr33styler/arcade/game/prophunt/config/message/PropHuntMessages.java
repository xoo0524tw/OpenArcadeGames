package ro.fr33styler.arcade.game.prophunt.config.message;

import ro.fr33styler.arcade.engine.game.config.BaseGameMessages;
import ro.fr33styler.arcade.engine.text.Text;
import ro.fr33styler.arcade.engine.text.parse.TextParser;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ro.fr33styler.arcade.api.engine.config.annotation.Setting;

public class PropHuntMessages extends BaseGameMessages {
   @Setting("display-name")
   private String displayName = Strings.colorize("Prop Hunt");
   @Setting("title-seekers-won")
   private String titleSeekersWon = Strings.colorize("&cSeekers WIN!");
   @Setting("subtitle-seekers-won")
   private String subtitleSeekersWon = Strings.colorize("&eAll Hiders have been found!");
   @Setting("title-hiders-won")
   private String titleHidersWon = Strings.colorize("&bHiders WIN!");
   @Setting("title-hiders-won-on-time")
   private String titleHidersWonOnTime = Strings.colorize("&eThe Seekers ran out of time!");
   @Setting("title-hiders-won-on-quit")
   private String titleHidersWonOnQuit = Strings.colorize("&eAll Seekers have left!");
   @Setting("title-seeker-start")
   private String titleSeekerStart = Strings.colorize("&aYou are the Seeker!");
   @Setting("subtitle-seeker-start")
   private Text subtitleSeekerStart = TextParser.parse("&aYou will be teleported in &e%grace_period%s&a!");
   @Setting("subtitle-seeker-grace-period-expired")
   private String subtitleSeekerGracePeriodExpired = Strings.colorize("&aYou can now kill the Hiders!");
   @Setting("ability-stun")
   private String abilityStun = Strings.colorize("Stun");
   @Setting("ability-camouflage")
   private String abilityCamouflage = Strings.colorize("Camouflage");
   @Setting("ability-explode")
   private String abilityExplode = Strings.colorize("Explode");
   @Setting("title-hider-start")
   private String titleHiderStart = Strings.colorize("&bROLE: HIDER");
   @Setting("subtitle-hider-start")
   private String subtitleHiderStart = Strings.colorize("&6Don't get caught by the Seeker!");
   @Setting("title-hider-killed")
   private String titleHiderKilled = Strings.colorize("&cYou are now a Seeker!");
   @Setting("subtitle-hider-killed")
   private Text subtitleHiderKilled = TextParser.parse("&a%killer% &7discovered you!");
   @Setting("subtitle-hider-grace-period-expired")
   private String subtitleHiderGracePeriodExpired = Strings.colorize("&cThe Seeker is on the loose!");
   @Setting("statistic-wins")
   private String statisticWins = Strings.colorize("Wins");
   @Setting("statistic-win-streak")
   private String statisticWinStreak = Strings.colorize("Win Streak");
   @Setting("statistic-current-win-streak")
   private String statisticCurrentWinStreak = Strings.colorize("Current Win Streak");
   @Setting("statistic-loses")
   private String statisticLoses = Strings.colorize("Loses");
   @Setting("statistic-hider-wins")
   private String statisticHiderWins = Strings.colorize("Hider Wins");
   @Setting("statistic-seeker-wins")
   private String statisticSeekerWins = Strings.colorize("Seeker Wins");
   @Setting("team-hider")
   private String teamHider = Strings.colorize("Hider");
   @Setting("team-seeker")
   private String teamSeeker = Strings.colorize("Seeker");
   @Setting("team-spectator")
   private String teamSpectator = Strings.colorize("Spectator");
   @Setting("actionBarAbility")
   private Text actionbarability = TextParser.parse("&e&lLEFT CLICK&e to use &a%ability%   &e&lRIGHT CLICK a prop to swap!");
   @Setting("actionBarAbilityCooldown")
   private Text actionbarabilitycooldown = TextParser.parse("&7LEFT CLICK to use %ability% (&c%ability_cooldown%&7) &e&lRIGHT CLICK a prop to swap!");
   @Setting("hider-discovered-by-killer")
   private Text hiderDiscoveredByKiller = TextParser.parse("&7%player% was discovered by %killer%");
   @Setting("item-prop-stick")
   private String itemPropStick = Strings.colorize("&6Prop Stick");
   @Setting("item-seeker-sword")
   private String itemSeekerSword = Strings.colorize("&cSeeker's Sword");
   @Setting("item-seeker-bow")
   private String itemSeekerBow = Strings.colorize("&cSeeker's Bow");
   @Setting("item-seeker-marking-tool")
   private String itemSeekerMarkingTool = Strings.colorize("&6Marking Tool");
   @Setting("item-seeker-marking-tool-lore")
   private List<String> itemSeekerMarkingToolLore = Strings.colorizeLines(new String[]{"&7Click to cycle marking a", "&7prop as &achecked&7,", "&csuspicious&7 or unmarked."});
   @Setting("heartbeat-1st")
   private String heartbeat1st = Strings.colorize("&c(❤)");
   @Setting("heartbeat-2nd")
   private String heartbeat2nd = Strings.colorize("&c( ❤ )");
   @Setting("mark-prop-checked")
   private String markPropChecked = Strings.colorize("&a◆ CHECKED");
   @Setting("mark-prop-suspicious")
   private String markPropSuspicious = Strings.colorize("&c◆ SUSPICIOUS");
   @Setting("marked-as-checked")
   private Text markedAsChecked = TextParser.parse("&eYou marked &a%disguise% &eas &achecked&e. Remember, Hiders can swap what they are disguised as!");
   @Setting("marked-as-suspicious")
   private Text markedAsSuspicious = TextParser.parse("&eYou marked &a%disguise% &eas &csuspicious&e. Remember, Hiders can swap what they are disguised as!");
   @Setting("marked-as-node")
   private Text markedAsNode = TextParser.parse("&eYou unmarked &a%disguise%");
   @Setting("prop-already-owned")
   private Text propAlreadyOwned = TextParser.parse("&cThat prop is already controlled by %owner%&c!");
   @Setting("prop-disguised-as")
   private Text propDisguisedAs = TextParser.parse("&aYou have disguised yourself as &e%disguise%&a!");
   @Setting("ability-exploded-used-on-you")
   private Text abilityExplodedUsedOnYou = TextParser.parse("&7%player% &cused &eExplode&c on you!");
   @Setting("ability-exploded-used-by-you")
   private String abilityExplodedUsedByYou = Strings.colorize("&aYou used &eExplode&a!");
   @Setting("ability-exploded-no-hit")
   private String abilityExplodedNoHit = Strings.colorize("&cYou did not hit any Seekers with Explode!");
   @Setting("ability-exploded-you-hit")
   private Text abilityExplodedYouHit = TextParser.parse("&aYou hit &c%hit%&a with &eExplode&a!");
   @Setting("ability-stun-used-on-you")
   private Text abilityStunUsedOnYou = TextParser.parse("&7%player% &cused &eStun&c on you!");
   @Setting("ability-stunned-for")
   private String abilityStunnedFor = Strings.colorize("&cYou have been stunned for &e3s&c!");
   @Setting("ability-stun-used-by-you")
   private String abilityStunUsedByYou = Strings.colorize("&aYou used &eStun&a!");
   @Setting("ability-stun-no-hit")
   private String abilityStunNoHit = Strings.colorize("&cYou did not hit any Seekers with Stun!");
   @Setting("ability-stun-you-hit")
   private Text abilityStunYouHit = TextParser.parse("&aYou hit &c%hit%&a with &eStun&a!");
   @Setting("ability-cooldown")
   private Text abilityCooldown = TextParser.parse("&cPlease wait &e%ability_cooldown%s&c before using &e%ability%&c!");
   @Setting("hider-grace-period-timer")
   private Text hiderGracePeriodTimer = TextParser.parse("&cThe Seeker will be released in &e%grace_period%s&c!");
   @Setting("hider-ability-explode-lore")
   private List<String> hiderAbilityExplodeLore = Strings.colorizeLines(
      new String[]{
         "&7Ability: &aExplode",
         "  &8▪ &7Knockback nearby Seekers by",
         "    &7exploding in place.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-ability-camouflage-lore")
   private List<String> hiderAbilityCamouflageLore = Strings.colorizeLines(
      new String[]{
         "&7Ability: &aCamouflage",
         "  &8▪ &7Blend in with the map by",
         "    &7temporarily turning yourself",
         "    &7into the block you are disguised",
         "    &7as.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-ability-stun-lore")
   private List<String> hiderAbilityStunLore = Strings.colorizeLines(
      new String[]{
         "&7Ability: &aStun",
         "  &8▪ &7Stun nearby Seekers, temporarily",
         "    &7preventing them from moving and",
         "    &7hitting Hiders.",
         "    &7as.",
         " ",
         "&eLEFT CLICK &7to use your ability.",
         "&eRIGHT CLICK &7a prop to swap with it."
      }
   );
   @Setting("hider-start")
   private List<Text> hiderStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lProp Hunt",
         " ",
         "  &b&lYou are a &a&lHIDER&b&l!",
         " ",
         "  &eDon't get caught by the Seeker!",
         "  &eRight click a prop to swap places.",
         " ",
         "  &eLeft click to use your ability!",
         " ",
         "&a%line%",
         "&aYou are disguised as &e%disguise%&a! Right click other props to swap disguises!",
         "&eThe seeker will be released in 20s! Find a good hiding spot or swap with other props on the map!"
      }
   );
   @Setting("seeker-start")
   private List<Text> seekerStart = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "     &lProp Hunt",
         " ",
         "  &b&lYou are the &c&lSEEKER&b&l!",
         " ",
         "  &eFind and kill all the Hiders to win the game!",
         "  &eBeware of Hiders' tricks!",
         " ",
         "&a%line%",
         "&aYou were chosen as the &cSeeker&a!",
         "&aAfter &e20s&a, you will be teleported into the game. Kill all Hiders to win!"
      }
   );
   @Setting("ending-top")
   private List<Text> endingTop = TextParser.parseAll(
      new String[]{
         "&a%line%",
         "    &lProp Hunt",
         " ",
         "  &lWinner: %winner_color%&l%winner%",
         "",
         "<FIRST=  &e&l1st Killer&f: %first% &7(&6%first_kills%&7)#>",
         "<SECOND=  &6&l2nd Killer&f: %second% &7(&6%second_kills%&7)#>",
         "<THIRD=  &c&l3rd Killer&f: %third% &7(&6%third_kills%&7)#>",
         " ",
         "&a%line%"
      }
   );
   @Setting("sidebar-playing")
   private List<Text> sidebarPlaying = TextParser.parseAll(
      new String[]{
         "&7%month%/%day%/%year%",
         " ",
         "Role: %team_color%%team%",
         "<SEEKER=#Disguise: &a%disguise%>",
         " ",
         "Time Left: &a%time_left%",
         " ",
         "Hiders Left: &b%hiders_alive%",
         "Seekers Left: &b%seekers_alive%",
         " ",
         "<SEEKER=Kills: &a%kills%#>",
         "<SEEKER= #>",
         "&ewww.spigotmc.org"
      }
   );
   @Setting("material-names")
   private Map<String, String> materialNames = new HashMap<>(
      Map.ofEntries(
         Map.entry("IRON_SWORD", "Iron Sword"),
         Map.entry("DIAMOND_SWORD", "Diamond Sword"),
         Map.entry("IRON_PICKAXE", "Iron Pickaxe"),
         Map.entry("DIAMOND_PICKAXE", "Diamond Pickaxe"),
         Map.entry("IRON_AXE", "Iron Axe"),
         Map.entry("DIAMOND_AXE", "Diamond Axe"),
         Map.entry("IRON_HOE", "Iron Hoe"),
         Map.entry("DIAMOND_HOE", "Diamond Hoe"),
         Map.entry("STICK", "Stick"),
         Map.entry("TNT", "TNT"),
         Map.entry("FURNACE", "Furnace"),
         Map.entry("BOOKSHELF", "Bookshelf"),
         Map.entry("COAL_ORE", "Coal Ore"),
         Map.entry("OAK_LOG", "Oak Log"),
         Map.entry("OAK_PLANKS", "Oak Planks"),
         Map.entry("JUNGLE_LOG", "Jungle Log"),
         Map.entry("JUNGLE_PLANKS", "Jungle Planks"),
         Map.entry("DARK_OAK_LOG", "Dark Oak Log"),
         Map.entry("DARK_OAK_PLANKS", "Dark Oak Planks"),
         Map.entry("NOTE_BLOCK", "Note Block"),
         Map.entry("HAY_BLOCK", "Hay Block"),
         Map.entry("EMERALD_BLOCK", "Emerald Block"),
         Map.entry("CRAFTING_TABLE", "Crafting Table"),
         Map.entry("ENCHANTING_TABLE", "Enchanting Table")
      )
   );

   public PropHuntMessages() {
      this.chatInGame = TextParser.parse("%team_color%[%team%] &7%player%&f: %message%");
      this.statisticsView = TextParser.parseAll(
         new String[]{
            "  ",
            "   &l%display_name% Statistics",
            "  ",
            " Wins&a: %wins%",
            " Loses&a: %loses%",
            " Played&a: %played%",
            " Hider Wins&a: %hider_wins%",
            " Seeker Wins&a: %seeker_wins%",
            " "
         }
      );
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public String getTitleSeekersWon() {
      return this.titleSeekersWon;
   }

   public String getSubtitleSeekersWon() {
      return this.subtitleSeekersWon;
   }

   public String getSubtitleSeekerGracePeriodExpired() {
      return this.subtitleSeekerGracePeriodExpired;
   }

   public String getAbilityStun() {
      return this.abilityStun;
   }

   public String getAbilityCamouflage() {
      return this.abilityCamouflage;
   }

   public String getAbilityExplode() {
      return this.abilityExplode;
   }

   public String getTitleHidersWon() {
      return this.titleHidersWon;
   }

   public String getTitleHidersWonOnTime() {
      return this.titleHidersWonOnTime;
   }

   public String getTitleHidersWonOnQuit() {
      return this.titleHidersWonOnQuit;
   }

   public String getTitleSeekerStart() {
      return this.titleSeekerStart;
   }

   public Text getSubtitleSeekerStart() {
      return this.subtitleSeekerStart;
   }

   public String getTitleHiderStart() {
      return this.titleHiderStart;
   }

   public String getSubtitleHiderStart() {
      return this.subtitleHiderStart;
   }

   public String getTitleHiderKilled() {
      return this.titleHiderKilled;
   }

   public Text getSubtitleHiderKilled() {
      return this.subtitleHiderKilled;
   }

   public String getSubtitleHiderGracePeriodExpired() {
      return this.subtitleHiderGracePeriodExpired;
   }

   public String getStatisticWins() {
      return this.statisticWins;
   }

   public String getStatisticWinStreak() {
      return this.statisticWinStreak;
   }

   public String getStatisticCurrentWinStreak() {
      return this.statisticCurrentWinStreak;
   }

   public String getStatisticLoses() {
      return this.statisticLoses;
   }

   public String getStatisticHiderWins() {
      return this.statisticHiderWins;
   }

   public String getStatisticSeekerWins() {
      return this.statisticSeekerWins;
   }

   public String getTeamHider() {
      return this.teamHider;
   }

   public String getTeamSeeker() {
      return this.teamSeeker;
   }

   public String getTeamSpectator() {
      return this.teamSpectator;
   }

   public Text getActionbarability() {
      return this.actionbarability;
   }

   public Text getActionbarabilitycooldown() {
      return this.actionbarabilitycooldown;
   }

   public Text getHiderDiscoveredByKiller() {
      return this.hiderDiscoveredByKiller;
   }

   public String getItemPropStick() {
      return this.itemPropStick;
   }

   public String getItemSeekerSword() {
      return this.itemSeekerSword;
   }

   public String getItemSeekerBow() {
      return this.itemSeekerBow;
   }

   public String getItemSeekerMarkingTool() {
      return this.itemSeekerMarkingTool;
   }

   public List<String> getItemSeekerMarkingToolLore() {
      return this.itemSeekerMarkingToolLore;
   }

   public String getHeartbeat1st() {
      return this.heartbeat1st;
   }

   public String getHeartbeat2nd() {
      return this.heartbeat2nd;
   }

   public String getMarkPropChecked() {
      return this.markPropChecked;
   }

   public String getMarkPropSuspicious() {
      return this.markPropSuspicious;
   }

   public Text getMarkedAsChecked() {
      return this.markedAsChecked;
   }

   public Text getMarkedAsSuspicious() {
      return this.markedAsSuspicious;
   }

   public Text getMarkedAsNode() {
      return this.markedAsNode;
   }

   public Text getPropAlreadyOwned() {
      return this.propAlreadyOwned;
   }

   public Text getPropDisguisedAs() {
      return this.propDisguisedAs;
   }

   public Text getAbilityExplodedUsedOnYou() {
      return this.abilityExplodedUsedOnYou;
   }

   public String getAbilityExplodedUsedByYou() {
      return this.abilityExplodedUsedByYou;
   }

   public String getAbilityExplodedNoHit() {
      return this.abilityExplodedNoHit;
   }

   public Text getAbilityExplodedYouHit() {
      return this.abilityExplodedYouHit;
   }

   public Text getAbilityStunUsedOnYou() {
      return this.abilityStunUsedOnYou;
   }

   public String getAbilityStunnedFor() {
      return this.abilityStunnedFor;
   }

   public String getAbilityStunUsedByYou() {
      return this.abilityStunUsedByYou;
   }

   public String getAbilityStunNoHit() {
      return this.abilityStunNoHit;
   }

   public Text getAbilityStunYouHit() {
      return this.abilityStunYouHit;
   }

   public Text getAbilityCooldown() {
      return this.abilityCooldown;
   }

   public Text getHiderGracePeriodTimer() {
      return this.hiderGracePeriodTimer;
   }

   public List<String> getHiderAbilityExplodeLore() {
      return this.hiderAbilityExplodeLore;
   }

   public List<String> getHiderAbilityCamouflageLore() {
      return this.hiderAbilityCamouflageLore;
   }

   public List<String> getHiderAbilityStunLore() {
      return this.hiderAbilityStunLore;
   }

   public List<Text> getHiderStart() {
      return this.hiderStart;
   }

   public List<Text> getSeekerStart() {
      return this.seekerStart;
   }

   public List<Text> getEndingTop() {
      return this.endingTop;
   }

   public List<Text> getSidebarPlaying() {
      return this.sidebarPlaying;
   }

   public Map<String, String> getMaterialNames() {
      return this.materialNames;
   }
}
