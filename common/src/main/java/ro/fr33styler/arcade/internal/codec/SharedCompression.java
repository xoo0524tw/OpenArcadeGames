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

    public static byte[] compressString(String text) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (GZIPOutputStream var2 = new GZIPOutputStream(byteArrayOutputStream)) {
            var2.write(text.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ex) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String decompressString(byte[] byteVals) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteVals);
        try (GZIPInputStream var2 = new GZIPInputStream(byteArrayInputStream)) {
            StringBuilder stringBuilder = new StringBuilder();
            InputStreamReader inputStreamReader = new InputStreamReader(var2, StandardCharsets.UTF_8);
            char[] chs = new char[1024];
            while (true) {
                int index = inputStreamReader.read(chs);
                if (index == -1) {
                    return stringBuilder.toString();
                }
                stringBuilder.append(chs, 0, index);
            }
        } catch (IOException ex) {
            return "";
        }
    }

    public static <T> T decompressJson(Gson gson, byte[] byteVals, Class<T> clazz) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteVals);
        try (GZIPInputStream var4 = new GZIPInputStream(byteArrayInputStream)) {
            return (T) gson.fromJson(new InputStreamReader(var4, StandardCharsets.UTF_8), clazz);
        } catch (IOException ex) {
            return null;
        }
    }

    public static byte[] serializeTemplate(ConfigManager configManager, GameTemplate<?> gameTemplate) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] byteVals = compressString(re$saveToString(configManager, gameTemplate.getMap()));
            byteArrayOutputStream.write(ByteBuffer.allocate(4).putInt(byteVals.length).array());
            byteArrayOutputStream.write(byteVals);
        } catch (InvalidConfigException ex) {
            throw new IOException("Error saving template: " + ex.getMessage(), ex);
        }
        byteArrayOutputStream.write(ByteBuffer.allocate(4).putInt(gameTemplate.getWorldData().length).array());
        byteArrayOutputStream.write(gameTemplate.getWorldData());
        return byteArrayOutputStream.toByteArray();
    }

    public static void deserializeTemplate(ConfigManager configManager, byte[] byteVals, GameTemplate<?> gameTemplate) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteVals);
        try {
            int index = ByteBuffer.wrap(byteArrayInputStream.readNBytes(4)).getInt();
            re$loadFromString(configManager, gameTemplate.getMap(), decompressString(byteArrayInputStream.readNBytes(index)));
        } catch (InvalidConfigException ex) {
            throw new IOException("Error loading template: " + ex.getMessage(), ex);
        }
        int index2 = ByteBuffer.wrap(byteArrayInputStream.readNBytes(4)).getInt();
        gameTemplate.setWorldData(byteArrayInputStream.readNBytes(index2));
    }

    private static String re$saveToString(ConfigManager configManager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration) throws InvalidConfigException {
        return configManager.saveToString(configuration);
    }

    private static void re$loadFromString(ConfigManager configManager, ro.fr33styler.arcade.api.engine.config.serialize.Configuration configuration, String text) throws InvalidConfigException {
        configManager.loadFromString(configuration, text);
    }
}
