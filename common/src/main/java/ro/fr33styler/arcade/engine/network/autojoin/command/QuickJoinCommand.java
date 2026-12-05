package ro.fr33styler.arcade.engine.network.autojoin.command;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.core.DefaultEngine;
import ro.fr33styler.arcade.engine.player.DefaultUser;

public class QuickJoinCommand extends BaseCommandExecutor {

    private final DefaultEngine engine;

    public QuickJoinCommand(DefaultEngine engine2) {
        this.engine = engine2;
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public boolean hasPermission(CommandSender sender) {
        return !this.engine.getSettings().isPermissionOnJoinCommand() || sender.hasPermission(this.engine.getNamespace() + ".quickjoin");
    }

    public void execute(CommandSender sender, String text, String[] texts, int index) {
        DefaultUser defaultUser = (DefaultUser) this.engine.getUsers().c((Player) sender);
        if (defaultUser != null) {
            defaultUser.quickJoin(this.engine.getGameManagerRegistry().newGameSearcher());
        }
    }
}
