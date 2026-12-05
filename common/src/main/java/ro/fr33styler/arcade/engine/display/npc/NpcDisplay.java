package ro.fr33styler.arcade.engine.display.npc;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.display.hologram.Hologram;
import ro.fr33styler.arcade.engine.display.npc.config.NpcDisplaySettings;
import ro.fr33styler.arcade.engine.display.viewer.Viewable;
import ro.fr33styler.arcade.engine.text.parse.TextRenderer;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.platform.api.npc.NpcEquipment;
import ro.fr33styler.arcade.platform.api.npc.SkinTexture;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;
import ro.fr33styler.arcade.platform.compat.TeamRule;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class NpcDisplay implements Viewable {
   private final NpcDisplaySettings settings;
   private final Npc npc;
   private final Hologram hologram;
   private final DefaultEngine engine;
   private final String npcName = Randoms.randomAlphanumeric(8);
   private final Set<UUID> set = new HashSet<>();

   public NpcDisplay(DefaultEngine engine2, NpcDisplaySettings settings2) {
      this.engine = engine2;
      this.settings = settings2;
      SkinTexture skinTexture = settings2.getSkinTexture();
      NpcEquipment npcEquipment = settings2.getNpcEquipment();
      Location location = settings2.getLocation();
      this.hologram = new Hologram(Locations.copy(location).add(0.0, 1.9, 0.0), this.set);
      this.npc = engine2.getPlatform().getNpcFactory().createNpc(location, this.npcName, skinTexture, npcEquipment);
   }

   public int getEntityId() {
      return this.npc.getEntityId();
   }

   public Location getLocation() {
      return this.settings.getLocation();
   }

   public Set<UUID> getSet() {
      return this.set;
   }

   public void executeCommand(Player player) {
      player.performCommand(this.settings.getCommand());
   }

   public void setVisible(Player player, boolean flag) {
      if (flag) {
         this.hideNameTag(player);
         Bukkit.getScheduler().runTaskLater(this.engine.getPlugin(), () -> this.npc.removeFromTabList(player), 60L);
      }

      this.npc.setVisible(player, flag);
      this.hologram.setVisible(player, flag);
   }

   private void hideNameTag(Player player) {
      Team team = player.getScoreboard().getTeam("GameEngineNpc");
      if (team == null) {
         team = player.getScoreboard().registerNewTeam("GameEngineNpc");
         team.setPrefix("§8[NPC] ");
         VersionAdapters.get().applyTeamNameTagVisibility(team, TeamRule.NEVER);
      }

      team.addEntry(this.npcName);
   }

   public void updateHologram() {
      this.hologram.setLines(this.engine.getPlatform(), TextRenderer.render(this.settings.getList(), this.settings.getContext()));
   }
}
