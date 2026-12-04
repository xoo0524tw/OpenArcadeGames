package ro.fr33styler.arcade.engine.spectator.command;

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

public class SpectateGameCommand implements CommandExecutor {

    private final AbstractGameManager a;

    private final ArgumentSet b;

    public SpectateGameCommand(AbstractGameManager var1) {
        this.a = var1;
        this.b = new DefaultArgumentSet(new Argument[] { new CollectionArgument("id", null, var1.getSessions().f().keySet()) });
    }

    public boolean isPlayerOnly() {
        return true;
    }

    public boolean hasPermission(CommandSender var1) {
        return !VariantSettings.getEnginePermissionOnJoinCommand(this.a.d().f()) || var1.hasPermission(this.a.getId() + ".spectate");
    }

    public ArgumentSet getArguments() {
        return this.b;
    }

    public void execute(CommandSender var1, String var2, String[] var3, int var4) {
        DefaultUser var5 = (DefaultUser) this.a.d().getUsers().c((Player) var1);
        if (var5 != null) {
            Session var6 = this.a.getSessions().getSession(var3[var4]);
            if (var6 == null) {
                var5.sendMessage(this.a.F().K());
            } else {
                Result var7 = var6.canSpectate(var5);
                if (var7.successful()) {
                    var6.addSpectator(var5);
                } else {
                    var5.sendMessage(var7.errorMessage());
                }
            }
        }
    }
}
