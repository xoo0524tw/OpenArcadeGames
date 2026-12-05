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
   private int a = 1;
   private final DefaultSessionSearcher defaultSessionSearcher;
   private final Map<String, G> c = new LinkedHashMap<>();
   private final Map<String, Session> d = new LinkedHashMap<>();
   private final Map<String, GameTemplate<M>> e = new HashMap<>();
   private final Map<String, List<GameTemplate<M>>> f = new HashMap<>();
   private final Map<UUID, String> g = new HashMap<>();

   public BaseSessions(AbstractGameManager abstractGameManager) {
      this.defaultSessionSearcher = new DefaultSessionSearcher(abstractGameManager);
   }

   public abstract void a();

   protected abstract AbstractGameManager getManager();

   public void c() {
      this.g.clear();
      this.d.clear();

      for (AbstractGame abstractGame : this.c.values()) {
         abstractGame.forceStop();
         if (abstractGame.isTemporary()) {
            World world = abstractGame.getMap().getLobby().getWorld();
            if (world != null) {
               Bukkit.unloadWorld(world, false);
            }
         }
      }

      this.c.clear();
   }

   public Map<String, G> d() {
      return this.c;
   }

   public Map<UUID, String> e() {
      return this.g;
   }

   public Map<String, Session> f() {
      return this.d;
   }

   public DefaultSessionSearcher getGameSearcher() {
      return this.defaultSessionSearcher;
   }

   public boolean a(String text) {
      return this.c.containsKey(text);
   }

   public G b(String text) {
      return this.c.get(text);
   }

   public void registerGame(G abstractGame) {
      this.c.entrySet().removeIf(entry -> entry.getKey().equalsIgnoreCase(abstractGame.getMap().getId()));
      this.c.put(abstractGame.getMap().getId(), (G)abstractGame);
      this.d.entrySet().removeIf(entry2 -> entry2.getKey().equalsIgnoreCase(abstractGame.getMap().getId()));
      this.d.put(abstractGame.getMap().getId(), this.createSession((G)abstractGame));
   }

   public void a(GameTemplate<M> gameTemplate) {
      if (this.getManager().hasWorldProvider()) {
         String text = Integer.toString(this.a++, 32);
         World world = this.getManager().getWorldProvider().a(gameTemplate, this.getManager().getId() + "-" + text);
         if (world != null) {
            BaseGameMap baseGameMap = this.h("tmp" + text);
            this.a((M)gameTemplate.getMap(), world, (M)baseGameMap);
            AbstractGame abstractGame = this.a((M)baseGameMap);
            abstractGame.setTemporary(true);
            this.registerGame((G)abstractGame);
         }
      }
   }

   public boolean c(String text) {
      AbstractGame abstractGame = this.c.remove(text);
      if (abstractGame != null) {
         this.d.remove(text);
         abstractGame.forceStop();
         return true;
      } else {
         return false;
      }
   }

   public List<String> h() {
      return List.copyOf(this.e.keySet());
   }

   public boolean d(String text) {
      return this.e.containsKey(text);
   }

   public GameTemplate<M> e(String text) {
      return this.e.get(text);
   }

   public void b(GameTemplate<M> gameTemplate) {
      this.e.entrySet().removeIf(entry -> entry.getKey().equalsIgnoreCase(gameTemplate.a()));
      this.e.put(gameTemplate.a(), gameTemplate);
      this.f.computeIfAbsent(gameTemplate.getMap().getMode(), text -> new ArrayList<>()).add(gameTemplate);
   }

   public void f(String text) {
      GameTemplate gameTemplate = this.e.remove(text);
      List list = this.f.get(gameTemplate.getMap().getMode());
      if (list != null) {
         list.remove(gameTemplate);
         if (list.isEmpty()) {
            this.f.remove(gameTemplate.getMap().getMode());
         }
      }
   }

   public void a(String text, Session session) {
      this.d.put(text, session);
   }

   public Session getSession(String text) {
      return this.d.get(text);
   }

   public void g(String text) {
      this.d.remove(text);
   }

   protected abstract M h(String var1);

   protected abstract G a(M var1);

   protected abstract Session createSession(G var1);

   protected void a(M baseGameMap, World world, M baseGameMap2) {
      baseGameMap2.setName(baseGameMap.getName());
      baseGameMap2.setMinimumPlayers(baseGameMap.getMinimumPlayers());
      baseGameMap2.setMaximumPlayers(baseGameMap.getMaximumPlayers());
      baseGameMap2.setLobby(Locations.a(world, baseGameMap.getLobby()));
      if (baseGameMap.getLobbyZone() != null) {
         baseGameMap2.setLobbyZone(baseGameMap.getLobbyZone().a(world));
      }

      baseGameMap2.setUnlisted(baseGameMap.isUnlisted());
   }

   public void a(long longVal) {
      if (longVal % 100L == 0L) {
         this.f.keySet().forEach(this::j);
      }

      for (AbstractGame abstractGame : this.c.values()) {
         abstractGame.getPhase().onTick(longVal);
         if (longVal % 20L == 0L && abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getPlaying()) {
            abstractGame.getSpectatorMenu().b();

            for (BaseGamer baseGamer : abstractGame.getGamers()) {
               baseGamer.a(longVal);
            }
         }
      }
   }

   public int i() {
      int index = 0;

      for (Session session : this.d.values()) {
         index += session.getStatus().players();
      }

      return index;
   }

   public int i(String text) {
      int index = 0;

      for (AbstractGame abstractGame : this.c.values()) {
         if (abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getWaiting()
            && abstractGame.getMap().getMode().equalsIgnoreCase(text)
            && abstractGame.getGamers().size() < abstractGame.getMap().getMaximumPlayers()) {
            index++;
         }
      }

      return index;
   }

   private Deque<G> j() {
      ArrayDeque arrayDeque = new ArrayDeque();

      for (AbstractGame abstractGame : this.c.values()) {
         if (abstractGame.isTemporary()) {
            arrayDeque.addLast(abstractGame);
         }
      }

      return arrayDeque;
   }

   private void j(String text) {
      if (this.getManager().hasWorldProvider() && this.getManager().getEngine().getSettings().getMaximumTemporaryGames() > this.c.size()) {
         int index = this.i(text);
         if (index > this.getManager().getEngine().getSettings().getTemporaryAvailableGames()) {
            Deque deque = this.j();

            while (!deque.isEmpty()) {
               AbstractGame abstractGame = (AbstractGame)deque.removeLast();
               if (abstractGame.getPhase() == abstractGame.getPhaseLifecycle().getWaiting() && abstractGame.getGamers().size() == 0) {
                  this.c(abstractGame.getMap().getId());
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
            List<GameTemplate<M>> list = this.f.get(text);
            if (list == null || list.isEmpty()) {
               return;
            }

            list = new ArrayList<>(list);
            list.removeIf(gameTemplate -> gameTemplate.c() == null);

            while (!list.isEmpty() && index < this.getManager().getEngine().getSettings().getTemporaryAvailableGames()) {
               this.a((GameTemplate<M>)Randoms.a(list));
               index++;
            }
         }
      }
   }

   public void a(DefaultUser defaultUser) {
      String text = this.g.get(defaultUser.getUUID());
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
      return Iterators.unmodifiableIterator(this.d.values().iterator());
   }
}
