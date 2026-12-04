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
   private BlockPartySong c;
   private final Command d;
   private final BlockPartyStorage e;
   private final BlockPartyMessages f = new BlockPartyMessages();
   private final List<BlockPartyFloorPattern> g = new ArrayList<>();
   private final Map<UUID, BlockPartyStatistics> h = new HashMap<>();
   private final BlockPartyConfiguration i = new BlockPartyConfiguration();
   private final BlockPartyListener j = new BlockPartyListener(this);
   private final Map<String, BlockPartyConfiguration> k = new HashMap<>();
   private final BlockPartySessions l = new BlockPartySessions(this);
   private final Map<String, Supplier<String>> m = Map.of(
      "wins", this.f::ar, "win_streak", this.f::as, "current_win_streak", this.f::at, "loses", this.f::au, "points", this.f::av
   );

   public BlockPartyManager(DefaultEngine var1) {
      super(var1, "block-party", "Block Party");
      this.e = new BlockPartyStorage(this);
      this.d = new DefaultCommand(var1, this.getName(), "blockparty", new String[]{"bp"});
      this.n();
   }

   @Override
   public String a() {
      return "2.0";
   }

   @Override
   public Command i() {
      return this.d;
   }

   public BlockPartyStorage BAsBombLobbersStorage() {
      return this.e;
   }

   public BlockPartySessions getSessions() {
      return this.l;
   }

   public BlockPartyConfiguration D() {
      return this.i;
   }

   public BlockPartySettings EAsBombLobbersSettings() {
      return this.i.b();
   }

   public BlockPartyMessages F() {
      return this.f;
   }

   public BlockPartySong G() {
      return this.c;
   }

   public void a(BlockPartySong var1) {
      this.c = var1;
   }

   public List<BlockPartyFloorPattern> H() {
      return this.g;
   }

   @Override
   public void a(Player var1) {
      BlockPartyStatistics var2 = new BlockPartyStatistics(this, var1.getUniqueId(), var1.getName());
      this.e.e().a(var2);
      this.h.put(var1.getUniqueId(), var2);
   }

   public BlockPartyStatistics getData(UUID var1) {
      return this.h.get(var1);
   }

   @Override
   public void b(UUID var1) {
      this.h.remove(var1);
   }

   public Map<String, BlockPartyConfiguration> I() {
      return this.k;
   }

   @Override
   protected void n() {
      super.n();
      this.d.putExecutor(Path.of("create"), new BlockPartyCreateCommand(this));
      this.d.putExecutor(Path.of("spectate"), new SpectateGameCommand(this));
   }

   @Override
   protected void o() {
      super.o();
      this.a.a(new BlockPartyNoteBlockIntegration(this));
   }

   @Override
   protected void p() {
      super.p();
      this.b.put("music", "true");
   }

   @Override
   public Map<String, Supplier<String>> y() {
      return Map.of();
   }

   @Override
   public Map<String, Supplier<String>> z() {
      return this.m;
   }

   @Override
   public LeaderboardSource a(GameLeaderboardSettings var1) {
      return new StoredLeaderboard(this, var1, "block_party");
   }

   private void J() {
      File var1 = new File(this.c(), "tweaks/per game/");
      BlockPartyConfiguration var2 = new BlockPartyConfiguration();
      var2.a(this.f(), new File(var1, "id_1"));
      this.k.put("id_1", this.i);
      Files.a(var1, var1x -> {
         if (var1x.isDirectory()) {
            BlockPartyConfiguration var2x = new BlockPartyConfiguration();
            var2x.a(this.f(), var1x);
            this.k.put(var1x.getName(), var2x);
         }
      });
   }

   @Override
   protected void x() {
      super.x();
      this.i.a(this.d().getConfigManager(), this.c());
      this.J();
      this.K();
      this.L();
   }

   @Override
   public void start() {
      this.e.e().b();
      this.f().getTypeRegistry().register(BlockPartyFloorPattern.class, new BlockPartyColorPatternTypeToken());
      super.start();
      this.e().page().a(35, null, null);
      this.d().getAddonManager().registerListener(this.j);
   }

   private void K() {
      File var1 = new File(this.c(), "songs");
      if (var1.mkdirs()) {
         InputStream var2 = this.d().getPlugin().getResource("games/block-party/songs.zip");
         if (var2 == null) {
            return;
         }

         try {
            this.a(var1, new ZipInputStream(var2));
         } catch (IOException var4) {
            this.d().getLogger().sendError("Error while extracting songs: " + var4.getMessage());
         }
      }
   }

   private void a(File var1, ZipInputStream var2) throws IOException {
      ZipEntry var3;
      while ((var3 = var2.getNextEntry()) != null) {
         File var4 = new File(var1, var3.getName());

         try (FileOutputStream var5 = new FileOutputStream(var4)) {
            var5.write(var2.readAllBytes());
         }

         var2.closeEntry();
      }

      var2.close();
   }

   private void L() {
      File var1 = new File(this.c(), "floors");
      var1.mkdirs();
      File[] var2 = var1.listFiles();
      if (var2 != null) {
         for (File var6 : var2) {
            try (FileInputStream var7 = new FileInputStream(var6)) {
               BufferedImage var8 = ImageIO.read(var7);
               if (var8 != null) {
                  BlockPartyFloorPattern var9 = BlockPartyFloorPattern.a(var8);
                  if (var9 != null) {
                     this.g.add(var9);
                  }
               }
            } catch (IOException var12) {
            }
         }
      }
   }

   @Override
   public void stop() {
      super.stop();
      this.d().getAddonManager().unregisterListener(this.j);
   }
}
