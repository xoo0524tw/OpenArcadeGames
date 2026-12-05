package ro.fr33styler.arcade.game.blockparty;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.leaderboard.config.GameLeaderboardSettings;
import ro.fr33styler.arcade.engine.leaderboard.model.StoredLeaderboard;
import ro.fr33styler.arcade.engine.leaderboard.spi.LeaderboardSource;
import ro.fr33styler.arcade.engine.spectator.command.SpectateGameCommand;
import ro.fr33styler.arcade.game.blockparty.command.BlockPartyCreateCommand;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartyConfiguration;
import ro.fr33styler.arcade.game.blockparty.config.BlockPartySettings;
import ro.fr33styler.arcade.game.blockparty.config.message.BlockPartyMessages;
import ro.fr33styler.arcade.game.blockparty.floor.BlockPartyFloorPattern;
import ro.fr33styler.arcade.game.blockparty.floor.codec.BlockPartyColorPatternTypeToken;
import ro.fr33styler.arcade.game.blockparty.listener.BlockPartyListener;
import ro.fr33styler.arcade.game.blockparty.music.BlockPartyNoteBlockIntegration;
import ro.fr33styler.arcade.game.blockparty.music.BlockPartySong;
import ro.fr33styler.arcade.game.blockparty.session.BlockPartySessions;
import ro.fr33styler.arcade.game.blockparty.statistics.BlockPartyStatistics;
import ro.fr33styler.arcade.game.blockparty.storage.BlockPartyStorage;
import ro.fr33styler.arcade.support.io.Files;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.imageio.ImageIO;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.util.Path;

public class BlockPartyManager extends AbstractGameManager {
   private BlockPartySong blockPartySong;
   private final Command command;
   private final BlockPartyStorage storage;
   private final BlockPartyMessages messages = new BlockPartyMessages();
   private final List<BlockPartyFloorPattern> list = new ArrayList<>();
   private final Map<UUID, BlockPartyStatistics> playerStatistics = new HashMap<>();
   private final BlockPartyConfiguration configuration = new BlockPartyConfiguration();
   private final BlockPartyListener listener = new BlockPartyListener(this);
   private final Map<String, BlockPartyConfiguration> perGameConfigurations = new HashMap<>();
   private final BlockPartySessions sessions = new BlockPartySessions(this);
   private final Map<String, Supplier<String>> leaderboardSources = Map.of(
      "wins", this.messages::getStatisticWins, "win_streak", this.messages::getStatisticWinStreak, "current_win_streak", this.messages::getStatisticCurrentWinStreak, "loses", this.messages::getStatisticLoses, "points", this.messages::getStatisticPoints
   );

   public BlockPartyManager(DefaultEngine defaultEngine) {
      super(defaultEngine, "block-party", "Block Party");
      this.storage = new BlockPartyStorage(this);
      this.command = new DefaultCommand(defaultEngine, this.getName(), "blockparty", new String[]{"bp"});
      this.registerCommands();
   }

   @Override
   public String getVersion() {
      return "2.0";
   }

   @Override
   public Command getCommand() {
      return this.command;
   }

   public BlockPartyStorage getStorage() {
      return this.storage;
   }

   public BlockPartySessions getSessions() {
      return this.sessions;
   }

   public BlockPartyConfiguration getConfiguration() {
      return this.configuration;
   }

   public BlockPartySettings getSettings() {
      return this.configuration.getSettings();
   }

   public BlockPartyMessages getMessages() {
      return this.messages;
   }

   public BlockPartySong getBlockPartySong() {
      return this.blockPartySong;
   }

   public void setBlockPartySong(BlockPartySong blockPartySong2) {
      this.blockPartySong = blockPartySong2;
   }

   public List<BlockPartyFloorPattern> getList() {
      return this.list;
   }

   @Override
   public void loadPlayerData(Player player) {
      BlockPartyStatistics blockPartyStatistics = new BlockPartyStatistics(this, player.getUniqueId(), player.getName());
      this.storage.getStatisticsRepository().loadStatistics(blockPartyStatistics);
      this.playerStatistics.put(player.getUniqueId(), blockPartyStatistics);
   }

