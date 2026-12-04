package ro.fr33styler.arcade.vendor.bstats;

import ro.fr33styler.arcade.vendor.bstats.chart.CustomChart;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObject;
import ro.fr33styler.arcade.vendor.bstats.json.JsonObjectBuilder;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

public class MetricsBase {
   private final ScheduledExecutorService a;
   private final String b;
   private final String c;
   private final int d;
   private final Consumer<JsonObjectBuilder> e;
   private final Consumer<JsonObjectBuilder> f;
   private final Consumer<Runnable> g;
   private final Supplier<Boolean> h;
   private final BiConsumer<String, Throwable> i;
   private final Consumer<String> j;
   private final boolean k;
   private final boolean l;
   private final boolean m;
   private final Set<CustomChart> n = new HashSet<>();
   private final boolean o;

   public MetricsBase(
      String var1,
      String var2,
      int var3,
      boolean var4,
      Consumer<JsonObjectBuilder> var5,
      Consumer<JsonObjectBuilder> var6,
      Consumer<Runnable> var7,
      Supplier<Boolean> var8,
      BiConsumer<String, Throwable> var9,
      Consumer<String> var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14
   ) {
      ScheduledThreadPoolExecutor var15 = new ScheduledThreadPoolExecutor(1, var0 -> {
         Thread var1x = new Thread(var0, "bStats-Metrics");
         var1x.setDaemon(true);
         return var1x;
      });
      var15.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
      this.a = var15;
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.o = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
      this.h = var8;
      this.i = var9;
      this.j = var10;
      this.k = var11;
      this.l = var12;
      this.m = var13;
      if (!var14) {
         this.c();
      }

      if (var4) {
         this.a();
      }
   }

   public void a(CustomChart var1) {
      this.n.add(var1);
   }

   private void a() {
      Runnable var1 = () -> {
         if (!this.o || !this.h.get()) {
            this.a.shutdown();
            return;
         }
         if (this.g != null) {
            this.g.accept(this::b);
         } else {
            this.b();
         }
      };
      long var2 = (long)(60000.0 * (3.0 + Math.random() * 3.0));
      long var4 = (long)(60000.0 * (Math.random() * 30.0));
      this.a.schedule(var1, var2, TimeUnit.MILLISECONDS);
      this.a.scheduleAtFixedRate(var1, var2 + var4, 1800000L, TimeUnit.MILLISECONDS);
   }

   private void b() {
      JsonObjectBuilder var1 = new JsonObjectBuilder();
      this.e.accept(var1);
      JsonObjectBuilder var2 = new JsonObjectBuilder();
      this.f.accept(var2);
      JsonObject[] var3 = this.n.stream().map(var1x -> var1x.a(this.i, this.k)).filter(Objects::nonNull).toArray(JsonObject[]::new);
      var2.a("id", this.d);
      var2.a("customCharts", var3);
      var1.a("service", var2.a());
      var1.a("serverUUID", this.c);
      var1.a("metricsVersion", "3.1.0");
      JsonObject var4 = var1.a();
      this.a.execute(() -> {
         try {
            this.a(var4);
         } catch (Exception var3x) {
            if (this.k) {
               this.i.accept("Could not submit bStats metrics data", var3x);
            }
         }
      });
   }

   private void a(JsonObject var1) throws IOException {
      if (this.l) {
         this.j.accept("Sent bStats metrics data: " + var1.toString());
      }

      String var2 = String.format("https://bStats.org/api/v2/data/%s", this.b);
      HttpsURLConnection var3 = (HttpsURLConnection)new URL(var2).openConnection();
      byte[] var4 = a(var1.toString());
      var3.setRequestMethod("POST");
      var3.addRequestProperty("Accept", "application/json");
      var3.addRequestProperty("Connection", "close");
      var3.addRequestProperty("Content-Encoding", "gzip");
      var3.addRequestProperty("Content-Length", String.valueOf(var4.length));
      var3.setRequestProperty("Content-Type", "application/json");
      var3.setRequestProperty("User-Agent", "Metrics-Service/1");
      var3.setDoOutput(true);
      DataOutputStream var5 = new DataOutputStream(var3.getOutputStream());

      try {
         var5.write(var4);
      } catch (Throwable var11) {
         try {
            var5.close();
         } catch (Throwable var10) {
            var11.addSuppressed(var10);
         }

         throw var11;
      }

      var5.close();
      StringBuilder var13 = new StringBuilder();
      BufferedReader var6 = new BufferedReader(new InputStreamReader(var3.getInputStream()));

      String var7;
      try {
         while ((var7 = var6.readLine()) != null) {
            var13.append(var7);
         }
      } catch (Throwable var12) {
         try {
            var6.close();
         } catch (Throwable var9) {
            var12.addSuppressed(var9);
         }

         throw var12;
      }

      var6.close();
      if (this.m) {
         this.j.accept("Sent data to bStats and received response: " + var13);
      }
   }

   private void c() {
      if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
         String var1 = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115});
         String var2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
         if (MetricsBase.class.getPackage().getName().startsWith(var1) || MetricsBase.class.getPackage().getName().startsWith(var2)) {
            throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
         }
      }
   }

   private static byte[] a(String var0) throws IOException {
      if (var0 == null) {
         return null;
      }

      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      GZIPOutputStream var2 = new GZIPOutputStream(var1);

      try {
         var2.write(var0.getBytes(StandardCharsets.UTF_8));
      } catch (Throwable var6) {
         try {
            var2.close();
         } catch (Throwable var5) {
            var6.addSuppressed(var5);
         }

         throw var6;
      }

      var2.close();
      return var1.toByteArray();
   }
}
