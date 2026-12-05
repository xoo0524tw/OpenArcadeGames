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
import ro.fr33styler.arcade.platform.compat.VersionAdapters;

public final class Compression {

    public static byte[] compressString(String text) {
        return SharedCompression.compressString(text);
    }

    public static String decompressString(byte[] byteVals) {
        return SharedCompression.decompressString(byteVals);
    }

    public static byte[] compressJson(Gson gson, Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (GZIPOutputStream var3 = new GZIPOutputStream(byteArrayOutputStream)) {
            JsonWriter jsonWriter = VersionAdapters.get().createJsonWriter(gson, new OutputStreamWriter(var3, StandardCharsets.UTF_8));
            gson.toJson(obj, obj.getClass(), jsonWriter);
            jsonWriter.flush();
        } catch (IOException ex) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static <T> T decompressJson(Gson gson, byte[] byteVals, Class<T> clazz) {
        return SharedCompression.decompressJson(gson, byteVals, clazz);
    }

    public static byte[] serializeTemplate(ConfigManager configManager, GameTemplate<?> gameTemplate) throws IOException {
        return SharedCompression.serializeTemplate(configManager, gameTemplate);
    }

    public static void deserializeTemplate(ConfigManager configManager, byte[] byteVals, GameTemplate<?> gameTemplate) throws IOException {
        SharedCompression.deserializeTemplate(configManager, byteVals, gameTemplate);
    }

    private static String re$saveToString(ConfigManager configManager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration) throws InvalidConfigException {
        return configManager.saveToString(configuration);
    }

    private static void re$loadFromString(ConfigManager configManager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration, String text) throws InvalidConfigException {
        configManager.loadFromString(configuration, text);
    }
}
