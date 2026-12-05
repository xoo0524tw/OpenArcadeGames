package ro.fr33styler.arcade.game.blockparty.player;

import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.item.ItemBuilder;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.world.block.BlockFloodFill;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.region.Cuboid;
import ro.fr33styler.arcade.game.blockparty.BlockPartyGame;
import ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram;
import ro.fr33styler.arcade.game.blockparty.statistics.BlockPartyStatistics;
import ro.fr33styler.arcade.platform.api.npc.Npc;
import ro.fr33styler.arcade.support.random.Randoms;

import java.util.Map;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import ro.fr33styler.arcade.platform.compat.ArcadeSound;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public class BlockPartyGamer extends BaseGamer {
   private int b;
   private int c;
   private boolean d;
   private final BlockPartyGame game;

   public BlockPartyGamer(BlockPartyGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public BlockPartyGame getGame() {
      return this.game;
   }

   public int m() {
      return this.b;
   }

   public void c(int index) {
      this.b = index;
   }

   public int n() {
      return this.c;
   }

   public void d(int index) {
      this.c = index;
   }

   public boolean o() {
      return this.d;
   }

   public void q() {
      Runnable runnable = () -> {
         this.d = !this.d;
         this.q();
         this.playSound(ArcadeSound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      };
      String text = this.d ? this.game.getMessages().getWaitingMusicOn() : this.game.getMessages().getWaitingMusicOff();
      this.getHotbar().a(7, runnable, new ItemBuilder(Material.JUKEBOX).setDisplayName(text).build());
   }

   public void r() {
      this.b(this.getLoses() + 1);
      this.b(true);
      this.a(this.game.getMap().getSpectator());
      this.game.getGamers().a(this.game.getMessages().getPlayerEliminated(), this);
   }

   public void s() {
      Block block = this.game.getBlockHologram().block();
      block.setType(Material.AIR);
      this.game.getViewers().b(this.game.getBlockHologram().hologram());
      this.game.setBlockHologram((ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram)null);
      switch (Randoms.a().nextInt(7)) {
         case 0:
            this.a(block);
            break;
         case 1:
            this.t();
            break;
         case 2:
            this.u();
            break;
         case 3:
            this.v();
            break;
         case 4:
            this.w();
            break;
         case 5:
            this.x();
            break;
         case 6:
            this.y();
      }
   }

   private void a(Block block) {
      BlockFloodFill.a(4, block.getRelative(0, -1, 0), block2 -> {
         if (this.game.getMap().getFloorZone().a(block2) && Randoms.a().nextFloat() <= 0.9F) {
            VersionAdapters.get().setBlockPartyBlock(
               this.game.getEngine().getPlatform(),
               block2,
               this.game.getSettings().getFloorType().ordinal(),
               this.game.getCurrentColor().toArcadeColor()
            );
         }
      });

      for (BlockPartyGamer blockPartyGamer : this.game.getGamers()) {
         blockPartyGamer.playSound(ArcadeSound.GENERIC_EXPLODE, 1.0F, 1.0F);
         blockPartyGamer.sendMessage(this.game.getMessages().getPowerUpBomb(), this);
      }
   }

   private void t() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.NIGHT_VISION, 210, 0, false, false, false));
      this.a(this.game.getMessages().getPowerUpNightVision());
      this.z();
   }

   private void u() {
      this.player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.FEATHER).setDisplayName(this.game.getMessages().getPowerUpJumpBoost()).build()});
      this.z();
   }

   private void v() {
      this.player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.ENDER_PEARL).setDisplayName(this.game.getMessages().getPowerUpTeleport()).build()});
      this.z();
   }

   private void w() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.BLINDNESS, 210, 0, false, false, false));
      this.a(this.game.getMessages().getPowerUpBlindness());
      this.z();
   }

   private void x() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.JUMP, 210, 250, false, false, false));
      this.a(this.game.getMessages().getPowerUpJumpCurse());
      this.z();
   }

   private void y() {
      Cuboid cuboid = this.game.getMap().getFloorZone();
      int index = Randoms.a().nextInt(cuboid.c().getBlockX() - cuboid.b().getBlockX() + 1);
      int index2 = Randoms.a().nextInt(cuboid.c().getBlockZ() - cuboid.b().getBlockZ() + 1);
      this.player.teleport(Locations.a(cuboid.b()).add(index, 1.0, index2));
      this.a(this.game.getMessages().getPowerUpTeleportCurse());
      this.z();
   }

   private void z() {
      for (BlockPartyGamer blockPartyGamer : this.game.getGamers()) {
         blockPartyGamer.playSound(ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
         blockPartyGamer.sendMessage(this.game.getMessages().getPowerUpAccepted(), this);
      }
   }

   private void A() {
      BlockPartyStatistics blockPartyStatistics = this.game.getManager().getData(this.getUUID());
      if (blockPartyStatistics.a()) {
         blockPartyStatistics.a(blockPartyStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            blockPartyStatistics.d(blockPartyStatistics.getCurrentWinStreak() + 1);
            if (blockPartyStatistics.getWinStreak() < blockPartyStatistics.getCurrentWinStreak()) {
               blockPartyStatistics.c(blockPartyStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            blockPartyStatistics.d(0);
         }

         blockPartyStatistics.b(blockPartyStatistics.getLoses() + this.getLoses());
         blockPartyStatistics.e(blockPartyStatistics.d() + this.b);
         this.b(blockPartyStatistics.getMap());
         this.game.getManager().getStorage().e().b(blockPartyStatistics);
         this.game.getManager().getStorage().e().a(this);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("power_ups")) {
         return String.valueOf(this.c);
      } else {
         return text.equals("points") ? String.valueOf(this.b) : super.getVariable(text);
      }
   }

   @Override
   public void a(Map<String, String> map) {
      super.a(map);
      this.d = Boolean.parseBoolean((String)map.get("music"));
      this.q();
   }

   @Override
   public void b(Map<String, String> map) {
      super.b(map);
      map.put("music", String.valueOf(this.d));
   }

   @Override
   public void leave() {
      this.A();
      this.game.getGamers().b(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getEnding()) {
         for (Npc npc : this.game.getPodiumNpcs()) {
            npc.removeFromTabList(this.player);
            npc.setVisible(this.player, false);
         }
      } else if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (this.game.getGamers().a() == 1) {
            this.game.finishGame();
         } else {
            if (this.game.getMusic() != null) {
               this.game.getMusic().b(this.player);
            }

            this.game.getCollisionTeam().removeEntry(this.player.getName());
            this.game.getBossBar().removePlayer(this.player);
         }
      }

      super.leave();
   }
}
