package ro.fr33styler.arcade.game.prophunt.player;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.player.bukkit.Players;
import ro.fr33styler.arcade.engine.player.visibility.PlayerVisibility;
import ro.fr33styler.arcade.engine.text.context.Contexts;
import ro.fr33styler.arcade.engine.text.context.VariableProvider;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.prophunt.PropHuntGame;
import ro.fr33styler.arcade.game.prophunt.platform.PropHuntProp;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntInspection;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntInspectionMarker;
import ro.fr33styler.arcade.game.prophunt.prop.PropHuntPropType;
import ro.fr33styler.arcade.game.prophunt.statistics.PropHuntStatistics;
import ro.fr33styler.arcade.game.prophunt.team.PropHuntTeam;
import ro.fr33styler.arcade.platform.api.hologram.HologramEntity;
import ro.fr33styler.arcade.support.text.Strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.platform.api.scoreboard.TeamVisibility;
import ro.fr33styler.arcade.platform.compat.ArcadeMaterial;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;
import ro.fr33styler.arcade.api.engine.text.Context;

public class PropHuntGamer extends BaseGamer {
   private int kills;
   private int hiderWins;
   private int seekerWins;
   private PropHuntTeam team;
   private PropHuntProp prop;
   private int heartbeatTicks;
   private int abilityCooldown;
   private int stunTimer = -1;
   private int camouflageTimer = -1;
   private int gracePeriod = -1;
   private final PropHuntGame game;
   private final Map<UUID, PropHuntInspectionMarker> map = new HashMap<>();

