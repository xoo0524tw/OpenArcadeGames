package ro.fr33styler.arcade.engine.game.command;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.command.CommandExecutor;
import ro.fr33styler.arcade.api.engine.command.argument.Argument;
import ro.fr33styler.arcade.api.engine.command.argument.ArgumentSet;
import ro.fr33styler.arcade.api.engine.game.session.Result;
import ro.fr33styler.arcade.api.engine.game.session.Session;
import ro.fr33styler.arcade.engine.command.argument.CollectionArgument;
import ro.fr33styler.arcade.engine.command.argument.DefaultArgumentSet;
import ro.fr33styler.arcade.engine.game.AbstractGameManager;
import ro.fr33styler.arcade.engine.player.DefaultUser;

public class JoinGameCommand implements CommandExecutor {

    private final AbstractGameManager manager;

    private final ArgumentSet arguments;

    public JoinGameCommand(AbstractGameManager manager2) {
        this.manager = manager2;
        this.arguments = new DefaultArgumentSet(new Argument[] { new CollectionArgument("id", null, manager2.getSessions().getSessions().keySet()) });
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public ArgumentSet getArguments() {
        return this.arguments;
    }

    public boolean hasPermission(CommandSender sender) {
        return !this.manager.getEngine().getSettings().isPermissionOnJoinCommand() || sender.hasPermission(this.manager.getId() + ".join");
    }

    public void execute(CommandSender sender, String text, String[] texts, int index) {
        String text2 = texts[index];
        DefaultUser defaultUser = (DefaultUser) this.manager.getEngine().getUsers().c((Player) sender);
        if (defaultUser != null) {
            Session session = this.manager.getSessions().getSession(text2);
            if (session == null) {
                defaultUser.sendMessage(this.manager.getMessages().getJoinNotFound());
            } else {
                Result result = session.canPlay(defaultUser);
                if (result.successful()) {
                    session.addPlayer(defaultUser);
                } else {
                    defaultUser.sendMessage(result.errorMessage());
                }
            }
        }
    }
}
