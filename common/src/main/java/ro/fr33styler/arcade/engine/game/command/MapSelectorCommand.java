package ro.fr33styler.arcade.engine.game.command;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.engine.command.BaseCommandExecutor;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

public class MapSelectorCommand extends BaseCommandExecutor {

    private final AbstractGameManager manager;

    public MapSelectorCommand(AbstractGameManager manager2) {
        this.manager = manager2;
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public boolean hasPermission(CommandSender sender) {
        return !this.manager.getEngine().getSettings().isPermissionOnMapSelector() || sender.hasPermission(this.manager.getId() + ".map.selector");
    }

    public void execute(CommandSender sender, String text, String[] texts, int index) {
        DefaultUser defaultUser = (DefaultUser) this.manager.getEngine().getUsers().c((Player) sender);
        if (defaultUser != null) {
            this.manager.getMenuPage().mapSelector().open(defaultUser);
        }
    }
}
