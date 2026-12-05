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
   private int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int h;
   private int i;
   private MiniWallsKit kit;
   private ItemStack[] k;
   private ItemStack[] l;
   private MiniWallsTeamContext teamContext;
   private MiniWallsTeamContext teamContext3;
   private final MiniWallsGame game;
   private MiniWallsKit kit2 = MiniWallsKits.kit;
   private MiniWallsGamer q;

   public MiniWallsGamer(MiniWallsGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public MiniWallsKit getKit2() {
      return this.kit2;
   }

   public void setKit2(MiniWallsKit kit22) {
      this.kit2 = kit22;
   }

   public MiniWallsKit getKit() {
      return this.kit;
   }

   public void setKit(MiniWallsKit kit3) {
      this.kit = kit3;
   }

   public ItemStack[] n() {
      return this.k;
   }

   public void a(ItemStack[] items) {
      this.k = items;
   }

   public ItemStack[] o() {
      return this.l;
   }

   public void b(ItemStack[] items) {
      this.l = items;
   }

   public void c(int index) {
      this.h = index;
   }

   public MiniWallsGame getGame() {
      return this.game;
   }

   public int r() {
      return this.b;
   }

   public void d(int index) {
      this.b = index;
   }

   public int s() {
      return this.c;
   }

   public void e(int index) {
      this.c = index;
   }

   public int t() {
      return this.d;
   }

   public void f(int index) {
      this.d = index;
   }

   public int u() {
      return this.e;
   }

   public void g(int index) {
      this.e = index;
   }

   public int v() {
      return this.f;
   }

   public void h(int index) {
      this.f = index;
   }

   public int w() {
      return this.g;
   }

   public void i(int index) {
      this.g = index;
   }

   public MiniWallsTeamContext getTeamContext() {
      return this.teamContext;
   }

   public void setTeamContext(MiniWallsTeamContext teamContext2) {
      this.teamContext = teamContext2;
   }

   public MiniWallsTeamContext getTeamContext3() {
      return this.teamContext3;
   }

   public void setTeamContext3(MiniWallsTeamContext teamContext32) {
      this.teamContext3 = teamContext32;
   }

   public void a(MiniWallsGamer miniWallsGamer) {
      this.q = miniWallsGamer;
   }

   public MiniWallsGamer z() {
      return this.q;
   }

   public void j(int index) {
      this.i = index;
   }

   private void c(boolean flag) {
      MiniWallsStatistics miniWallsStatistics = this.game.getManager().getData(this.getUUID());
      this.b(miniWallsStatistics.getMap());
      if (flag) {
         this.game.getManager().a(this.getUUID(), this);
      } else if (miniWallsStatistics.a()) {
         this.game.getManager().getStorage().e().c(miniWallsStatistics);
      }
   }

   @Override
   public String getVariable(String text) {
      return switch (text) {
         case "respawn" -> String.valueOf(this.h);
         case "kit" -> this.kit2.a(this.game.getMessages());
         case "color" -> (this.teamContext == null ? ChatColor.GOLD : this.teamContext.getTeamSettings().getColor().getChatColor()).toString();
         case "team" -> this.teamContext == null ? this.game.getMessages().getColorSpectator() : this.teamContext.getTeamSettings().getColor().a(this.game.getMessages());
         case "deaths" -> String.valueOf(this.b);
         case "kills" -> String.valueOf(this.c);
         case "final_kills" -> String.valueOf(this.d);
         case "arrows_shot" -> String.valueOf(this.e);
         default -> super.getVariable(text);
      };
   }

   @Override
   public void leave() {
      this.game.getGamers().b(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         this.game.getViewers().a(this.player);
         if (this.getSpectatorOptions().g()) {
            this.c(false);
         } else {
            this.teamContext.getMembers().remove(this);
            this.teamContext.getScoreboardTeam().removeEntry(this.player.getName());

            for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
               if (miniWallsGamer.z() == this) {
                  miniWallsGamer.a((MiniWallsGamer)null);
               }
            }

            if (this.teamContext.isWitherAlive()) {
               this.kit = this.kit2;
               this.k = this.player.getInventory().getContents();
               this.l = this.player.getInventory().getArmorContents();
               this.game.A().put(this.player.getUniqueId(), new MiniWallsTeam(this));
               this.game.getManager().getSessions().e().put(this.player.getUniqueId(), this.game.getMap().getId());
               this.c(false);
            } else {
               this.c(true);
               this.game.E();
            }
         }
      } else {
         this.c(this.game.getPhase() != this.game.getPhaseLifecycle().getWaiting());
      }

      super.leave();
   }

   public MiniWallsGamer A() {
      double doubleVal = 0.0;
      MiniWallsGamer miniWallsGamer = null;

      for (MiniWallsGamer miniWallsGamer2 : this.game.getGamers()) {
         if (!miniWallsGamer2.f() && miniWallsGamer2.getTeamContext() != this.teamContext) {
            double doubleVal2 = this.player.getLocation().distanceSquared(this.player.getLocation());
            if (miniWallsGamer == null || doubleVal > doubleVal2) {
               miniWallsGamer = miniWallsGamer2;
               doubleVal = doubleVal2;
            }
         }
      }

      return miniWallsGamer;
   }

   private void a(MiniWallsKit kit22, int index) {
      if (this.kit2 == kit22) {
         this.player.sendMessage(this.game.getMessages().getGuiKitAlready());
      } else {
         this.kit2 = kit22;
         this.player.sendMessage(this.game.getMessages().getGuiKitSelected().a(this));
         this.k(index);
      }

      VersionAdapters.get().playSound(this.player, ArcadeSound.STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
   }

   private void c(MiniWallsTeamContext teamContext32) {
      if (this.teamContext3 == teamContext32) {
         this.player.sendMessage(this.game.getMessages().getGuiTeamAlready());
         this.playSound(ArcadeSound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
      } else {
         this.teamContext3 = teamContext32;
         this.playSound(ArcadeSound.STONE_BUTTON_CLICK_ON, 1.0F, 1.0F);
         this.player.sendMessage(this.game.getMessages().getGuiTeamSelected().a(teamContext32));
         this.B();
      }
   }

   public void k(int index) {
      int index2 = index;

      for (MiniWallsKit miniWallsKit : MiniWallsKits.getKits()) {
         this.getHotbar().a(index2++, () -> this.a(miniWallsKit, index), miniWallsKit.a(this.game.getMessages(), this.kit2));
      }
   }

   public void B() {
      int index = 4;

      for (MiniWallsTeamContext miniWallsTeamContext : this.game.getTeamContexts()) {
         ItemBuilder itemBuilder = miniWallsTeamContext.getTeamSettings().getColor().createWoolItemBuilder();
         itemBuilder.setDisplayName(this.game.getMessages().getGuiTeamFormat().a(miniWallsTeamContext));
         if (this.teamContext3 == miniWallsTeamContext) {
            itemBuilder.addEnchant(VersionAdapters.get().getInfinityEnchantment(), 1).addFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
         }

         this.getHotbar().a(index++, () -> this.c(miniWallsTeamContext), itemBuilder.build());
      }
   }

   public void C() {
      this.b++;
      this.player.playEffect(EntityEffect.HURT);
      Skeleton skeleton = (Skeleton)this.player.getWorld().spawn(this.player.getLocation(), Skeleton.class);
      VersionAdapters.get().copyPlayerEquipment(this.player, skeleton);
      this.game.z().add(skeleton);
      skeleton.damage(skeleton.getHealth());
      if (this.q != null) {
         this.q.e(this.q.s() + 1);
         this.q.playSound(ArcadeSound.ARROW_HIT_PLAYER, 1.0F, 1.0F);
         if (!this.q.f()) {
            this.q.player.setHealth(Math.min(20.0, this.q.player.getHealth() + this.q.getKit2().d()));
         }
      }

      if (this.teamContext.isWitherAlive()) {
         this.kit = this.kit2;
         this.k = this.player.getInventory().getContents();
         this.l = this.player.getInventory().getArmorContents();
         this.h = Locations.b(this.player.getLocation(), this.teamContext.getTeamSettings().getSpawn()) <= this.game.getSettings().getIncreasedSpawnTimeDistance() ? 12 : 6;
         this.a(true);
         this.k(3);
      } else {
         this.b(true);
         this.teamContext.getMembers().remove(this);
         this.player.teleport(this.game.getMap().getSpectator());
         if (this.q != null) {
            this.q.f(this.q.t() + 1);
         }

         for (MiniWallsGamer miniWallsGamer : this.game.getGamers()) {
            if (miniWallsGamer.q == miniWallsGamer) {
               miniWallsGamer.q = null;
            }
         }

         this.game.E();
      }

      this.q = null;
   }

   public void b(long longVal) {
      if (longVal % 20L == 0L && this.f() && this.getSpectatorOptions().f()) {
         if (this.h > 0) {
            this.h--;
            this.sendTitle(this.game.getMessages().getRespawnTitle(), this.game.getMessages().getRespawnSubtitle().a(this), 0, 30, 0);
         } else {
            this.a(false);
            this.getHotbar().a();
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
            if (this.kit == this.kit2) {
               this.player.getInventory().setContents(this.k);
               this.player.getInventory().setItem(8, new ItemStack(Material.ARROW, this.kit2.b()));
            } else {
               this.kit2.a(this, false);

               for (ItemStack item : this.k) {
                  if (item != null && Materials.a(item.getType())) {
                     this.player.getInventory().addItem(new ItemStack[]{item});
                  }
               }
            }

            this.player.getInventory().setArmorContents(this.l);
            this.player.teleport(this.teamContext.getTeamSettings().getSpawn());
         }
      }

      if (this.i > 0) {
         this.i--;
         if (this.f()) {
            this.player.setExp(0.0F);
         } else if (this.i == 0) {
            ItemStack item2 = this.player.getInventory().getItem(8);
            if (item2 == null) {
               item2 = new ItemStack(Material.ARROW);
               item2.setAmount(0);
            }

            item2.setAmount(item2.getAmount() + 1);
            if (item2.getAmount() < this.kit2.b()) {
               this.i = this.kit2.c() * 20;
            }

            VersionAdapters.get().playSound(this.player, ArcadeSound.ITEM_PICKUP, 1.0F, 1.0F);
            this.player.getInventory().setItem(8, item2);
            this.player.setExp(0.0F);
         } else if (longVal % 2L == 0L) {
            this.player.setExp(1.0F - this.i / (this.kit2.c() * 20.0F));
         }
      }
   }

   @Override
   public void a(Map<String, String> map) {
      super.a(map);
      this.kit2 = MiniWallsKits.a((String)map.get("kit"));
      if (!this.f()) {
         this.k(0);
      }
   }

   @Override
   public void b(Map<String, String> map) {
      super.b(map);
      map.put("kit", this.kit2.a());
   }
}
