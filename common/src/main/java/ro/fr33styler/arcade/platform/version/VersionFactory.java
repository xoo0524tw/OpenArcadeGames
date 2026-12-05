package ro.fr33styler.arcade.platform.version;

import org.bukkit.Server;

public interface VersionFactory<T> {
   String getVersionLabel();

   T create(Server var1);

   boolean supports(String var1);
}
