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
   private final Set<CustomChart> set = new HashSet<>();
   private final boolean o;

   public MetricsBase(
      String text,
      String text2,
      int index,
      boolean flag,
      Consumer<JsonObjectBuilder> consumer,
      Consumer<JsonObjectBuilder> consumer2,
      Consumer<Runnable> consumer3,
      Supplier<Boolean> supplier,
      BiConsumer<String, Throwable> biConsumer,
      Consumer<String> consumer4,
      boolean flag2,
      boolean flag3,
      boolean flag4,
      boolean flag5
   ) {
      ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, runnable -> {
         Thread thread = new Thread(runnable, "bStats-Metrics");
         thread.setDaemon(true);
         return thread;
      });
      scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
      this.a = scheduledThreadPoolExecutor;
      this.b = text;
      this.c = text2;
      this.d = index;
      this.o = flag;
      this.e = consumer;
      this.f = consumer2;
      this.g = consumer3;
      this.h = supplier;
      this.i = biConsumer;
      this.j = consumer4;
      this.k = flag2;
      this.l = flag3;
      this.m = flag4;
      if (!flag5) {
         this.c();
      }

      if (flag) {
         this.a();
      }
   }

   public void a(CustomChart customChart) {
      this.set.add(customChart);
   }

   private void a() {
      Runnable runnable = () -> {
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
      long longVal = (long)(60000.0 * (3.0 + Math.random() * 3.0));
      long longVal2 = (long)(60000.0 * (Math.random() * 30.0));
      this.a.schedule(runnable, longVal, TimeUnit.MILLISECONDS);
      this.a.scheduleAtFixedRate(runnable, longVal + longVal2, 1800000L, TimeUnit.MILLISECONDS);
   }

   private void b() {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      this.e.accept(jsonObjectBuilder);
      JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
      this.f.accept(jsonObjectBuilder2);
      JsonObject[] jsonObjects = this.set.stream().map(customChart -> customChart.a(this.i, this.k)).filter(Objects::nonNull).toArray(JsonObject[]::new);
      jsonObjectBuilder2.a("id", this.d);
      jsonObjectBuilder2.a("customCharts", jsonObjects);
      jsonObjectBuilder.a("service", jsonObjectBuilder2.a());
      jsonObjectBuilder.a("serverUUID", this.c);
      jsonObjectBuilder.a("metricsVersion", "3.1.0");
      JsonObject jsonObject = jsonObjectBuilder.a();
      this.a.execute(() -> {
         try {
            this.a(jsonObject);
         } catch (Exception ex) {
            if (this.k) {
               this.i.accept("Could not submit bStats metrics data", ex);
            }
         }
      });
   }

   private void a(JsonObject jsonObject) throws IOException {
      if (this.l) {
         this.j.accept("Sent bStats metrics data: " + jsonObject.toString());
      }

      String text = String.format("https://bStats.org/api/v2/data/%s", this.b);
      HttpsURLConnection httpsURLConnection = (HttpsURLConnection)new URL(text).openConnection();
      byte[] byteVals = a(jsonObject.toString());
      httpsURLConnection.setRequestMethod("POST");
      httpsURLConnection.addRequestProperty("Accept", "application/json");
      httpsURLConnection.addRequestProperty("Connection", "close");
      httpsURLConnection.addRequestProperty("Content-Encoding", "gzip");
      httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(byteVals.length));
      httpsURLConnection.setRequestProperty("Content-Type", "application/json");
      httpsURLConnection.setRequestProperty("User-Agent", "Metrics-Service/1");
      httpsURLConnection.setDoOutput(true);
      DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());

      try {
         dataOutputStream.write(byteVals);
      } catch (Throwable ex) {
         try {
            dataOutputStream.close();
         } catch (Throwable ex2) {
            ex.addSuppressed(ex2);
         }

         throw ex;
      }

      dataOutputStream.close();
      StringBuilder stringBuilder = new StringBuilder();
      BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));

      String text2;
      try {
         while ((text2 = bufferedReader.readLine()) != null) {
            stringBuilder.append(text2);
         }
      } catch (Throwable ex3) {
         try {
            bufferedReader.close();
         } catch (Throwable ex4) {
            ex3.addSuppressed(ex4);
         }

         throw ex3;
      }

      bufferedReader.close();
      if (this.m) {
         this.j.accept("Sent data to bStats and received response: " + stringBuilder);
      }
   }

   private void c() {
      if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
         String text = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115});
         String text2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
         if (MetricsBase.class.getPackage().getName().startsWith(text) || MetricsBase.class.getPackage().getName().startsWith(text2)) {
            throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
         }
      }
   }

   private static byte[] a(String text) throws IOException {
      if (text == null) {
         return null;
      }

      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);

      try {
         gZIPOutputStream.write(text.getBytes(StandardCharsets.UTF_8));
      } catch (Throwable ex) {
         try {
            gZIPOutputStream.close();
         } catch (Throwable ex2) {
            ex.addSuppressed(ex2);
         }

         throw ex;
      }

      gZIPOutputStream.close();
      return byteArrayOutputStream.toByteArray();
   }
}
