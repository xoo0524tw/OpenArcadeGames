package ro.fr33styler.arcade.engine.party.internal;

import ro.fr33styler.arcade.engine.command.DefaultCommand;
import ro.fr33styler.arcade.engine.config.message.EngineMessages;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.party.command.PartyAcceptCommand;
import ro.fr33styler.arcade.engine.party.command.PartyDenyCommand;
import ro.fr33styler.arcade.engine.party.command.PartyInfoCommand;
import ro.fr33styler.arcade.engine.party.command.PartyInviteCommand;
import ro.fr33styler.arcade.engine.party.command.PartyKickCommand;
import ro.fr33styler.arcade.engine.party.command.PartyLeaveCommand;
import ro.fr33styler.arcade.engine.party.config.InternalPartySettings;
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.scheduler.BukkitTask;
import ro.fr33styler.arcade.api.engine.command.Command;
import ro.fr33styler.arcade.api.engine.party.PartyManager;
import ro.fr33styler.arcade.api.engine.util.Path;

public class InternalPartyManager implements PartyManager {
   private BukkitTask task;
   private final List<InternalParty> list = new ArrayList<>();
   private final Map<UUID, InternalParty> map = new HashMap<>();
   private final Listener listener = new InternalPartyListener(this);
   private final DefaultEngine engine;
   private final InternalPartySettings settings;
   private final Command command;

   public InternalPartyManager(DefaultEngine engine2, InternalPartySettings settings2) {
      this.engine = engine2;
      this.settings = settings2;
      this.command = new DefaultCommand(engine2, "Party", settings2.getCommand(), settings2.getAliases());
      this.registerCommands();
   }

   public EngineMessages getMessages() {
      return this.engine.getMessages();
   }

   public InternalPartySettings getSettings() {
      return this.settings;
   }

   public void registerCommands() {
      this.command.putExecutor(Path.of("accept"), new PartyAcceptCommand(this));
      this.command.putExecutor(Path.of("deny"), new PartyDenyCommand(this));
      this.command.putExecutor(Path.of("invite"), new PartyInviteCommand(this));
      this.command.putExecutor(Path.of("kick"), new PartyKickCommand(this));
      this.command.putExecutor(Path.of("leave"), new PartyLeaveCommand(this));
      this.command.putExecutor(Path.of("info"), new PartyInfoCommand(this));
   }

   public void load() {
      VersionAdapters.get().registerCommand(this.engine.getPlugin(), this.engine.getPlatform(), this.command, this.engine.getSettings().isUseBrigadierCommands());

      this.engine.getAddonManager().registerListener(this.listener);
      this.task = Bukkit.getScheduler().runTaskTimer(this.engine.getPlugin(), this::onTick, 0L, 20L);
   }

   public void unload() {
      this.task.cancel();
      this.engine.getAddonManager().unregisterListener(this.listener);
      VersionAdapters.get().unregisterCommand(this.engine.getPlatform(), this.command, this.engine.getSettings().isUseBrigadierCommands());
   }

   private void onTick() {
      this.list.removeIf(internalParty -> {
         internalParty.tickInvitations();
         if (Bukkit.getPlayer(internalParty.getLeader()) != null) {
            internalParty.setOfflinePurgeTimer(this.settings.getPurgeOfflinePartiesInSeconds());
         } else if (internalParty.getOfflinePurgeTimer() > 0) {
            internalParty.setOfflinePurgeTimer(internalParty.getOfflinePurgeTimer() - 1);
         }

         boolean flag = internalParty.getOfflinePurgeTimer() == 0 || internalParty.getMembers().isEmpty() && internalParty.getList().isEmpty();
         if (flag) {
            internalParty.forEach(this.map::remove);
         }

         return flag;
      });
   }

   public InternalParty getParty(UUID uuid) {
      return this.map.get(uuid);
   }

   public void registerMember(UUID uuid, String text, InternalParty internalParty) {
      this.map.put(uuid, internalParty);
      internalParty.getMap().put(uuid, text);
      if (uuid.equals(internalParty.getLeader())) {
         this.list.add(internalParty);
      }
   }

   public void removeMember(UUID uuid) {
      InternalParty internalParty = this.map.remove(uuid);
      if (internalParty != null) {
         internalParty.getMap().remove(uuid);
         if (internalParty.getLeader().equals(uuid)) {
            this.list.remove(internalParty);
         }
      }
   }
}