   public PropHuntGamer(PropHuntGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public PropHuntGame getGame() {
      return this.game;
   }

   public Map<UUID, PropHuntInspectionMarker> getInspectionMarkers() {
      return this.map;
   }

   public int getKills() {
      return this.kills;
   }

   public int getHiderWins() {
      return this.hiderWins;
   }

   public void setHiderWins(int index) {
      this.hiderWins = index;
   }

   public int getSeekerWins() {
      return this.seekerWins;
   }

   public void setSeekerWins(int index) {
      this.seekerWins = index;
   }

   public PropHuntTeam getTeam() {
      return this.team;
   }

   public void setTeam(PropHuntTeam team2) {
      this.team = team2;
   }

   public PropHuntProp getProp() {
      return this.prop;
   }

   public void setProp(PropHuntProp prop2) {
      this.prop = prop2;
   }

   public void setGracePeriod(int index) {
      this.gracePeriod = index;
   }

   public int getAbilityCooldown() {
      return this.abilityCooldown;
   }

   public int getCamouflageTimer() {
      return this.camouflageTimer;
   }

   public void setCamouflageTimer(int index) {
      this.camouflageTimer = index;
   }

   public int getStunTimer() {
      return this.stunTimer;
   }

   public void setStunTimer(int index) {
      this.stunTimer = index;
   }

   public void clearInspectionMarkers() {
      if (!this.map.isEmpty()) {
         for (Entry entry : new ArrayList<>(this.map.entrySet())) {
            this.removeInspectionMarker((UUID)entry.getKey(), (PropHuntInspectionMarker)entry.getValue());
         }
      }
   }

   public void cyclePropInspection(PropHuntProp propHuntProp) {
      Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("disguise") ? this.game.getMessages().getMaterialNames().getOrDefault(propHuntProp.getItem().getType().name(), propHuntProp.getPropType().name()) : null);
      PropHuntInspectionMarker propHuntInspectionMarker = this.map.get(propHuntProp.getUniqueId());
      if (propHuntInspectionMarker == null) {
         this.createInspectionMarker(propHuntProp);
         VersionAdapters.get().playSound(this.player, ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
         this.sendMessage(this.game.getMessages().getMarkedAsChecked(), context);
         List list = this.game.getPropInspectors().computeIfAbsent(propHuntProp.getUniqueId(), uuid -> new ArrayList());
         list.add(this.player.getUniqueId());
      } else if (propHuntInspectionMarker.getPropHuntInspection() == PropHuntInspection.CHECKED) {
         propHuntInspectionMarker.setPropHuntInspection(PropHuntInspection.SUSPICIOUS);
         propHuntInspectionMarker.getHologramEntity().setText(this.game.getMessages().getMarkPropSuspicious());
         propHuntInspectionMarker.getHologramEntity().setVisible(this.player, true);
         VersionAdapters.get().playSound(this.player, ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
         this.sendMessage(this.game.getMessages().getMarkedAsSuspicious(), context);
      } else if (propHuntInspectionMarker.getPropHuntInspection() == PropHuntInspection.SUSPICIOUS) {
         VersionAdapters.get().playSound(this.player, ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
         this.sendMessage(this.game.getMessages().getMarkedAsNode(), context);
         this.removeInspectionMarker(propHuntProp.getUniqueId(), propHuntInspectionMarker);
      }
   }

   private void createInspectionMarker(PropHuntProp propHuntProp) {
      Location location = propHuntProp.getLocation().add(0.0, 0.7, 0.0);
      if (propHuntProp.getPropType() == PropHuntPropType.TOOL) {
         location.add(location.getDirection().multiply(0.5));
      }

      HologramEntity hologramEntity = this.game.getManager().getEngine().getPlatform().createHologram(location);
      VersionAdapters.get().setLivingCollidable(hologramEntity.getEntity(), false);
      hologramEntity.setText(this.game.getMessages().getMarkPropChecked());
      hologramEntity.setVisible(this.player, true);
      this.getInspectionMarkers().put(propHuntProp.getUniqueId(), new PropHuntInspectionMarker(hologramEntity, PropHuntInspection.CHECKED));
   }

   public void removeInspectionMarker(UUID uuid, PropHuntInspectionMarker propHuntInspectionMarker) {
      propHuntInspectionMarker.getHologramEntity().setVisible(this.player, false);
      this.map.remove(uuid);
      List list = (List)this.game.getPropInspectors().get(uuid);
      if (list.remove(this.player.getUniqueId()) && list.isEmpty()) {
         this.game.getPropInspectors().remove(uuid);
      }
   }

   private void useExplodeAbility() {
      ArrayList list = new ArrayList();

      for (PropHuntGamer propHuntGamer : this.game.getGamers()) {
         propHuntGamer.playSound(ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
         if (propHuntGamer.getTeam() == this.game.getSeekerTeam()) {
            Player player = propHuntGamer.toPlayer();
            if (Locations.distanceSquared(player.getLocation(), this.prop.getLocation()) <= 25.0) {
               player.setVelocity(this.player.getEyeLocation().getDirection().setY(0.5).multiply(1.2));
               propHuntGamer.sendMessage(this.game.getMessages().getAbilityExplodedUsedOnYou(), this);
               list.add(propHuntGamer.getName());
            }
         }
      }

      this.sendMessage(this.game.getMessages().getAbilityExplodedUsedByYou());
      if (list.isEmpty()) {
         this.sendMessage(this.game.getMessages().getAbilityExplodedNoHit());
      } else {
         Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("hit") ? String.join(",", list) : null);
         this.sendMessage(this.game.getMessages().getAbilityExplodedYouHit(), context);
      }

      this.abilityCooldown = this.game.getSettings().getAbilityCooldown() + 1;
      this.clearInspectionMarkers();
   }

   private void useCamouflageAbility() {
      Location location = this.player.getLocation();
      Block block = location.getBlock();
      if (block.isEmpty()) {
         this.game.getRollbackQueue().add(block.getState());
         block.setType(this.prop.getItem().getType());
         this.player.setAllowFlight(true);
         location.setX(block.getX() + 0.5);
         location.setZ(block.getZ() + 0.5);
         this.player.teleport(location);
         this.prop.teleport(location);
         this.prop.attachOwner();
         this.camouflageTimer = this.game.getSettings().getStunDuration2();
         this.abilityCooldown = this.game.getSettings().getAbilityCooldown() + 1;
      }
   }

   private void useStunAbility() {
      ArrayList list = new ArrayList();

      for (PropHuntGamer propHuntGamer : this.game.getSeekerTeam().getList()) {
         if (Locations.distanceSquared(propHuntGamer.toPlayer().getLocation(), this.prop.getLocation()) <= 25.0) {
            propHuntGamer.toPlayer().setWalkSpeed(0.05F);
            propHuntGamer.toPlayer().getInventory().clear();
            propHuntGamer.setStunTimer(this.game.getSettings().getStunDuration());
            propHuntGamer.playSound(ArcadeSound.ANVIL_LAND, 1.0F, 1.0F);
            propHuntGamer.sendMessage(this.game.getMessages().getAbilityStunUsedOnYou(), this);
            propHuntGamer.sendMessage(this.game.getMessages().getAbilityStunnedFor());
            list.add(propHuntGamer.toPlayer().getName());
         }
      }

      this.playSound(ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
      this.sendMessage(this.game.getMessages().getAbilityStunUsedByYou());
      if (list.isEmpty()) {
         this.sendMessage(this.game.getMessages().getAbilityStunNoHit());
      } else {
         Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("hit") ? String.join(",", list) : null);
         this.sendMessage(this.game.getMessages().getAbilityStunYouHit(), context);
      }

      this.abilityCooldown = this.game.getSettings().getAbilityCooldown() + 1;
   }

   public void handleLeftClick() {
      if (this.team == this.game.getHiderTeam()) {
         if (this.abilityCooldown > 0) {
            this.sendMessage(this.game.getMessages().getAbilityCooldown());
            this.playSound(ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
         } else {
            switch (PropHuntGamerSwitchTable.PROP_TYPE_SWITCH_MAP[this.prop.getPropType().ordinal()]) {
               case 1:
                  this.useExplodeAbility();
                  break;
               case 2:
                  this.useCamouflageAbility();
                  break;
               case 3:
                  this.useStunAbility();
            }

            this.clearInspectionMarkers();
         }
      } else if (this.team == this.game.getSeekerTeam()) {
         PropHuntProp propHuntProp = this.game.raycastProp(this.player.getEyeLocation());
         if (propHuntProp == null || propHuntProp.getOwner() == null) {
            return;
         }

         PropHuntGamer propHuntGamer = (PropHuntGamer)this.game.getGamers().c(propHuntProp.getOwner());
         if (propHuntGamer == null || propHuntGamer.isSpectator()) {
            return;
         }

         if (propHuntGamer.getCamouflageTimer() > 0) {
            this.player.leaveVehicle();
         }

         this.damageHider(propHuntGamer, 2.0);
      }
   }

   public void handleRightClick() {
      PropHuntProp propHuntProp = this.game.raycastProp(this.player.getEyeLocation());
      if (propHuntProp != null) {
         if (this.team == this.game.getSeekerTeam()) {
            ItemStack mainHand = VersionAdapters.get().getMainHandItem(this.game.getEngine().getPlatform(), this.player);
            if (mainHand != null && mainHand.getType() == Material.BLAZE_ROD) {
               this.cyclePropInspection(propHuntProp);
            }
         } else {
            if (propHuntProp.getOwner() == this.player) {
               return;
            }

            if (propHuntProp.getOwner() != null) {
               VersionAdapters.get().playSound(this.player, ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
               Context context = Contexts.ofVariables((VariableProvider) text -> text.equals("owner") ? propHuntProp.getOwner().getName() : null);
               this.sendMessage(this.game.getMessages().getPropAlreadyOwned(), context);
            } else {
               this.player.leaveVehicle();
               this.getProp().setOwner((org.bukkit.entity.Player)null);
               this.teleport(propHuntProp.getLocation());
               this.setProp(propHuntProp);
               propHuntProp.setOwner(this.player);
               this.givePropStick();
               this.sendMessage(this.game.getMessages().getPropDisguisedAs());
            }
         }
      }
   }

   public void giveSeekerKit() {
      this.player.setWalkSpeed(0.23F);
      this.player.getInventory().setItem(0, new ItemBuilder(Material.IRON_SWORD).setDisplayName(this.game.getMessages().getItemSeekerSword()).build());
      if (this.game.getSettings().isGiveBow()) {
         this.player.getInventory().setItem(9, new ItemStack(Material.ARROW));
         this.player.getInventory().setItem(1, new ItemBuilder(Material.BOW).setDisplayName(this.game.getMessages().getItemSeekerBow()).addEnchant(VersionAdapters.get().getInfinityEnchantment(), 1).setUnbreakable(true).build());
      }

      if (this.game.getSettings().isGiveSeekerTool()) {
         this.player.getInventory().setItem(2, new ItemBuilder(Material.BLAZE_ROD).setDisplayName(this.game.getMessages().getItemSeekerMarkingTool()).setLore(this.game.getMessages().getItemSeekerMarkingToolLore()).build());
      }
   }

   public void givePropStick() {
      List list = this.game.getMessages().getHiderAbilityStunLore();
      if (this.prop.getPropType() == PropHuntPropType.TNT) {
         list = this.game.getMessages().getHiderAbilityExplodeLore();
      } else if (this.prop.getPropType() == PropHuntPropType.BLOCK) {
         list = this.game.getMessages().getHiderAbilityCamouflageLore();
      }

      for (int index = 0; index < 9; index++) {
         this.player.getInventory().setItem(index, new ItemBuilder(ArcadeMaterial.CARROT_ON_A_STICK).setDisplayName(this.game.getMessages().getItemPropStick()).setLore(list).build());
      }
   }

   public void damageHider(PropHuntGamer propHuntGamer, double doubleVal) {
      if (propHuntGamer.getTeam() != this.game.getSeekerTeam()) {
         propHuntGamer.clearInspectionMarkers();
         Player player = propHuntGamer.toPlayer();
         player.getWorld().playEffect(player.getLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
         this.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (propHuntGamer.getAbilityCooldown() > 0) {
            player.leaveVehicle();
         }

         if (player.getHealth() > doubleVal) {
            player.damage(doubleVal);
         } else {
            Context context = Contexts.withVariables(propHuntGamer, text -> text.equals("killer") ? this.getName() : null);
            this.game.getGamers().broadcast(this.game.getMessages().getHiderDiscoveredByKiller(), context);
            PropHuntProp propHuntProp = propHuntGamer.getProp();
            propHuntProp.destroy();
            this.game.getProps().remove(propHuntProp.getUniqueId());
            propHuntGamer.setProp((PropHuntProp)null);
            propHuntGamer.setLoses(1);
            this.kills++;
            this.game.getHiderTeam().getList().remove(propHuntGamer);
            this.game.getHiderTeam().getScoreboardTeam().removeEntry(player.getName());
            player.removePotionEffect(PotionEffectType.INVISIBILITY);
            if (this.game.getSettings().isSpectateOnDeath()) {
               this.setSpectator(true);
               this.game.getSpectatorTeam().addEntry(propHuntGamer.getName());
            } else {
               this.game.getSeekerTeam().getScoreboardTeam().addEntry(player.getName());
               propHuntGamer.setTeam(this.game.getSeekerTeam());
               this.game.getSeekerTeam().getList().add(propHuntGamer);
               propHuntGamer.teleport(this.game.getMap().getSeekerSpawn());
               Players.reset(propHuntGamer);
               propHuntGamer.giveSeekerKit();
               propHuntGamer.sendTitle(this.game.getMessages().getTitleHiderKilled(), this.game.getMessages().getSubtitleHiderKilled().render(context), 0, 30, 5);
               DefaultEngine defaultEngine = this.game.getManager().getEngine();
               PlayerVisibility.showToRegistry(this.game.getEngine().getPlugin(), player, this.game.getGamers());
               this.game.getSeekerTeam().getScoreboardTeam().sendPacket(defaultEngine.getPlatform(), player, "§a", "", TeamVisibility.ALWAYS);
            }

            this.game.checkWinCondition();
         }
      }
   }

   public void tickSecond() {
      if (this.team == this.game.getHiderTeam()) {
         if (this.abilityCooldown == 0) {
            this.sendActionBar(this.game.getMessages().getActionbarability());
         } else {
            this.sendActionBar(this.game.getMessages().getActionbarabilitycooldown());
         }

         if (this.abilityCooldown > 0) {
            this.abilityCooldown--;
         }

         VersionAdapters.get().spawnPropDisguiseParticle(this.player, this.game.getManager().getPropHuntPropFactory(), this.player.getEyeLocation().add(0.0, 0.5, 0.0));
      }

      if (this.stunTimer > 0) {
         this.stunTimer--;
      } else if (this.stunTimer == 0) {
         this.stunTimer = -1;
         this.giveSeekerKit();
         this.player.setWalkSpeed(0.2F);
      }

      if (this.camouflageTimer > 0) {
         this.player.setLevel(this.camouflageTimer);
         this.player.setExp((float)this.camouflageTimer / this.game.getSettings().getStunDuration2());
         this.camouflageTimer--;
      } else if (this.camouflageTimer == 0) {
         this.camouflageTimer = -1;
         this.player.leaveVehicle();
      }

      if (this.gracePeriod > 0) {
         if (this.gracePeriod % 10 == 0 || this.gracePeriod <= 5) {
            for (PropHuntGamer propHuntGamer : this.game.getHiderTeam().getList()) {
               propHuntGamer.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
               propHuntGamer.sendMessage(this.game.getMessages().getHiderGracePeriodTimer(), this);
            }

            this.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
            this.sendTitle("", this.game.getMessages().getSubtitleSeekerStart().render(this), 0, 40, 5);
         }

         this.gracePeriod--;
      } else if (this.gracePeriod == 0) {
         this.gracePeriod = -1;
         this.player.teleport(this.game.getMap().getSeekerSpawn());
         this.sendTitle("", this.game.getMessages().getSubtitleSeekerGracePeriodExpired(), 0, 40, 0);
         this.game.getHiderTeam().getList().forEach(propHuntGamer2 -> propHuntGamer2.sendTitle("", this.game.getMessages().getSubtitleHiderGracePeriodExpired(), 0, 40, 0));
      }
   }

   public void tickHeartbeat() {
      if (this.heartbeatTicks > 0) {
         if (this.heartbeatTicks == 3) {
            this.sendActionBar(this.game.getMessages().getHeartbeat1st());
            this.playSound(ArcadeSound.NOTE_BASEDRUM, 1.0F, 1.0F);
         }

         this.heartbeatTicks--;
         if (this.heartbeatTicks == 1) {
            this.sendActionBar(this.game.getMessages().getHeartbeat2nd());
            this.playSound(ArcadeSound.NOTE_BASEDRUM, 1.0F, 1.2F);
         }
      } else {
         for (PropHuntGamer propHuntGamer : this.game.getHiderTeam().getList()) {
            if (Locations.distanceSquared(propHuntGamer.toPlayer().getLocation(), this.player.getLocation()) <= 25.0) {
               this.heartbeatTicks = 3;
               break;
            }
         }
      }
   }

   private void saveStatistics() {
      PropHuntStatistics propHuntStatistics = this.game.getManager().getData(this.getUUID());
      if (propHuntStatistics.isLoaded()) {
         propHuntStatistics.setWins(propHuntStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            propHuntStatistics.setCurrentWinStreak(propHuntStatistics.getCurrentWinStreak() + 1);
            if (propHuntStatistics.getWinStreak() < propHuntStatistics.getCurrentWinStreak()) {
               propHuntStatistics.setWinStreak(propHuntStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            propHuntStatistics.setCurrentWinStreak(0);
         }

         propHuntStatistics.setLoses(propHuntStatistics.getLoses() + this.getLoses());
         propHuntStatistics.setHiderWins(propHuntStatistics.getHiderWins() + this.hiderWins);
         propHuntStatistics.setSeekerWins(propHuntStatistics.getSeekerWins() + this.seekerWins);
         this.saveProperties(propHuntStatistics.getMap());
         this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(propHuntStatistics);
         this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
      }
   }

   @Override
   public String getVariable(String text) {
      if (this.prop != null) {
         if (text.equals("ability")) {
            return switch (PropHuntGamerSwitchTable.PROP_TYPE_SWITCH_MAP[this.prop.getPropType().ordinal()]) {
               case 1 -> this.game.getMessages().getAbilityExplode();
               case 2 -> this.game.getMessages().getAbilityCamouflage();
               case 3 -> this.game.getMessages().getAbilityStun();
               default -> throw new IncompatibleClassChangeError();
            };
         }

         if (text.equals("disguise")) {
            return this.game.getMessages().getMaterialNames().getOrDefault(this.prop.getItem().getType().name(), this.prop.getPropType().name());
         }
      }
      return switch (text) {
         case "kills" -> String.valueOf(this.kills);
         case "team" -> this.team == null ? this.game.getMessages().getTeamSpectator() : this.team.getName();
         case "team_color" -> (this.team == null ? ChatColor.GOLD : (this.team == this.game.getHiderTeam() ? ChatColor.AQUA : ChatColor.RED)).toString();
         case "ability_cooldown" -> Strings.formatProgressColor(this.abilityCooldown, this.game.getSettings().getAbilityCooldown());
         case "grace_period" -> Strings.formatProgressColor(this.gracePeriod, this.game.getSettings().getGracePeriod());
         default -> super.getVariable(text);
      };
   }

   @Override
   public Boolean getCondition(String text) {
      return !text.equals("SEEKER") ? super.getCondition(text) : this.team == null || this.team == this.game.getSeekerTeam();
   }

   @Override
   public void leave() {
      this.saveStatistics();
      this.game.getGamers().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (this.prop != null) {
            this.prop.setOwner((org.bukkit.entity.Player)null);
         }

         if (this.team != null) {
            this.team.getList().remove(this);
            this.team.getScoreboardTeam().removeEntry(this.getName());
         }

         this.game.checkWinCondition();
      }

      super.leave();
   }
}
