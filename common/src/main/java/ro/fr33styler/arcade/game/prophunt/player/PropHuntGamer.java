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
   private int b;
   private int c;
   private int d;
   private PropHuntTeam team;
   private PropHuntProp prop;
   private int g;
   private int h;
   private int i = -1;
   private int j = -1;
   private int k = -1;
   private final PropHuntGame game;
   private final Map<UUID, PropHuntInspectionMarker> map = new HashMap<>();

   public PropHuntGamer(PropHuntGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public PropHuntGame getGame() {
      return this.game;
   }

   public Map<UUID, PropHuntInspectionMarker> getMap34() {
      return this.map;
   }

   public int n() {
      return this.b;
   }

   public int o() {
      return this.c;
   }

   public void c(int index) {
      this.c = index;
   }

   public int q() {
      return this.d;
   }

   public void d(int index) {
      this.d = index;
   }

   public PropHuntTeam getTeam6() {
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

   public void e(int index) {
      this.k = index;
   }

   public int t() {
      return this.h;
   }

   public int u() {
      return this.j;
   }

   public void f(int index) {
      this.j = index;
   }

   public int v() {
      return this.i;
   }

   public void g(int index) {
      this.i = index;
   }

   public void w() {
      if (!this.map.isEmpty()) {
         for (Entry entry : new ArrayList<>(this.map.entrySet())) {
            this.a((UUID)entry.getKey(), (PropHuntInspectionMarker)entry.getValue());
         }
      }
   }

   public void b(PropHuntProp propHuntProp) {
      Context context = Contexts.a((VariableProvider) text -> text.equals("disguise") ? this.game.getMessages().getMaterialNames().getOrDefault(propHuntProp.getItem().getType().name(), propHuntProp.getPropType().name()) : null);
      PropHuntInspectionMarker propHuntInspectionMarker = this.map.get(propHuntProp.getUniqueId());
      if (propHuntInspectionMarker == null) {
         this.c(propHuntProp);
         VersionAdapters.get().playSound(this.player, ArcadeSound.NOTE_PLING, 1.0F, 1.0F);
         this.sendMessage(this.game.getMessages().getMarkedAsChecked(), context);
         List list = this.game.x().computeIfAbsent(propHuntProp.getUniqueId(), uuid -> new ArrayList());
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
         this.a(propHuntProp.getUniqueId(), propHuntInspectionMarker);
      }
   }

   private void c(PropHuntProp propHuntProp) {
      Location location = propHuntProp.getLocation().add(0.0, 0.7, 0.0);
      if (propHuntProp.getPropType() == PropHuntPropType.TOOL) {
         location.add(location.getDirection().multiply(0.5));
      }

      HologramEntity hologramEntity = this.game.getManager().getEngine().getPlatform().createHologram(location);
      VersionAdapters.get().setLivingCollidable(hologramEntity.getEntity(), false);
      hologramEntity.setText(this.game.getMessages().getMarkPropChecked());
      hologramEntity.setVisible(this.player, true);
      this.getMap34().put(propHuntProp.getUniqueId(), new PropHuntInspectionMarker(hologramEntity, PropHuntInspection.CHECKED));
   }

   public void a(UUID uuid, PropHuntInspectionMarker propHuntInspectionMarker) {
      propHuntInspectionMarker.getHologramEntity().setVisible(this.player, false);
      this.map.remove(uuid);
      List list = (List)this.game.x().get(uuid);
      if (list.remove(this.player.getUniqueId()) && list.isEmpty()) {
         this.game.x().remove(uuid);
      }
   }

   private void D() {
      ArrayList list = new ArrayList();

      for (PropHuntGamer propHuntGamer : this.game.getGamers()) {
         propHuntGamer.playSound(ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
         if (propHuntGamer.getTeam6() == this.game.getTeam2()) {
            Player player = propHuntGamer.toPlayer();
            if (Locations.b(player.getLocation(), this.prop.getLocation()) <= 25.0) {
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
         Context context = Contexts.a((VariableProvider) text -> text.equals("hit") ? String.join(",", list) : null);
         this.sendMessage(this.game.getMessages().getAbilityExplodedYouHit(), context);
      }

      this.h = this.game.getSettings().getAbilityCooldown() + 1;
      this.w();
   }

   private void E() {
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
         this.j = this.game.getSettings().getStunDuration2();
         this.h = this.game.getSettings().getAbilityCooldown() + 1;
      }
   }

   private void F() {
      ArrayList list = new ArrayList();

      for (PropHuntGamer propHuntGamer : this.game.getTeam2().getList()) {
         if (Locations.b(propHuntGamer.toPlayer().getLocation(), this.prop.getLocation()) <= 25.0) {
            propHuntGamer.toPlayer().setWalkSpeed(0.05F);
            propHuntGamer.toPlayer().getInventory().clear();
            propHuntGamer.g(this.game.getSettings().getStunDuration());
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
         Context context = Contexts.a((VariableProvider) text -> text.equals("hit") ? String.join(",", list) : null);
         this.sendMessage(this.game.getMessages().getAbilityStunYouHit(), context);
      }

      this.h = this.game.getSettings().getAbilityCooldown() + 1;
   }

   public void x() {
      if (this.team == this.game.getTeam4()) {
         if (this.h > 0) {
            this.a(this.game.getMessages().getAbilityCooldown());
            this.playSound(ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
         } else {
            switch (PropHuntGamerSwitchTable.a[this.prop.getPropType().ordinal()]) {
               case 1:
                  this.D();
                  break;
               case 2:
                  this.E();
                  break;
               case 3:
                  this.F();
            }

            this.w();
         }
      } else if (this.team == this.game.getTeam2()) {
         PropHuntProp propHuntProp = this.game.b(this.player.getEyeLocation());
         if (propHuntProp == null || propHuntProp.getOwner() == null) {
            return;
         }

         PropHuntGamer propHuntGamer = (PropHuntGamer)this.game.getGamers().c(propHuntProp.getOwner());
         if (propHuntGamer == null || propHuntGamer.f()) {
            return;
         }

         if (propHuntGamer.u() > 0) {
            this.player.leaveVehicle();
         }

         this.a(propHuntGamer, 2.0);
      }
   }

   public void y() {
      PropHuntProp propHuntProp = this.game.b(this.player.getEyeLocation());
      if (propHuntProp != null) {
         if (this.team == this.game.getTeam2()) {
            ItemStack mainHand = VersionAdapters.get().getMainHandItem(this.game.getEngine().getPlatform(), this.player);
            if (mainHand != null && mainHand.getType() == Material.BLAZE_ROD) {
               this.b(propHuntProp);
            }
         } else {
            if (propHuntProp.getOwner() == this.player) {
               return;
            }

            if (propHuntProp.getOwner() != null) {
               VersionAdapters.get().playSound(this.player, ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
               Context context = Contexts.a((VariableProvider) text -> text.equals("owner") ? propHuntProp.getOwner().getName() : null);
               this.sendMessage(this.game.getMessages().getPropAlreadyOwned(), context);
            } else {
               this.player.leaveVehicle();
               this.getProp().setOwner((org.bukkit.entity.Player)null);
               this.a(propHuntProp.getLocation());
               this.setProp(propHuntProp);
               propHuntProp.setOwner(this.player);
               this.A();
               this.a(this.game.getMessages().getPropDisguisedAs());
            }
         }
      }
   }

   public void z() {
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

   public void A() {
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

   public void a(PropHuntGamer propHuntGamer, double doubleVal) {
      if (propHuntGamer.getTeam6() != this.game.getTeam2()) {
         propHuntGamer.w();
         Player player = propHuntGamer.toPlayer();
         player.getWorld().playEffect(player.getLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
         this.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (propHuntGamer.t() > 0) {
            player.leaveVehicle();
         }

         if (player.getHealth() > doubleVal) {
            player.damage(doubleVal);
         } else {
            Context context = Contexts.a(propHuntGamer, text -> text.equals("killer") ? this.getName() : null);
            this.game.getGamers().a(this.game.getMessages().getHiderDiscoveredByKiller(), context);
            PropHuntProp propHuntProp = propHuntGamer.getProp();
            propHuntProp.destroy();
            this.game.s().remove(propHuntProp.getUniqueId());
            propHuntGamer.setProp((PropHuntProp)null);
            propHuntGamer.b(1);
            this.b++;
            this.game.getTeam4().getList().remove(propHuntGamer);
            this.game.getTeam4().getScoreboardTeam().removeEntry(player.getName());
            player.removePotionEffect(PotionEffectType.INVISIBILITY);
            if (this.game.getSettings().isSpectateOnDeath()) {
               this.b(true);
               this.game.getSpectatorTeam().addEntry(propHuntGamer.getName());
            } else {
               this.game.getTeam2().getScoreboardTeam().addEntry(player.getName());
               propHuntGamer.setTeam(this.game.getTeam2());
               this.game.getTeam2().getList().add(propHuntGamer);
               propHuntGamer.a(this.game.getMap().getSeekerSpawn());
               Players.a(propHuntGamer);
               propHuntGamer.z();
               propHuntGamer.sendTitle(this.game.getMessages().getTitleHiderKilled(), this.game.getMessages().getSubtitleHiderKilled().a(context), 0, 30, 5);
               DefaultEngine defaultEngine = this.game.getManager().getEngine();
               PlayerVisibility.a(this.game.getEngine().getPlugin(), player, this.game.getGamers());
               this.game.getTeam2().getScoreboardTeam().sendPacket(defaultEngine.getPlatform(), player, "§a", "", TeamVisibility.ALWAYS);
            }

            this.game.y();
         }
      }
   }

   public void B() {
      if (this.team == this.game.getTeam4()) {
         if (this.h == 0) {
            this.b(this.game.getMessages().getActionbarability());
         } else {
            this.b(this.game.getMessages().getActionbarabilitycooldown());
         }

         if (this.h > 0) {
            this.h--;
         }

         VersionAdapters.get().spawnPropDisguiseParticle(this.player, this.game.getManager().getPropHuntPropFactory(), this.player.getEyeLocation().add(0.0, 0.5, 0.0));
      }

      if (this.i > 0) {
         this.i--;
      } else if (this.i == 0) {
         this.i = -1;
         this.z();
         this.player.setWalkSpeed(0.2F);
      }

      if (this.j > 0) {
         this.player.setLevel(this.j);
         this.player.setExp((float)this.j / this.game.getSettings().getStunDuration2());
         this.j--;
      } else if (this.j == 0) {
         this.j = -1;
         this.player.leaveVehicle();
      }

      if (this.k > 0) {
         if (this.k % 10 == 0 || this.k <= 5) {
            for (PropHuntGamer propHuntGamer : this.game.getTeam4().getList()) {
               propHuntGamer.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
               propHuntGamer.sendMessage(this.game.getMessages().getHiderGracePeriodTimer(), this);
            }

            this.playSound(ArcadeSound.NOTE_HAT, 1.0F, 1.0F);
            this.sendTitle("", this.game.getMessages().getSubtitleSeekerStart().a(this), 0, 40, 5);
         }

         this.k--;
      } else if (this.k == 0) {
         this.k = -1;
         this.player.teleport(this.game.getMap().getSeekerSpawn());
         this.sendTitle("", this.game.getMessages().getSubtitleSeekerGracePeriodExpired(), 0, 40, 0);
         this.game.getTeam4().getList().forEach(propHuntGamer2 -> propHuntGamer2.sendTitle("", this.game.getMessages().getSubtitleHiderGracePeriodExpired(), 0, 40, 0));
      }
   }

   public void C() {
      if (this.g > 0) {
         if (this.g == 3) {
            this.sendActionBar(this.game.getMessages().getHeartbeat1st());
            this.playSound(ArcadeSound.NOTE_BASEDRUM, 1.0F, 1.0F);
         }

         this.g--;
         if (this.g == 1) {
            this.sendActionBar(this.game.getMessages().getHeartbeat2nd());
            this.playSound(ArcadeSound.NOTE_BASEDRUM, 1.0F, 1.2F);
         }
      } else {
         for (PropHuntGamer propHuntGamer : this.game.getTeam4().getList()) {
            if (Locations.b(propHuntGamer.toPlayer().getLocation(), this.player.getLocation()) <= 25.0) {
               this.g = 3;
               break;
            }
         }
      }
   }

   private void G() {
      PropHuntStatistics propHuntStatistics = this.game.getManager().getData(this.getUUID());
      if (propHuntStatistics.a()) {
         propHuntStatistics.a(propHuntStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            propHuntStatistics.d(propHuntStatistics.getCurrentWinStreak() + 1);
            if (propHuntStatistics.getWinStreak() < propHuntStatistics.getCurrentWinStreak()) {
               propHuntStatistics.c(propHuntStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            propHuntStatistics.d(0);
         }

         propHuntStatistics.b(propHuntStatistics.getLoses() + this.getLoses());
         propHuntStatistics.e(propHuntStatistics.d() + this.c);
         propHuntStatistics.f(propHuntStatistics.e() + this.d);
         this.b(propHuntStatistics.getMap());
         this.game.getManager().getStorage().e().b(propHuntStatistics);
         this.game.getManager().getStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String text) {
      if (this.prop != null) {
         if (text.equals("ability")) {
            return switch (PropHuntGamerSwitchTable.a[this.prop.getPropType().ordinal()]) {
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
         case "kills" -> String.valueOf(this.b);
         case "team" -> this.team == null ? this.game.getMessages().getTeamSpectator() : this.team.a();
         case "team_color" -> (this.team == null ? ChatColor.GOLD : (this.team == this.game.getTeam4() ? ChatColor.AQUA : ChatColor.RED)).toString();
         case "ability_cooldown" -> Strings.a(this.h, this.game.getSettings().getAbilityCooldown());
         case "grace_period" -> Strings.a(this.k, this.game.getSettings().getGracePeriod());
         default -> super.getVariable(text);
      };
   }

   @Override
   public Boolean getCondition(String text) {
      return !text.equals("SEEKER") ? super.getCondition(text) : this.team == null || this.team == this.game.getTeam2();
   }

   @Override
   public void leave() {
      this.G();
      this.game.getGamers().b(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (this.prop != null) {
            this.prop.setOwner((org.bukkit.entity.Player)null);
         }

         if (this.team != null) {
            this.team.getList().remove(this);
            this.team.getScoreboardTeam().removeEntry(this.getName());
         }

         this.game.y();
      }

      super.leave();
   }
}
