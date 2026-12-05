package ro.fr33styler.arcade.integration.party;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.party.config.PartySettings;
import ro.fr33styler.arcade.engine.party.internal.InternalPartyManager;
import ro.fr33styler.arcade.integration.party.none.NoPartyManager;
import ro.fr33styler.arcade.integration.party.pafspigot.PafSpigotPartyManager;
import ro.fr33styler.arcade.integration.party.parties.PartiesManager;
import ro.fr33styler.arcade.integration.party.partyandfriends.PartyAndFriendsManager;
import ro.fr33styler.arcade.integration.party.voxy.VoxyPartyManager;

import ro.fr33styler.arcade.api.engine.party.PartyManager;

public class PartyManagerFactory {
   private final DefaultEngine engine;
   private PartyManager b = NoPartyManager.a;
   private final PartySettings settings = new PartySettings();

   public PartyManagerFactory(DefaultEngine engine2) {
      this.engine = engine2;
   }

   public void a() {
      this.b = (PartyManager)(switch (this.settings.getMode()) {
         case "Internal" -> new InternalPartyManager(this.engine, this.settings.getInternal());
         case "PartyAndFriends" -> new PafSpigotPartyManager();
         case "PartyAndFriendsSpigot" -> new PartyAndFriendsManager();
         case "Parties" -> new PartiesManager();
         case "Voxy" -> new VoxyPartyManager();
         default -> NoPartyManager.a;
      });
      if (!this.b.hasDependency()) {
         this.b = NoPartyManager.a;
         this.engine.getLogger().sendError(this.settings.getMode() + " dependency not found!");
      }

      this.b.load();
   }

   public void b() {
      this.b.unload();
   }

   public PartyManager c() {
      return this.b;
   }

   public PartySettings getSettings() {
      return this.settings;
   }
}
