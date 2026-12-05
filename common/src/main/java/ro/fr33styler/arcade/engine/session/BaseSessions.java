package ro.fr33styler.arcade.engine.session;

import ro.fr33styler.arcade.engine.game.AbstractGame;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.game.map.BaseGameMap;
import ro.fr33styler.arcade.engine.game.player.BaseGamer;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.engine.session.search.DefaultSessionSearcher;
import ro.fr33styler.arcade.engine.world.location.Locations;
import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import ro.fr33styler.arcade.support.random.Randoms;

import com.google.common.collect.Iterators;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.World;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.api.engine.game.session.Sessions;

public abstract class BaseSessions<G extends AbstractGame, M extends BaseGameMap> implements Sessions {
   private int nextTempId = 1;
   private final DefaultSessionSearcher defaultSessionSearcher;
   private final Map<String, G> games = new LinkedHashMap<>();
   private final Map<String, Session> sessions = new LinkedHashMap<>();
   private final Map<String, GameTemplate<M>> templates = new HashMap<>();
   private final Map<String, List<GameTemplate<M>>> templatesByMode = new HashMap<>();
   private final Map<UUID, String> rejoinGames = new HashMap<>();

   public BaseSessions(AbstractGameManager abstractGameManager) {
      this.defaultSessionSearcher = new DefaultSessionSearcher(abstractGameManager);
   }

   public abstract void load();

   protected abstract AbstractGameManager getManager();

   public void unload() {
      this.rejoinGames.clear();
      this.sessions.clear();

      for (AbstractGame abstractGame : this.games.values()) {
         abstractGame.forceStop();
         if (abstractGame.isTemporary()) {
            World world = abstractGame.getMap().getLobby().getWorld();
            if (world != null) {
               Bukkit.unloadWorld(world, false);
            }
         }
      }

      this.games.clear();
   }

   public Map<String, G> getGames() {
      return this.games;
   }

   public Map<UUID, String> getRejoinGames() {
      return this.rejoinGames;
   }

   public Map<String, Session> getSessions() {
      return this.sessions;
   }

   public DefaultSessionSearcher getGameSearcher() {
      return this.defaultSessionSearcher;
   }

   public boolean hasGame(String text) {
      return this.games.containsKey(text);
   }

   public G getGame(String text) {
      return this.games.get(text);
   }

   public void registerGame(G abstractGame) {
      this.games.entrySet().removeIf(entry -> entry.getKey().equalsIgnoreCase(abstractGame.getMap().getId()));
      this.games.put(abstractGame.getMap().getId(), (G)abstractGame);
      this.sessions.entrySet().removeIf(entry2 -> entry2.getKey().equalsIgnoreCase(abstractGame.getMap().getId()));
      this.sessions.put(abstractGame.getMap().getId(), this.createSession((G)abstractGame));
   }

   public void createTemporaryGame(GameTemplate<M> gameTemplate) {
      if (this.getManager().hasWorldProvider()) {
         String text = Integer.toString(this.nextTempId++, 32);
         World world = this.getManager().getWorldProvider().createWorld(gameTemplate, this.getManager().getId() + "-" + text);
         if (world != null) {
            BaseGameMap baseGameMap = this.createMap("tmp" + text);
            this.copyMap((M)gameTemplate.getMap(), world, (M)baseGameMap);
            AbstractGame abstractGame = this.createGame((M)baseGameMap);
            abstractGame.setTemporary(true);
            this.registerGame((G)abstractGame);
         }
      }
   }

   public boolean unregisterGame(String text) {
      AbstractGame abstractGame = this.games.remove(text);
      if (abstractGame != null) {
         this.sessions.remove(text);
         abstractGame.forceStop();
         return true;
      } else {
         return false;
      }
   }

   public List<String> getTemplateNames() {
      return List.copyOf(this.templates.keySet());
   }

   public boolean hasTemplate(String text) {
      return this.templates.containsKey(text);
   }

   public GameTemplate<M> getTemplate(String text) {
      return this.templates.get(text);
   }

   public void registerTemplate(GameTemplate<M> gameTemplate) {
      this.templates.entrySet().removeIf(entry -> entry.getKey().equalsIgnoreCase(gameTemplate.getId()));
      this.templates.put(gameTemplate.getId(), gameTemplate);
      this.templatesByMode.computeIfAbsent(gameTemplate.getMap().getMode(), text -> new ArrayList<>()).add(gameTemplate);
   }

   public void unregisterTemplate(String text) {
      GameTemplate gameTemplate = this.templates.remove(text);
      List list = this.templatesByMode.get(gameTemplate.getMap().getMode());
      if (list != null) {
         list.remove(gameTemplate);
         if (list.isEmpty()) {
            this.templatesByMode.remove(gameTemplate.getMap().getMode());
         }
      }
   }

