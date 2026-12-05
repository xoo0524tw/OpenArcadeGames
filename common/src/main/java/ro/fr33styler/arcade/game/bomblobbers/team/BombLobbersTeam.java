package ro.fr33styler.arcade.game.bomblobbers.team;

import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.scoreboard.ScoreboardTeam;
import ro.fr33styler.arcade.game.bomblobbers.BombLobbersGame;
import ro.fr33styler.arcade.game.bomblobbers.config.BombLobbersTeamSettings;
import ro.fr33styler.arcade.game.bomblobbers.player.BombLobbersGamer;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.TeamRule;

public class BombLobbersTeam {
   private final BombLobbersTeamColor teamColor;
   private final ScoreboardTeam scoreboardTeam;
   private final BombLobbersGame game;
   private final BombLobbersTeamSettings settings;
   private final List<BombLobbersGamer> list = new ArrayList<>();

   public BombLobbersTeam(BombLobbersGame game2, BombLobbersTeamColor teamColor2) {
      this.game = game2;
      this.teamColor = teamColor2;
      this.scoreboardTeam = game2.getScoreboard().createTeam(teamColor2.a(game2.getMessages()));
      this.scoreboardTeam.setColor(teamColor2.getChatColor());
      this.scoreboardTeam.setCollisionRule(TeamRule.FOR_OTHER_TEAMS);
      this.settings = teamColor2.a(game2.getMap());
   }

   public int a() {
      return this.game.getTeam() == this ? 0 : 1;
   }

   public BombLobbersTeamColor getTeamColor() {
      return this.teamColor;
   }

   public String c() {
      return this.teamColor.a(this.game.getMessages());
   }

   public BombLobbersTeamSettings getSettings() {
      return this.settings;
   }

   public ScoreboardTeam getScoreboardTeam() {
      return this.scoreboardTeam;
   }

   public int f() {
      int index = 0;

      for (BombLobbersGamer bombLobbersGamer : this.list) {
         if (!bombLobbersGamer.f()) {
            index++;
         }
      }

      return index;
   }

   public List<BombLobbersGamer> getList() {
      return this.list;
   }

   public void h() {
      int index = 0;

      for (BombLobbersGamer bombLobbersGamer : this.list) {
         bombLobbersGamer.setTeam(this);
         bombLobbersGamer.playSound(ArcadeSound.NOTE_PLING, 1.0F, 2.0F);
         this.scoreboardTeam.addEntry(bombLobbersGamer.getName());
         bombLobbersGamer.a((Location)this.settings.getSpawns().get(index++ % this.settings.getSpawns().size()));
         bombLobbersGamer.o();
         Player player = bombLobbersGamer.toPlayer();
         player.getInventory().setHelmet(new ItemBuilder(Material.LEATHER_HELMET).setLeatherColor(this.teamColor.getColor()).build());
         player.getInventory().setChestplate(new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherColor(this.teamColor.getColor()).build());
         player.getInventory().setItem(8, new ItemBuilder(Material.LEATHER_CHESTPLATE).setLeatherColor(this.teamColor.getColor()).setDisplayName(this.teamColor.getChatColor() + this.teamColor.a(this.game.getMessages())).build());
         bombLobbersGamer.playSound(ArcadeSound.NOTE_PLING, 2.0F, 2.0F);
         index++;
      }
   }

   public void i() {
      this.scoreboardTeam.clearEntries();
      this.list.clear();
   }
}
