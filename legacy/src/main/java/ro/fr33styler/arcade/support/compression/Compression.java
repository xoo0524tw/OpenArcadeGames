package ro.fr33styler.arcade.support.compression;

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
import ro.fr33styler.arcade.internal.codec.SharedCompression;

public final class Compression {

    public static byte[] a(String var0) {
        return SharedCompression.a(var0);
    }

    public static String a(byte[] var0) {
        return SharedCompression.a(var0);
    }

    public static byte[] a(Gson var0, Object var1) {
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        try (GZIPOutputStream var3 = new GZIPOutputStream(var2)) {
            JsonWriter var4 = new JsonWriter(new OutputStreamWriter(var3, StandardCharsets.UTF_8));
            var0.toJson(var1, var1.getClass(), var4);
            var4.flush();
        } catch (IOException var8) {
        }
        return var2.toByteArray();
    }

    public static <T> T a(Gson var0, byte[] var1, Class<T> var2) {
        return SharedCompression.a(var0, var1, var2);
    }

    public static byte[] a(ConfigManager var0, GameTemplate<?> var1) throws IOException {
        return SharedCompression.a(var0, var1);
    }

    public static void a(ConfigManager var0, byte[] var1, GameTemplate<?> var2) throws IOException {
        SharedCompression.a(var0, var1, var2);
    }

    private static String re$saveToString(ConfigManager manager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration) throws InvalidConfigException {
        return manager.saveToString(configuration);
    }

    private static void re$loadFromString(ConfigManager manager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration, String text) throws InvalidConfigException {
        manager.loadFromString(configuration, text);
    }
}
