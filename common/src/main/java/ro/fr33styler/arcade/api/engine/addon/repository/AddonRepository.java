package ro.fr33styler.arcade.api.engine.addon.repository;

import org.bukkit.command.CommandSender;

public interface AddonRepository {
   void refresh(CommandSender var1);

   void download(CommandSender var1, String var2);
}
