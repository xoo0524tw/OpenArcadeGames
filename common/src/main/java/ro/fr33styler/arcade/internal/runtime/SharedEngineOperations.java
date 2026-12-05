package ro.fr33styler.arcade.internal.runtime;

import com.google.gson.Gson;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLConnection;
import java.util.UUID;
import org.bukkit.event.block.Action;

public final class SharedEngineOperations {

    private SharedEngineOperations() {
    }

    public static void sleepQuietly(long longVal) {
        try {
            Thread.sleep(longVal);
        } catch (InterruptedException ex) {
        }
    }

    public static void closeQuietly(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException ex) {
        }
    }

    public static <T> T orElse(T obj, T obj2) {
        return (T) (obj == null ? obj2 : obj);
    }

    public static void swap(Object[] objs, int index, int index2) {
        Object obj = objs[index];
        objs[index] = objs[index2];
        objs[index2] = obj;
    }

    public static float snapYaw(float floatVal) {
        if ((!(floatVal > 135.0F) || !(floatVal <= 180.0F)) && !(floatVal < -135.0F)) {
            if (floatVal >= -135.0F && floatVal <= -45.0F) {
                return -90.0F;
            } else {
                return floatVal < 135.0F && floatVal >= 45.0F ? 90.0F : 0.0F;
            }
        } else {
            return 180.0F;
        }
    }

    public static boolean isLeftClick(Action action) {
        return action == Action.LEFT_CLICK_AIR || action == Action.LEFT_CLICK_BLOCK;
    }

    public static boolean isRightClick(Action action) {
        return action == Action.RIGHT_CLICK_AIR || action == Action.RIGHT_CLICK_BLOCK;
    }

    public static InputStream openStream(String text, String text2, String text3, int index) {
        try {
            URLConnection uRLConnection = new URI(text, text2, text3, null).toURL().openConnection();
            uRLConnection.setConnectTimeout(1000);
            uRLConnection.setReadTimeout(index);
            return uRLConnection.getInputStream();
        } catch (URISyntaxException | IOException ex) {
            return null;
        }
    }
}
