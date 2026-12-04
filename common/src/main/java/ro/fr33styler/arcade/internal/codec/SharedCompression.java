package ro.fr33styler.arcade.internal.codec;

import ro.fr33styler.arcade.engine.world.template.GameTemplate;
import com.google.gson.Gson;
import com.google.gson.stream.JsonWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import ro.fr33styler.arcade.api.engine.config.ConfigManager;
import ro.fr33styler.arcade.api.engine.config.InvalidConfigException;

public final class SharedCompression {

    private SharedCompression() {
    }

    public static byte[] a(String var0) {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        try (GZIPOutputStream var2 = new GZIPOutputStream(var1)) {
            var2.write(var0.getBytes(StandardCharsets.UTF_8));
        } catch (IOException var7) {
        }
        return var1.toByteArray();
    }

    public static String a(byte[] var0) {
        ByteArrayInputStream var1 = new ByteArrayInputStream(var0);
        try (GZIPInputStream var2 = new GZIPInputStream(var1)) {
            StringBuilder var3 = new StringBuilder();
            InputStreamReader var4 = new InputStreamReader(var2, StandardCharsets.UTF_8);
            char[] var5 = new char[1024];
            while (true) {
                int var6 = var4.read(var5);
                if (var6 == -1) {
                    return var3.toString();
                }
                var3.append(var5, 0, var6);
            }
        } catch (IOException var9) {
            return "";
        }
    }

    public static <T> T a(Gson var0, byte[] var1, Class<T> var2) {
        ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
        try (GZIPInputStream var4 = new GZIPInputStream(var3)) {
            return (T) var0.fromJson(new InputStreamReader(var4, StandardCharsets.UTF_8), var2);
        } catch (IOException var9) {
            return null;
        }
    }

    public static byte[] a(ConfigManager var0, GameTemplate<?> var1) throws IOException {
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        try {
            byte[] var3 = a(re$saveToString(var0, var1.b()));
            var2.write(ByteBuffer.allocate(4).putInt(var3.length).array());
            var2.write(var3);
        } catch (InvalidConfigException var4) {
            throw new IOException("Error saving template: " + var4.getMessage(), var4);
        }
        var2.write(ByteBuffer.allocate(4).putInt(var1.c().length).array());
        var2.write(var1.c());
        return var2.toByteArray();
    }

    public static void a(ConfigManager var0, byte[] var1, GameTemplate<?> var2) throws IOException {
        ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
        try {
            int var4 = ByteBuffer.wrap(var3.readNBytes(4)).getInt();
            re$loadFromString(var0, var2.b(), a(var3.readNBytes(var4)));
        } catch (InvalidConfigException var5) {
            throw new IOException("Error loading template: " + var5.getMessage(), var5);
        }
        int var6 = ByteBuffer.wrap(var3.readNBytes(4)).getInt();
        var2.a(var3.readNBytes(var6));
    }

    private static String re$saveToString(ConfigManager var0, ro.fr33styler.arcade.api.engine.config.serialize.Configuration var1) throws InvalidConfigException {
        return var0.saveToString(var1);
    }

    private static void re$loadFromString(ConfigManager var0, ro.fr33styler.arcade.api.engine.config.serialize.Configuration var1, String var2) throws InvalidConfigException {
        var0.loadFromString(var1, var2);
    }
}
