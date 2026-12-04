package ro.fr33styler.arcade.engine.support;

import com.google.gson.Gson;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLConnection;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.event.block.Action;
import org.bukkit.profile.PlayerProfile;
import ro.fr33styler.arcade.internal.runtime.SharedEngineOperations;

public final class EngineUtils {

    public static final Gson a = new Gson();

    public static final UUID b = new UUID(0L, 0L);

    public static void a(long var0) {
        SharedEngineOperations.sleepQuietly(var0);
    }

    public static void a(Closeable var0) {
        SharedEngineOperations.closeQuietly(var0);
    }

    public static <T> T a(T var0, T var1) {
        return SharedEngineOperations.orElse(var0, var1);
    }

    public static void a(Object[] var0, int var1, int var2) {
        SharedEngineOperations.swap(var0, var1, var2);
    }

    public static float a(float var0) {
        return SharedEngineOperations.snapYaw(var0);
    }

    public static boolean a(Action var0) {
        return SharedEngineOperations.isLeftClick(var0);
    }

    public static boolean b(Action var0) {
        return SharedEngineOperations.isRightClick(var0);
    }

    public static PlayerProfile a(String var0, String var1) {
        PlayerProfile var2 = Bukkit.createPlayerProfile(var0);
        try {
            var2.getTextures().setSkin(URI.create(var1).toURL());
        } catch (MalformedURLException var4) {
            var4.printStackTrace();
        }
        return var2;
    }

    public static InputStream a(String var0, String var1, String var2, int var3) {
        return SharedEngineOperations.openStream(var0, var1, var2, var3);
    }
}
