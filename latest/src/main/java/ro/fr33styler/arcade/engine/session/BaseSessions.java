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
   private final DefaultSessionSearcher b;
   private final Map<String, G> c = new LinkedHashMap<>();
   private final Map<String, Session> d = new LinkedHashMap<>();
   private final Map<String, GameTemplate<M>> e = new HashMap<>();
   private final Map<String, List<GameTemplate<M>>> f = new HashMap<>();
   private final Map<UUID, String> g = new HashMap<>();

   public BaseSessions(AbstractGameManager var1) {
      this.b = new DefaultSessionSearcher(var1);
   }

   public abstract void a();

   protected abstract AbstractGameManager b();

   public void c() {
      this.g.clear();
      this.d.clear();

      for (AbstractGame var2 : this.c.values()) {
         var2.m();
         if (var2.a_()) {
            World var3 = var2.getMap().b().getWorld();
            if (var3 != null) {
               Bukkit.unloadWorld(var3, false);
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
      return this.b;
   }

   public boolean a(String var1) {
      return this.c.containsKey(var1);
   }

   public G b(String var1) {
      return this.c.get(var1);
   }

   public void aAsVoid(G var1) {
      this.c.entrySet().removeIf(var1x -> var1x.getKey().equalsIgnoreCase(var1.getMap().getId()));
      this.c.put(var1.getMap().getId(), (G)var1);
      this.d.entrySet().removeIf(var1x -> var1x.getKey().equalsIgnoreCase(var1.getMap().getId()));
      this.d.put(var1.getMap().getId(), this.aAsSession((G)var1));
   }

   public void a(GameTemplate<M> var1) {
      if (this.b().g()) {
         String var2 = Integer.toString(this.a++, 32);
         World var3 = this.b().h().a(var1, this.b().getId() + "-" + var2);
         if (var3 != null) {
            BaseGameMap var4 = this.h("tmp" + var2);
            this.a((M)var1.b(), var3, (M)var4);
            AbstractGame var5 = this.a((M)var4);
            var5.a(true);
            this.aAsVoid((G)var5);
         }
      }
   }

   public boolean c(String var1) {
      AbstractGame var2 = this.c.remove(var1);
      if (var2 != null) {
         this.d.remove(var1);
         var2.m();
         return true;
      } else {
         return false;
      }
   }

   public List<String> h() {
      return List.copyOf(this.e.keySet());
   }

   public boolean d(String var1) {
      return this.e.containsKey(var1);
   }

   public GameTemplate<M> e(String var1) {
      return this.e.get(var1);
   }

   public void b(GameTemplate<M> var1) {
      this.e.entrySet().removeIf(var1x -> var1x.getKey().equalsIgnoreCase(var1.a()));
      this.e.put(var1.a(), var1);
      this.f.computeIfAbsent(var1.b().a(), var0 -> new ArrayList<>()).add(var1);
   }

   public void f(String var1) {
      GameTemplate var2 = this.e.remove(var1);
      List var3 = this.f.get(var2.b().a());
      if (var3 != null) {
         var3.remove(var2);
         if (var3.isEmpty()) {
            this.f.remove(var2.b().a());
         }
      }
   }

   public void a(String var1, Session var2) {
      this.d.put(var1, var2);
   }

   public Session getSession(String var1) {
      return this.d.get(var1);
   }

   public void g(String var1) {
      this.d.remove(var1);
   }

   protected abstract M h(String var1);

   protected abstract G a(M var1);

   protected abstract Session aAsSession(G var1);

   protected void a(M var1, World var2, M var3) {
      var3.b(var1.getName());
      var3.a(var1.getMinimumPlayers());
      var3.b(var1.getMaximumPlayers());
      var3.a(Locations.a(var2, var1.b()));
      if (var1.c() != null) {
         var3.a(var1.c().a(var2));
      }

      var3.a(var1.d());
   }

   public void a(long var1) {
      if (var1 % 100L == 0L) {
         this.f.keySet().forEach(this::j);
      }

      for (AbstractGame var4 : this.c.values()) {
         var4.getPhase().onTick(var1);
         if (var1 % 20L == 0L && var4.getPhase() == var4.getPhaseLifecycle().getPlaying()) {
            var4.c().b();

            for (BaseGamer var6 : var4.getGamers()) {
               var6.a(var1);
            }
         }
      }
   }

   public int i() {
      int var1 = 0;

      for (Session var3 : this.d.values()) {
         var1 += var3.getStatus().players();
      }

      return var1;
   }

   public int i(String var1) {
      int var2 = 0;

      for (AbstractGame var4 : this.c.values()) {
         if (var4.getPhase() == var4.getPhaseLifecycle().getWaiting()
            && var4.getMap().a().equalsIgnoreCase(var1)
            && var4.getGamers().size() < var4.getMap().getMaximumPlayers()) {
            var2++;
         }
      }

      return var2;
   }

   private Deque<G> j() {
      ArrayDeque var1 = new ArrayDeque();

      for (AbstractGame var3 : this.c.values()) {
         if (var3.a_()) {
            var1.addLast(var3);
         }
      }

      return var1;
   }

   private void j(String var1) {
      if (this.b().g() && this.b().d().f().n() > this.c.size()) {
         int var2 = this.i(var1);
         if (var2 > this.b().d().f().m()) {
            Deque var3 = this.j();

            while (!var3.isEmpty()) {
               AbstractGame var4 = (AbstractGame)var3.removeLast();
               if (var4.getPhase() == var4.getPhaseLifecycle().getWaiting() && var4.getGamers().size() == 0) {
                  this.c(var4.getMap().getId());
                  World var5 = var4.getMap().b().getWorld();
                  if (var5 != null) {
                     Bukkit.unloadWorld(var5, false);
                  }

                  if (--var2 <= this.b().d().f().m()) {
                     break;
                  }
               }
            }
         } else {
            List<GameTemplate<M>> var6 = this.f.get(var1);
            if (var6 == null || var6.isEmpty()) {
               return;
            }

            var6 = new ArrayList<>(var6);
            var6.removeIf(var0 -> var0.c() == null);

            while (!var6.isEmpty() && var2 < this.b().d().f().m()) {
               this.a((GameTemplate<M>)Randoms.a(var6));
               var2++;
            }
         }
      }
   }

   public void a(DefaultUser var1) {
      String var2 = this.g.get(var1.getUUID());
      if (var2 == null) {
         var1.sendMessage(this.b().F().Y());
      } else {
         Session var3 = this.b().getSessions().getSession(var2);
         if (var3 == null) {
            var1.sendMessage(this.b().F().K());
         } else {
            Result var4 = var3.canRejoin(var1);
            if (var4.successful()) {
               var3.addRejoin(var1);
            } else {
               var1.sendMessage(var4.errorMessage());
            }
         }
      }
   }

   public Iterator<Session> iterator() {
      return Iterators.unmodifiableIterator(this.d.values().iterator());
   }
}
