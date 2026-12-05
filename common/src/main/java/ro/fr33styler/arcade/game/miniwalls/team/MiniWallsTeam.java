package ro.fr33styler.arcade.game.miniwalls.team;

import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKit;
import ro.fr33styler.arcade.game.miniwalls.player.MiniWallsGamer;

import org.bukkit.inventory.ItemStack;

public class MiniWallsTeam implements MiniWallsTeamMember {
   private final MiniWallsTeamContext teamContext;
   private int wins;
   private int loses;
   private final int deaths;
   private final int kills;
   private final int finalKills;
   private final int arrowsShot;
   private final int witherDamage;
   private final int withersKilled;
   private final MiniWallsKit kit;
   private final MiniWallsKit selectedKit;
   private final ItemStack[] savedInventoryContents;
   private final ItemStack[] savedArmorContents;

   public MiniWallsTeam(MiniWallsGamer miniWallsGamer) {
      this.teamContext = miniWallsGamer.getTeamContext();
      this.kit = miniWallsGamer.getSelectedKit();
      this.selectedKit = miniWallsGamer.getKit();
      this.savedInventoryContents = miniWallsGamer.getSavedInventoryContents();
      this.savedArmorContents = miniWallsGamer.getSavedArmorContents();
      this.wins = miniWallsGamer.getWins();
      this.loses = miniWallsGamer.getLoses();
      this.deaths = miniWallsGamer.getDeaths();
      this.kills = miniWallsGamer.getKills();
      this.finalKills = miniWallsGamer.getFinalKills();
      this.arrowsShot = miniWallsGamer.getArrowsShot();
      this.witherDamage = miniWallsGamer.getWitherDamage();
      this.withersKilled = miniWallsGamer.getWithersKilled();
   }

   public MiniWallsTeamContext getTeamContext() {
      return this.teamContext;
   }

   public int getWins() {
      return this.wins;
   }

   public void setWins(int index) {
      this.wins = index;
   }

   public int getLoses() {
      return this.loses;
   }

   public void setLoses(int index) {
      this.loses = index;
   }

   public int getDeaths() {
      return this.deaths;
   }

   public int getKills() {
      return this.kills;
   }

   public int getFinalKills() {
      return this.finalKills;
   }

   public int getArrowsShot() {
      return this.arrowsShot;
   }

   public int getWitherDamage() {
      return this.witherDamage;
   }

   public int getWithersKilled() {
      return this.withersKilled;
   }

   public void restoreTo(MiniWallsGamer miniWallsGamer) {
      miniWallsGamer.setTeamContext(this.teamContext);
      this.teamContext.getMembers().add(miniWallsGamer);
      this.teamContext.getScoreboardTeam().addEntry(miniWallsGamer.getName());
      miniWallsGamer.setWins(this.wins);
      miniWallsGamer.setLoses(this.loses);
      miniWallsGamer.setDeaths(this.deaths);
      miniWallsGamer.setKills(this.kills);
      miniWallsGamer.setFinalKills(this.finalKills);
      miniWallsGamer.setArrowsShot(this.arrowsShot);
      miniWallsGamer.setWitherDamage(this.witherDamage);
      miniWallsGamer.setWithersKilled(this.withersKilled);
      miniWallsGamer.setSelectedKit(this.kit);
      miniWallsGamer.setKit(this.selectedKit);
      miniWallsGamer.setSavedInventoryContents(this.savedInventoryContents);
      miniWallsGamer.setSavedArmorContents(this.savedArmorContents);
   }
}
