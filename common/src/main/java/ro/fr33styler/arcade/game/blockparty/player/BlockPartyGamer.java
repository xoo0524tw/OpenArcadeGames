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
   private int points;
   private int powerUpsUsed;
   private boolean musicEnabled;
   private final BlockPartyGame game;

   public BlockPartyGamer(BlockPartyGame game2, DefaultUser defaultUser) {
      super(defaultUser);
      this.game = game2;
   }

   public BlockPartyGame getGame() {
      return this.game;
   }

   public int getPoints() {
      return this.points;
   }

   public void setPoints(int index) {
      this.points = index;
   }

   public int getPowerUpsUsed() {
      return this.powerUpsUsed;
   }

   public void setPowerUpsUsed(int index) {
      this.powerUpsUsed = index;
   }

   public boolean isMusicEnabled() {
      return this.musicEnabled;
   }

   public void updateMusicToggleItem() {
      Runnable runnable = () -> {
         this.musicEnabled = !this.musicEnabled;
         this.updateMusicToggleItem();
         this.playSound(ArcadeSound.UI_BUTTON_CLICK, 1.0F, 1.0F);
      };
      String text = this.musicEnabled ? this.game.getMessages().getWaitingMusicOn() : this.game.getMessages().getWaitingMusicOff();
      this.getHotbar().setSlot(7, runnable, new ItemBuilder(Material.JUKEBOX).setDisplayName(text).build());
   }

   public void eliminate() {
      this.setLoses(this.getLoses() + 1);
      this.setSpectator(true);
      this.teleport(this.game.getMap().getSpectator());
      this.game.getGamers().broadcast(this.game.getMessages().getPlayerEliminated(), this);
   }

   public void activatePowerUpBlock() {
      Block block = this.game.getBlockHologram().block();
      block.setType(Material.AIR);
      this.game.getViewers().unregister(this.game.getBlockHologram().hologram());
      this.game.setBlockHologram((ro.fr33styler.arcade.game.blockparty.floor.hologram.BlockPartyBlockHologram)null);
      switch (Randoms.current().nextInt(7)) {
         case 0:
            this.triggerBombPowerUp(block);
            break;
         case 1:
            this.giveNightVisionPowerUp();
            break;
         case 2:
            this.giveJumpBoostPowerUp();
            break;
         case 3:
            this.giveEnderPearlPowerUp();
            break;
         case 4:
            this.applyBlindnessCurse();
            break;
         case 5:
            this.applyJumpCurse();
            break;
         case 6:
            this.applyRandomTeleportCurse();
      }
   }

   private void triggerBombPowerUp(Block block) {
      BlockFloodFill.forEachInRadius(4, block.getRelative(0, -1, 0), block2 -> {
         if (this.game.getMap().getFloorZone().contains(block2) && Randoms.current().nextFloat() <= 0.9F) {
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

   private void giveNightVisionPowerUp() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.NIGHT_VISION, 210, 0, false, false, false));
      this.sendMessage(this.game.getMessages().getPowerUpNightVision());
      this.notifyPowerUpAccepted();
   }

   private void giveJumpBoostPowerUp() {
      this.player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.FEATHER).setDisplayName(this.game.getMessages().getPowerUpJumpBoost()).build()});
      this.notifyPowerUpAccepted();
   }

   private void giveEnderPearlPowerUp() {
      this.player.getInventory().addItem(new ItemStack[]{new ItemBuilder(Material.ENDER_PEARL).setDisplayName(this.game.getMessages().getPowerUpTeleport()).build()});
      this.notifyPowerUpAccepted();
   }

   private void applyBlindnessCurse() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.BLINDNESS, 210, 0, false, false, false));
      this.sendMessage(this.game.getMessages().getPowerUpBlindness());
      this.notifyPowerUpAccepted();
   }

   private void applyJumpCurse() {
      this.player.addPotionEffect(VersionAdapters.get().createPotionEffect(PotionEffectType.JUMP, 210, 250, false, false, false));
      this.sendMessage(this.game.getMessages().getPowerUpJumpCurse());
      this.notifyPowerUpAccepted();
   }

   private void applyRandomTeleportCurse() {
      Cuboid cuboid = this.game.getMap().getFloorZone();
      int index = Randoms.current().nextInt(cuboid.getMax().getBlockX() - cuboid.getMin().getBlockX() + 1);
      int index2 = Randoms.current().nextInt(cuboid.getMax().getBlockZ() - cuboid.getMin().getBlockZ() + 1);
      this.player.teleport(Locations.copy(cuboid.getMin()).add(index, 1.0, index2));
      this.sendMessage(this.game.getMessages().getPowerUpTeleportCurse());
      this.notifyPowerUpAccepted();
   }

   private void notifyPowerUpAccepted() {
      for (BlockPartyGamer blockPartyGamer : this.game.getGamers()) {
         blockPartyGamer.playSound(ArcadeSound.PLAYER_LEVELUP, 1.0F, 1.0F);
         blockPartyGamer.sendMessage(this.game.getMessages().getPowerUpAccepted(), this);
      }
   }

   private void saveStatistics() {
      BlockPartyStatistics blockPartyStatistics = this.game.getManager().getData(this.getUUID());
      if (blockPartyStatistics.isLoaded()) {
         blockPartyStatistics.setWins(blockPartyStatistics.getWins() + this.getWins());
         if (this.getWins() > 0) {
            blockPartyStatistics.setCurrentWinStreak(blockPartyStatistics.getCurrentWinStreak() + 1);
            if (blockPartyStatistics.getWinStreak() < blockPartyStatistics.getCurrentWinStreak()) {
               blockPartyStatistics.setWinStreak(blockPartyStatistics.getCurrentWinStreak());
            }
         } else if (this.getLoses() > 0) {
            blockPartyStatistics.setCurrentWinStreak(0);
         }

         blockPartyStatistics.setLoses(blockPartyStatistics.getLoses() + this.getLoses());
         blockPartyStatistics.setPoints(blockPartyStatistics.getPoints() + this.points);
         this.saveProperties(blockPartyStatistics.getMap());
         this.game.getManager().getStorage().getStatisticsRepository().saveStatistics(blockPartyStatistics);
         this.game.getManager().getStorage().getStatisticsRepository().savePeriodicStatistics(this);
      }
   }

   @Override
   public String getVariable(String text) {
      if (text.equals("power_ups")) {
         return String.valueOf(this.powerUpsUsed);
      } else {
         return text.equals("points") ? String.valueOf(this.points) : super.getVariable(text);
      }
   }

   @Override
   public void loadProperties(Map<String, String> map) {
      super.loadProperties(map);
      this.musicEnabled = Boolean.parseBoolean((String)map.get("music"));
      this.updateMusicToggleItem();
   }

   @Override
   public void saveProperties(Map<String, String> map) {
      super.saveProperties(map);
      map.put("music", String.valueOf(this.musicEnabled));
   }

   @Override
   public void leave() {
      this.saveStatistics();
      this.game.getGamers().remove(this);
      if (this.game.getPhase() == this.game.getPhaseLifecycle().getEnding()) {
         for (Npc npc : this.game.getPodiumNpcs()) {
            npc.removeFromTabList(this.player);
            npc.setVisible(this.player, false);
         }
      } else if (this.game.getPhase() == this.game.getPhaseLifecycle().getPlaying()) {
         if (this.game.getGamers().getAliveCount() == 1) {
            this.game.finishGame();
         } else {
            if (this.game.getMusic() != null) {
               this.game.getMusic().removePlayer(this.player);
            }

            this.game.getCollisionTeam().removeEntry(this.player.getName());
            this.game.getBossBar().removePlayer(this.player);
         }
      }

      super.leave();
   }
}
