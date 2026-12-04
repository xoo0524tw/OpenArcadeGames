package ro.fr33styler.arcade.game.tntrun.phase;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import ro.fr33styler.arcade.api.engine.game.phase.Phase;
import ro.fr33styler.arcade.api.engine.game.phase.PhaseType;
import ro.fr33styler.arcade.game.tntrun.TNTRunGame;
import ro.fr33styler.arcade.game.tntrun.player.TNTRunGamer;
import ro.fr33styler.arcade.platform.config.VariantSettings;
import ro.fr33styler.arcade.platform.item.VariantItems;

public class TNTRunPlayingPhase implements Phase {

    private final TNTRunGame a;

    public TNTRunPlayingPhase(TNTRunGame var1) {
        this.a = var1;
    }

    public void start() {
        this.a.a(0);
        this.a.a((TNTRunGamer[]) this.a.getGamers().a(new TNTRunGamer[this.a.getGamers().size()]));
        for (TNTRunGamer var2 : this.a.getGamers()) {
            this.a.o().add(var2);
            var2.d(VariantSettings.getTNTRunDoubleJumps(this.a.AAsBlockPartySettings()));
            Player var3 = var2.toPlayer();
            var3.setGameMode(GameMode.ADVENTURE);
            var3.teleport(this.a.getMap().e());
            var3.getInventory().setItem(0, VariantItems.newFeather().a(this.a.e().ah()).a());
        }
    }

    public void stop() {
        this.a.getGamers().a(this.a.e().ao());
        this.a.o().clear();
        this.a.v().clear();
        this.a.a(this.a.getPhaseLifecycle().getEnding());
    }

    public String getName() {
        return this.a.getManager().F().g();
    }

    public PhaseType getType() {
        return PhaseType.PLAYING;
    }

    public void onTick(long var1) {
        if (!this.a.v().isEmpty()) {
            this.a.v().entrySet().removeIf(var1x -> {
                if ((Integer) var1x.getValue() > 0) {
                    var1x.setValue((Integer) var1x.getValue() - 1);
                    return false;
                } else {
                    Block var2 = (Block) var1x.getKey();
                    Block var3 = var2.getRelative(0, -1, 0);
                    this.a.b().add(var2.getState());
                    this.a.b().add(var3.getState());
                    var2.setType(Material.AIR);
                    var3.setType(Material.AIR);
                    return true;
                }
            });
        }
        if (var1 % 20L == 0L) {
            this.a.a(this.a.u() + 1);
            for (TNTRunGamer var4 : this.a.getGamers()) {
                var4.q();
            }
        }
    }
}
