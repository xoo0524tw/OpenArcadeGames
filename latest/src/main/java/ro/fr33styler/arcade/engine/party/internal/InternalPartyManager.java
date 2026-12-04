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
import ro.fr33styler.arcade.platform.bukkit.command.BukkitCommands;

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
   private BukkitTask a;
   private final List<InternalParty> b = new ArrayList<>();
   private final Map<UUID, InternalParty> c = new HashMap<>();
   private final Listener d = new InternalPartyListener(this);
   private final DefaultEngine e;
   private final InternalPartySettings f;
   private final Command g;

   public InternalPartyManager(DefaultEngine var1, InternalPartySettings var2) {
      this.e = var1;
      this.f = var2;
      this.g = new DefaultCommand(var1, "Party", var2.a(), var2.b());
      this.c();
   }

   public EngineMessages a() {
      return this.e.g();
   }

   public InternalPartySettings b() {
      return this.f;
   }

   public void c() {
      this.g.putExecutor(Path.of("accept"), new PartyAcceptCommand(this));
      this.g.putExecutor(Path.of("deny"), new PartyDenyCommand(this));
      this.g.putExecutor(Path.of("invite"), new PartyInviteCommand(this));
      this.g.putExecutor(Path.of("kick"), new PartyKickCommand(this));
      this.g.putExecutor(Path.of("leave"), new PartyLeaveCommand(this));
      this.g.putExecutor(Path.of("info"), new PartyInfoCommand(this));
   }

   public void load() {
      if (this.e.f().d()) {
         this.e.k().a(this.g);
         Bukkit.getScheduler().runTask(this.e.getPlugin(), () -> BukkitCommands.c(this.g));
      } else {
         BukkitCommands.a(this.g);
      }

      this.e.getAddonManager().registerListener(this.d);
      this.a = Bukkit.getScheduler().runTaskTimer(this.e.getPlugin(), this::d, 0L, 20L);
   }

   public void unload() {
      this.a.cancel();
      this.e.getAddonManager().unregisterListener(this.d);
      if (this.e.f().d()) {
         this.e.k().b(this.g);
      } else {
         BukkitCommands.b(this.g);
      }
   }

   private void d() {
      this.b.removeIf(var1 -> {
         var1.e();
         if (Bukkit.getPlayer(var1.getLeader()) != null) {
            var1.a(this.f.c());
         } else if (var1.a() > 0) {
            var1.a(var1.a() - 1);
         }

         boolean var2 = var1.a() == 0 || var1.getMembers().isEmpty() && var1.d().isEmpty();
         if (var2) {
            var1.forEach(this.c::remove);
         }

         return var2;
      });
   }

   public InternalParty getParty(UUID var1) {
      return this.c.get(var1);
   }

   public void a(UUID var1, String var2, InternalParty var3) {
      this.c.put(var1, var3);
      var3.c().put(var1, var2);
      if (var1.equals(var3.getLeader())) {
         this.b.add(var3);
      }
   }

   public void b(UUID var1) {
      InternalParty var2 = this.c.remove(var1);
      if (var2 != null) {
         var2.c().remove(var1);
         if (var2.getLeader().equals(var1)) {
            this.b.remove(var2);
         }
      }
   }
}
