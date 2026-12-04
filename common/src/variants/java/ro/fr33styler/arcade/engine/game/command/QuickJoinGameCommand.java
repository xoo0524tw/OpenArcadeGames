package ro.fr33styler.arcade.engine.game.command;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class QuickJoinGameCommand extends BaseCommandExecutor {

    private final AbstractGameManager b;

    public QuickJoinGameCommand(AbstractGameManager var1) {
        this.b = var1;
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public boolean hasPermission(CommandSender var1) {
        return !VariantSettings.getEnginePermissionOnJoinCommand(this.b.d().f()) || var1.hasPermission(this.b.getId() + ".quickjoin");
    }

    public void execute(CommandSender var1, String var2, String[] var3, int var4) {
        DefaultUser var5 = (DefaultUser) this.b.d().getUsers().c((Player) var1);
        if (var5 != null) {
            var5.a(this.b.getSessions().getGameSearcher());
        }
    }
}