   public void registerSession(String text, Session session) {
      this.sessions.put(text, session);
   }

   public Session getSession(String text) {
      return this.sessions.get(text);
   }

   public void unregisterSession(String text) {
      this.sessions.remove(text);
   }

   protected abstract M createMap(String var1);

   protected abstract G createGame(M var1);

   protected abstract Session createSession(G var1);

   protected void copyMap(M baseGameMap, World world, M baseGameMap2) {
      baseGameMap2.setName(baseGameMap.getName());
      baseGameMap2.setMinimumPlayers(baseGameMap.getMinimumPlayers());
      baseGameMap2.setMaximumPlayers(baseGameMap.getMaximumPlayers());
      baseGameMap2.setLobby(Locations.withWorld(world, baseGameMap.getLobby()));
      if (baseGameMap.getLobbyZone() != null) {
         baseGameMap2.setLobbyZone(baseGameMap.getLobbyZone().withWorld(world));
      }

      baseGameMap2.setUnlisted(baseGameMap.isUnlisted());
   }

   public void onTick(long longVal) {
      if (longVal % 100L == 0L) {
         this.templatesByMode.keySet().forEach(this::balanceTemporaryGames);
      }

      for (AbstractGame abstractGame : this.games.values()) {
         abstractGame.getPhase().onTick(longVal);
         if (longVal % 20L == 0L && abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getPlaying()) {
            abstractGame.getSpectatorMenu().update();

            for (BaseGamer baseGamer : abstractGame.getGamers()) {
               baseGamer.onTick(longVal);
            }
         }
      }
   }

   public int getTotalPlayers() {
      int index = 0;

      for (Session session : this.sessions.values()) {
         index += session.getStatus().players();
      }

      return index;
   }

   public int getAvailableGamesCount(String text) {
      int index = 0;

      for (AbstractGame abstractGame : this.games.values()) {
         if (abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getWaiting()
            && abstractGame.getMap().getMode().equalsIgnoreCase(text)
            && abstractGame.getGamers().size() < abstractGame.getMap().getMaximumPlayers()) {
            index++;
         }
      }

      return index;
   }

   private Deque<G> getTemporaryGames() {
      ArrayDeque arrayDeque = new ArrayDeque();

      for (AbstractGame abstractGame : this.games.values()) {
         if (abstractGame.isTemporary()) {
            arrayDeque.addLast(abstractGame);
         }
      }

      return arrayDeque;
   }

   private void balanceTemporaryGames(String text) {
      if (this.getManager().hasWorldProvider() && this.getManager().getEngine().getSettings().getMaximumTemporaryGames() > this.games.size()) {
         int index = this.getAvailableGamesCount(text);
         if (index > this.getManager().getEngine().getSettings().getTemporaryAvailableGames()) {
            Deque deque = this.getTemporaryGames();

            while (!deque.isEmpty()) {
               AbstractGame abstractGame = (AbstractGame)deque.removeLast();
               if (abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getWaiting() && abstractGame.getGamers().size() == 0) {
                  this.unregisterGame(abstractGame.getMap().getId());
                  World world = abstractGame.getMap().getLobby().getWorld();
                  if (world != null) {
                     Bukkit.unloadWorld(world, false);
                  }

                  if (--index <= this.getManager().getEngine().getSettings().getTemporaryAvailableGames()) {
                     break;
                  }
               }
            }
         } else {
            List<GameTemplate<M>> list = this.templatesByMode.get(text);
            if (list == null || list.isEmpty()) {
               return;
            }

            list = new ArrayList<>(list);
            list.removeIf(gameTemplate -> gameTemplate.getWorldData() == null);

            while (!list.isEmpty() && index < this.getManager().getEngine().getSettings().getTemporaryAvailableGames()) {
               this.createTemporaryGame((GameTemplate<M>)Randoms.pickRandom(list));
               index++;
            }
         }
      }
   }

   public void rejoin(DefaultUser defaultUser) {
      String text = this.rejoinGames.get(defaultUser.getUUID());
      if (text == null) {
         defaultUser.sendMessage(this.getManager().getMessages().getRejoin());
      } else {
         Session session = this.getManager().getSessions().getSession(text);
         if (session == null) {
            defaultUser.sendMessage(this.getManager().getMessages().getJoinNotFound());
         } else {
            Result result = session.canRejoin(defaultUser);
            if (result.successful()) {
               session.addRejoin(defaultUser);
            } else {
               defaultUser.sendMessage(result.errorMessage());
            }
         }
      }
   }

   public Iterator<Session> iterator() {
      return Iterators.unmodifiableIterator(this.sessions.values().iterator());
   }
}
