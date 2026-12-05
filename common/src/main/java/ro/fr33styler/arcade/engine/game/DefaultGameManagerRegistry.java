package ro.fr33styler.arcade.engine.game;

import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;
import ro.fr33styler.arcade.engine.session.search.DefaultSessionSearcher;

import com.google.common.collect.Iterators;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.GameManagerRegistry;

public class DefaultGameManagerRegistry implements Iterable<AbstractGameManager>, GameManagerRegistry {
   private boolean started;
   private final File file;
   private final DefaultEngine engine;
   private final DefaultSessionSearcher defaultSessionSearcher = new DefaultSessionSearcher(this);
   private final Map<UUID, SessionRequest> map = new HashMap<>();
   private final List<AbstractGameManager> list = new ArrayList<>();

   public DefaultGameManagerRegistry(DefaultEngine engine2) {
      this.engine = engine2;
      this.file = new File(engine2.getDataFolder(), "games");
   }

   public File getFile() {
      return this.file;
   }

   public DefaultSessionSearcher newGameSearcher() {
      return this.defaultSessionSearcher;
   }

   public Map<UUID, SessionRequest> getMap() {
      return this.map;
   }

   public void start() {
      this.started = true;
      Iterator iterator = this.list.iterator();

      while (iterator.hasNext()) {
         AbstractGameManager abstractGameManager = (AbstractGameManager)iterator.next();
         if (this.engine.getSettings().getDisabled().contains(abstractGameManager.getId())) {
            iterator.remove();
         } else {
            abstractGameManager.start();
         }
      }
   }

   public void stop() {
      for (AbstractGameManager abstractGameManager : this.list) {
         abstractGameManager.stop();
      }

      this.started = false;
   }

   public void onTick(long longVal) {
      for (AbstractGameManager abstractGameManager : this.list) {
         abstractGameManager.onTick(longVal);
      }

      if (longVal % 20L == 0L) {
         this.map.forEach((uuid, sessionRequest) -> sessionRequest.setElapsedSeconds(sessionRequest.getElapsedSeconds() + 1));
         this.map.values().removeIf(sessionRequest2 -> sessionRequest2.getElapsedSeconds() >= this.engine.getSettings().getPurgeReservationsInSeconds());
      }
   }

   public AbstractGameManager a(String text) {
      for (AbstractGameManager abstractGameManager : this.list) {
         if (abstractGameManager.getId().equals(text)) {
            return abstractGameManager;
         }
      }

      return null;
   }

   public void rejoin(DefaultUser defaultUser) {
      AbstractGameManager abstractGameManager = null;

      for (AbstractGameManager abstractGameManager2 : this) {
         if (abstractGameManager == null || abstractGameManager2.getSessions().getRejoinGames().containsKey(defaultUser.getUUID())) {
            abstractGameManager = abstractGameManager2;
         }
      }

      if (abstractGameManager != null) {
         abstractGameManager.getSessions().rejoin(defaultUser);
      }
   }

   public void register(AbstractGameManager abstractGameManager) {
      if (!this.engine.getSettings().getDisabled().contains(abstractGameManager.getId())) {
         this.list.add(abstractGameManager);
         if (this.started) {
            abstractGameManager.start();
         }
      }
   }

   @Override
   public Iterator<AbstractGameManager> iterator() {
      return Iterators.unmodifiableIterator(this.list.iterator());
   }
}
