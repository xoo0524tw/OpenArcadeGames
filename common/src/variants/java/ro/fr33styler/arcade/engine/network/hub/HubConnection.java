package ro.fr33styler.arcade.engine.network.hub;

import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.network.config.RemoteAddress;
import ro.fr33styler.arcade.engine.network.protocol.request.NetworkJoinRequest;
import ro.fr33styler.arcade.engine.network.protocol.snapshot.NetworkSnapshot;
import ro.fr33styler.arcade.engine.network.remotejoin.RemoteJoinController;
import ro.fr33styler.arcade.engine.party.remote.RemoteParty;
import ro.fr33styler.arcade.engine.session.request.SessionRequest;
import ro.fr33styler.arcade.engine.support.EngineUtils;
import ro.fr33styler.arcade.support.compression.Compression;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.UUID;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;

public class HubConnection {
   private int a;
   private boolean b;
   private Thread c;
   private Socket d;
   private DataInputStream e;
   private DataOutputStream f;
   private final RemoteAddress g;
   private final RemoteJoinController h;

   public HubConnection(RemoteJoinController var1, RemoteAddress var2) {
      this.h = var1;
      this.g = var2;
   }

   public boolean a() {
      return this.b;
   }

   public void b() {
      this.c = this.h.d().a().newThread(this::e);
      this.c.start();
   }

   public void c() {
      this.a = 0;
      this.b = false;
      this.c.interrupt();
      EngineUtils.a(this.d);
   }

   public void d() {
      if (this.a > 5) {
         this.c();
         this.b();
      } else {
         this.a++;
      }

      this.h();
   }

   private void e() {
      while (!this.c.isInterrupted()) {
         try {
            this.f();
         } catch (IOException var3) {
            EngineUtils.a(1000L);
            continue;
         }

         try {
            this.b = true;
            this.g();
         } catch (IOException var2) {
            this.b = false;
            EngineUtils.a(this.d);
         }
      }
   }

   private void f() throws IOException {
      this.d = new Socket(this.g.a(), this.g.b());
      this.e = new DataInputStream(this.d.getInputStream());
      this.f = new DataOutputStream(this.d.getOutputStream());
      this.f.writeUTF(this.h.f().d().a());
      this.f.flush();
   }

   private void g() throws IOException {
      while (!this.d.isClosed()) {
         String var1 = this.e.readUTF();
         if (var1.equals("keep-alive")) {
            this.a = 0;
         } else if (var1.equals("reservation-request")) {
            int var2 = this.e.readInt();
            byte[] var3 = this.e.readNBytes(var2);
            NetworkJoinRequest var4 = (NetworkJoinRequest)Compression.a(this.h.c(), var3, NetworkJoinRequest.class);
            if (var4 != null) {
               this.h.a(() -> this.a(var4));
            }
         }
      }
   }

   private void a(NetworkJoinRequest var1) {
      AbstractGameManager var2 = this.h.d().getGameManagerRegistry().a(var1.d());
      if (var2 != null) {
         Session var3 = var2.getSessions().getSession(var1.a());
         UUID var4 = var1.b();
         List<UUID> var5 = var1.e();
         Result var6 = var1.c().a(var3, var4, var5);
         if (!var6.successful()) {
            this.a(var4, var6.errorMessage());
         } else {
            SessionRequest var7 = new SessionRequest(var2, var3, var1.c());
            this.h.d().getGameManagerRegistry().c().put(var4, var7);
            if (!var5.isEmpty()) {
               for (UUID var9 : var5) {
                  this.h.d().getGameManagerRegistry().c().put(var9, var7);
               }

               var7.a(new RemoteParty(var4, var5));
            }

            this.a(var4, var5);
         }
      }
   }

   private void a(UUID var1, List<UUID> var2) {
      this.h.a(() -> {
         this.f.writeUTF("reservation-success");
         this.f.writeInt(var2.size() + 1);
         this.f.writeLong(var1.getMostSignificantBits());
         this.f.writeLong(var1.getLeastSignificantBits());

         for (UUID var4 : var2) {
            this.f.writeLong(var4.getMostSignificantBits());
            this.f.writeLong(var4.getLeastSignificantBits());
         }

         this.f.flush();
         return null;
      });
   }

   private void a(UUID var1, String var2) {
      this.h.a(() -> {
         this.f.writeUTF("reservation-failed");
         this.f.writeLong(var1.getMostSignificantBits());
         this.f.writeLong(var1.getLeastSignificantBits());
         this.f.writeUTF(var2);
         this.f.flush();
         return null;
      });
   }

   private void h() {
      this.h.a(() -> {
         this.f.writeUTF("keep-alive");
         this.f.flush();
         return null;
      });
   }

   public void a(NetworkSnapshot var1) {
      this.h.a(() -> {
         this.f.writeUTF("game-manager-data");
         byte[] var2 = Compression.a(this.h.c(), var1);
         this.f.writeInt(var2.length);
         this.f.write(var2);
         this.f.flush();
         return null;
      });
   }
}
