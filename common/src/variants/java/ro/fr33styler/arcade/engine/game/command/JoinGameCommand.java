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
import ro.fr33styler.arcade.platform.config.VariantSettings;

public class JoinGameCommand implements CommandExecutor {

    private final AbstractGameManager a;

    private final ArgumentSet b;

    public JoinGameCommand(AbstractGameManager var1) {
        this.a = var1;
        this.b = new DefaultArgumentSet(new Argument[] { new CollectionArgument("id", null, var1.getSessions().f().keySet()) });
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public ArgumentSet getArguments() {
        return this.b;
    }

    public boolean hasPermission(CommandSender var1) {
        return !VariantSettings.getEnginePermissionOnJoinCommand(this.a.d().f()) || var1.hasPermission(this.a.getId() + ".join");
    }

    public void execute(CommandSender var1, String var2, String[] var3, int var4) {
        String var5 = var3[var4];
        DefaultUser var6 = (DefaultUser) this.a.d().getUsers().c((Player) var1);
        if (var6 != null) {
            Session var7 = this.a.getSessions().getSession(var5);
            if (var7 == null) {
                var6.sendMessage(this.a.F().K());
            } else {
                Result var8 = var7.canPlay(var6);
                if (var8.successful()) {
                    var7.addPlayer(var6);
                } else {
                    var6.sendMessage(var8.errorMessage());
                }
            }
        }
    }
}
