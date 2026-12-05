package ro.fr33styler.arcade.engine.support;

import com.google.gson.Gson;
import java.io.Closeable;
import java.io.InputStream;
import java.util.UUID;
import org.bukkit.event.block.Action;
import ro.fr33styler.arcade.internal.runtime.SharedEngineOperations;

public final class EngineUtils {

    public static final Gson gson = new Gson();

    public static final UUID ZERO_UUID = new UUID(0L, 0L);

    public static void sleepQuietly(long longVal) {
        SharedEngineOperations.sleepQuietly(longVal);
    }

    public static void closeQuietly(Closeable closeable) {
        SharedEngineOperations.closeQuietly(closeable);
    }

    public static <T> T orElse(T obj, T obj2) {
        return SharedEngineOperations.orElse(obj, obj2);
    }

    public static void swap(Object[] objs, int index, int index2) {
        SharedEngineOperations.swap(objs, index, index2);
    }

    public static float snapYaw(float floatVal) {
        return SharedEngineOperations.snapYaw(floatVal);
    }

    public static boolean isLeftClick(Action action) {
        return SharedEngineOperations.isLeftClick(action);
    }

    public static boolean isRightClick(Action action) {
        return SharedEngineOperations.isRightClick(action);
    }

    public static InputStream openStream(String text, String text2, String text3, int index) {
        return SharedEngineOperations.openStream(text, text2, text3, index);
    }
}