   public BlockPartyStatistics getData(UUID uuid) {
      return this.playerStatistics.get(uuid);
   }

   @Override
   public void unloadPlayerData(UUID uuid) {
      this.playerStatistics.remove(uuid);
   }

   public Map<String, BlockPartyConfiguration> getPerGameConfigurations() {
      return this.perGameConfigurations;
   }

   @Override
   protected void registerCommands() {
      super.registerCommands();
      this.command.putExecutor(Path.of("create"), new BlockPartyCreateCommand(this));
      this.command.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   protected void registerIntegrations() {
      super.registerIntegrations();
      this.integrations.register(new BlockPartyNoteBlockIntegration(this));
   }

   @Override
   protected void initDefaultProperties() {
      super.initDefaultProperties();
      this.defaultProperties.put("music", "true");
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardTitles() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> getLeaderboardSources() {
      return this.leaderboardSources;
   }

   @Override
   public LeaderboardSource createLeaderboardSource(GameLeaderboardSettings gameLeaderboardSettings) {
      return new StoredLeaderboard(this, gameLeaderboardSettings, "block_party");
   }

   private void loadPerGameConfigurations() {
      File file = new File(this.getDataFolder(), "tweaks/per game/");
      BlockPartyConfiguration blockPartyConfiguration = new BlockPartyConfiguration();
      blockPartyConfiguration.load(this.getConfigManager(), new File(file, "id_1"));
      this.perGameConfigurations.put("id_1", this.configuration);
      Files.forEachChild(file, file2 -> {
         if (file2.isDirectory()) {
            BlockPartyConfiguration blockPartyConfiguration2 = new BlockPartyConfiguration();
            blockPartyConfiguration2.load(this.getConfigManager(), file2);
            this.perGameConfigurations.put(file2.getName(), blockPartyConfiguration2);
         }
      });
   }

   @Override
   protected void reloadConfig() {
      super.reloadConfig();
      this.configuration.load(this.getEngine().getConfigManager(), this.getDataFolder());
      this.loadPerGameConfigurations();
      this.extractDefaultSongs();
      this.loadFloorPatterns();
   }

   @Override
   public void start() {
      this.storage.getStatisticsRepository().createTables();
      this.getConfigManager().getTypeRegistry().register(BlockPartyFloorPattern.class, new BlockPartyColorPatternTypeToken());
      super.start();
      this.getMenuPage().page().setSlot(35, null, null);
      this.getEngine().getAddonManager().registerListener(this.listener);
   }

   private void extractDefaultSongs() {
      File file = new File(this.getDataFolder(), "songs");
      if (file.mkdirs()) {
         InputStream inputStream = this.getEngine().getPlugin().getResource("games/block-party/songs.zip");
         if (inputStream == null) {
            return;
         }

         try {
            this.extractZipEntries(file, new ZipInputStream(inputStream));
         } catch (IOException ex) {
            this.getEngine().getLogger().sendError("Error while extracting songs: " + ex.getMessage());
         }
      }
   }

   private void extractZipEntries(File file, ZipInputStream zipInputStream) throws IOException {
      ZipEntry zipEntry;
      while ((zipEntry = zipInputStream.getNextEntry()) != null) {
         File file2 = new File(file, zipEntry.getName());

         try (FileOutputStream var5 = new FileOutputStream(file2)) {
            var5.write(zipInputStream.readAllBytes());
         }

         zipInputStream.closeEntry();
      }

      zipInputStream.close();
   }

   private void loadFloorPatterns() {
      File file = new File(this.getDataFolder(), "floors");
      file.mkdirs();
      File[] files = file.listFiles();
      if (files != null) {
         for (File file2 : files) {
            try (FileInputStream var7 = new FileInputStream(file2)) {
               BufferedImage bufferedImage = ImageIO.read(var7);
               if (bufferedImage != null) {
                  BlockPartyFloorPattern blockPartyFloorPattern = BlockPartyFloorPattern.fromImage(bufferedImage);
                  if (blockPartyFloorPattern != null) {
                     this.list.add(blockPartyFloorPattern);
                  }
               }
            } catch (IOException ex) {
            }
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.getEngine().getAddonManager().unregisterListener(this.listener);
   }
}
