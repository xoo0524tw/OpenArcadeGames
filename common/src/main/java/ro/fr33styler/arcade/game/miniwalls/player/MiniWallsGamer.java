package ro.fr33styler.arcade.game.miniwalls.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.item.material.Materials;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.game.miniwalls.MiniWallsGame;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKit;
import ro.fr33styler.arcade.game.miniwalls.kit.MiniWallsKits;
import ro.fr33styler.arcade.game.miniwalls.statistics.MiniWallsStatistics;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeam;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamContext;
import ro.fr33styler.arcade.game.miniwalls.team.MiniWallsTeamMember;

import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.EntityEffect;
import org.bukkit.Material;
import org.bukkit.entity.Skeleton;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.api.engine.text.Context;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class MiniWallsGamer extends BaseGamer implements Context, MiniWallsTeamMember {
   private int deaths;
   private int kills;
   private int finalKills;
   private int arrowsShot;
   private int witherDamage;
   private int withersKilled;
   private int respawnTimer;
   private int arrowCooldownTicks;
   private MiniWallsKit kit;
   private ItemStack[] savedInventoryContents;
   private ItemStack[] savedArmorContents;
   private MiniWallsTeamContext teamContext;
   private MiniWallsTeamContext selectedTeam;
   private final MiniWallsGame game;
   private MiniWallsKit selectedKit = MiniWallsKits.kit;
   private MiniWallsGamer lastDamager;

   public MiniWallsGamer(MiniWallsGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public MiniWallsKit getSelectedKit() {
      return this.selectedKit;
   }

   public void setSelectedKit(MiniWallsKit kit22) {
      this.selectedKit = kit22;
   }

   public MiniWallsKit getKit() {
      return this.kit;
   }

   public void setKit(MiniWallsKit kit3) {
      this.kit = kit3;
   }

   public ItemStack[] getSavedInventoryContents() {
      return this.savedInventoryContents;
   }

   public void setSavedInventoryContents(ItemStack[] items) {
      this.savedInventoryContents = items;
   }

   public ItemStack[] getSavedArmorContents() {
      return this.savedArmorContents;
   }

   public void setSavedArmorContents(ItemStack[] items) {
      this.savedArmorContents = items;
   }

   public void setRespawnTimer(int index) {
      this.respawnTimer = index;
   }

   public MiniWallsGame getGame() {
      return this.game;
   }

   public int getDeaths() {
      return this.deaths;
   }

   public void setDeaths(int index) {
      this.deaths = index;
   }

   public int getKills() {
      return this.kills;
   }

   public void setKills(int index) {
      this.kills = index;
   }

   public int getFinalKills() {
      return this.finalKills;
   }

   public void setFinalKills(int index) {
      this.finalKills = index;
   }

   public int getArrowsShot() {
      return this.arrowsShot;
   }

   public void setArrowsShot(int index) {
      this.arrowsShot = index;
   }

   public int getWitherDamage() {
      return this.witherDamage;
   }

   public void setWitherDamage(int index) {
      this.witherDamage = index;
   }

   public int getWithersKilled() {
      return this.withersKilled;
   }

   public void setWithersKilled(int index) {
      this.withersKilled = index;
   }

   public MiniWallsTeamContext getTeamContext() {
      return this.teamContext;
   }

   public void setTeamContext(MiniWallsTeamContext teamContext2) {
      this.teamContext = teamContext2;
   }

   public MiniWallsTeamContext getSelectedTeam() {
      return this.selectedTeam;
   }

   public void setSelectedTeam(MiniWallsTeamContext teamContext32) {
      this.selectedTeam = teamContext32;
   }

   public void setLastDamager(MiniWallsGamer miniWallsGamer) {
      this.lastDamager = miniWallsGamer;
   }

   public MiniWallsGamer getLastDamager() {
      return this.lastDamager;
   }

   public void setArrowCooldownTicks(int index) {
      this.arrowCooldownTicks = index;
   }

   private void saveStatistics(boolean flag) {
      MiniWallsStatistics miniWallsStatistics = this.game.getManager().getData(this.getUUID());
      this.saveProperties(miniWallsStatistics.getMap());
      if (flag) {
         this.game.getManager().recordFinalStatistics(this.getUUID(), this);
      } else if (miniWallsStatistics.isLoaded()) {
         this.game.getManager().getStorage().getStatisticsRepository().insertStatistics(miniWallsStatistics);
      }
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "respawn" -> String.valueOf(this.respawnTimer);
         case "kit" -> this.selectedKit.getDisplayName(this.game.getMessages());
         case "color" -> (this.teamContext == null ? ChatColor.GOLD : this.teamContext.getTeamSettings().getColor().getChatColor()).toString();
         case "team" -> this.teamContext == null ? this.game.getMessages().getColorSpectator() : this.teamContext.getTeamSettings().getColor().getDisplayName(this.game.getMessages());
         case "deaths" -> String.valueOf(this.deaths);
         case "kills" -> String.valueOf(this.kills);
         case "final_kills" -> String.valueOf(this.finalKills);
         case "arrows_shot" -> String.valueOf(this.arrowsShot);
         default -> super.getVariable(text);
      };
   }

   @Override
   public void leave() {
      this.game.getGamers().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         this.game.getViewers().hideWorld(this.player);
         if (this.getSpectatorOptions().isExternal()) {
            this.saveStatistics(false);
         } else {
            this.teamContext.getMembers().remove(this);
            this.teamContext.getScoreboardTeam().removeEntry(this.player.getName());

            for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
               if (miniWallsGamer.getLastDamager() == this) {
                  miniWallsGamer.setLastDamager((MiniWallsGamer)null);
               }
            }

            if (this.teamContext.isWitherAlive()) {
               this.kit = this.selectedKit;
               this.savedInventoryContents = this.player.getInventory().getContents();
               this.savedArmorContents = this.player.getInventory().getArmorContents();
               this.game.getDisconnectedPlayers().put(this.player.getUniqueId(), new MiniWallsTeam(this));
               this.game.getManager().getSessions().getRejoinGames().put(this.player.getUniqueId(), this.game.getMap().getId());
               this.saveStatistics(false);
            } else {
               this.saveStatistics(true);
               this.game.checkWinCondition();
            }
         }
      } else {
         this.saveStatistics(this.game.getPhase() != this.game.getPhaseLifecycle().getWaiting());
      }

      super.leave();
   }

   public MiniWallsGamer findNearestEnemy() {
      double doubleVal = 0.0;
      MiniWallsGamer miniWallsGamer = null;

      for (MiniWallsGamer miniWallsGamer2 : this.game.getGamers()) {
         if (!miniWallsGamer2.isSpectator() && miniWallsGamer2.getTeamContext() != this.teamContext) {
            double doubleVal2 = this.player.getLocation().distanceSquared(this.player.getLocation());
            if (miniWallsGamer == null || doubleVal > doubleVal2) {
               miniWallsGamer = miniWallsGamer2;
               doubleVal = doubleVal2;
            }
         }
      }

      return miniWallsGamer;
   }

   private void selectKit(MiniWallsKit kit22, int index) {
      if (this.selectedKit == kit22) {
         this.player.sendMessage(this.game.getMessages().getGuiKitAlready());
      } else {
         this.selectedKit = kit22;
         this.player.sendMessage(this.game.getMessages().getGuiKitSelected().render(this));
         this.populateKitHotbar(index);
      }

      VersionAdapters.get().playSound(this.player, ArcadeSound.STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
   }

   private void selectTeam(MiniWallsTeamContext teamContext32) {
      if (this.selectedTeam == teamContext32) {
         this.player.sendMessage(this.game.getMessages().getGuiTeamAlready());
         this.playSound(ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
      } else {
         this.selectedTeam = teamContext32;
         this.playSound(ArcadeSound.STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
         this.player.sendMessage(this.game.getMessages().getGuiTeamSelected().render(teamContext32));
         this.updateTeamHotbar();
      }
   }

   public void populateKitHotbar(int index) {
      int index2 = index;

      for (MiniWallsKit miniWallsKit : MiniWallsKits.getKits()) {
         this.getHotbar().setSlot(index2++, () -> this.selectKit(miniWallsKit, index), miniWallsKit.createMenuItem(this.game.getMessages(), this.selectedKit));
      }
   }

   public void updateTeamHotbar() {
      int index = 4;

      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         ItemBuilder itemBuilder = miniWallsTeamContext.getTeamSettings().getColor().createWoolItemBuilder();
         itemBuilder.setDisplayName(this.game.getMessages().getGuiTeamFormat().render(miniWallsTeamContext));
         if (this.selectedTeam == miniWallsTeamContext) {
            itemBuilder.addEnchant(VersionAdapters.get().getInfinityEnchantment(), 1).addFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
         }

         this.getHotbar().setSlot(index++, () -> this.selectTeam(miniWallsTeamContext), itemBuilder.build());
      }
   }

   public void handleDeath() {
      this.deaths++;
      this.player.playEffect(EntityEffect.HURT);
      Skeleton skeleton = (Skeleton)this.player.getWorld().spawn(this.player.getLocation(), Skeleton.class);
      VersionAdapters.get().copyPlayerEquipment(this.player, skeleton);
      this.game.getTrackedEntities().add(skeleton);
      skeleton.damage(skeleton.getHealth());
      if (this.lastDamager != null) {
         this.lastDamager.setKills(this.lastDamager.getKills() + 1);
         this.lastDamager.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (!this.lastDamager.isSpectator()) {
            this.lastDamager.player.setHealth(Math.min(20.0, this.lastDamager.player.getHealth() + this.lastDamager.getSelectedKit().getKillHealAmount()));
         }
      }

      if (this.teamContext.isWitherAlive()) {
         this.kit = this.selectedKit;
         this.savedInventoryContents = this.player.getInventory().getContents();
         this.savedArmorContents = this.player.getInventory().getArmorContents();
         this.respawnTimer = Locations.distanceSquared(this.player.getLocation(), this.teamContext.getTeamSettings().getSpawn()) <= this.game.getSettings().getIncreasedSpawnTimeDistance() ? 12 : 6;
         this.setTemporarySpectator(true);
         this.populateKitHotbar(3);
      } else {
         this.setSpectator(true);
         this.teamContext.getMembers().remove(this);
         this.player.teleport(this.game.getMap().getSpectator());
         if (this.lastDamager != null) {
            this.lastDamager.setFinalKills(this.lastDamager.getFinalKills() + 1);
         }

         for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
            if (miniWallsGamer.lastDamager == miniWallsGamer) {
               miniWallsGamer.lastDamager = null;
            }
         }

         this.game.checkWinCondition();
      }

      this.lastDamager = null;
   }

   public void onPlayingTick(long longVal) {
      if (longVal % 20L == 0L && this.isSpectator() && this.getSpectatorOptions().isTemporary()) {
         if (this.respawnTimer > 0) {
            this.respawnTimer--;
            this.sendTitle(this.game.getMessages().getRespawnTitle(), this.game.getMessages().getRespawnSubtitle().render(this), 0, 30, 0);
         } else {
            this.setTemporarySpectator(false);
            this.getHotbar().clear();
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
            if (this.kit == this.selectedKit) {
               this.player.getInventory().setContents(this.savedInventoryContents);
               this.player.getInventory().setItem(8, new ItemStack(Material.ARROW, this.selectedKit.getMaxArrows()));
            } else {
               this.selectedKit.equip(this, false);

               for (ItemStack item : this.savedInventoryContents) {
                  if (item != null && Materials.isWool(item.getType())) {
                     this.player.getInventory().addItem(new ItemStack[]{item});
                  }
               }
            }

            this.player.getInventory().setArmorContents(this.savedArmorContents);
            this.player.teleport(this.teamContext.getTeamSettings().getSpawn());
         }
      }

      if (this.arrowCooldownTicks > 0) {
         this.arrowCooldownTicks--;
         if (this.isSpectator()) {
            this.player.setExp(0.0F);
         } else if (this.arrowCooldownTicks == 0) {
            ItemStack item2 = this.player.getInventory().getItem(8);
            if (item2 == null) {
               item2 = new ItemStack(Material.ARROW);
               item2.setAmount(0);
            }

            item2.setAmount(item2.getAmount() + 1);
            if (item2.getAmount() < this.selectedKit.getMaxArrows()) {
               this.arrowCooldownTicks = this.selectedKit.getArrowRegenSeconds() * 20;
            }

            VersionAdapters.get().playSound(this.player, ArcadeSound.ITEM_PICKUP, 1.0F, 1.0F);
            this.player.getInventory().setItem(8, item2);
            this.player.setExp(0.0F);
         } else if (longVal % 2L == 0L) {
            this.player.setExp(1.0F - this.arrowCooldownTicks / (this.selectedKit.getArrowRegenSeconds() * 20.0F));
         }
      }
   }

   @Override
   public void loadProperties(Map<String, String> map) {
      super.loadProperties(map);
      this.selectedKit = MiniWallsKits.byId((String)map.get("kit"));
      if (!this.isSpectator()) {
         this.populateKitHotbar(0);
      }
   }

   @Override
   public void saveProperties(Map<String, String> map) {
      super.saveProperties(map);
      map.put("kit", this.selectedKit.getId());
   }
}
