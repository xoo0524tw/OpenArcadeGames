package ro.fr33styler.arcade.engine.network.autojoin.command;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class QuickJoinCommand extends BaseCommandExecutor {

    private final DefaultEngine b;

    public QuickJoinCommand(DefaultEngine var1) {
        this.b = var1;
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public boolean hasPermission(CommandSender var1) {
        return !VariantSettings.getEnginePermissionOnJoinCommand(this.b.f()) || var1.hasPermission(this.b.b() + ".quickjoin");
    }

    public void execute(CommandSender var1, String var2, String[] var3, int var4) {
        DefaultUser var5 = (DefaultUser) this.b.getUsers().c((Player) var1);
        if (var5 != null) {
            var5.a(this.b.getGameManagerRegistry().newGameSearcher());
        }
    }
}
